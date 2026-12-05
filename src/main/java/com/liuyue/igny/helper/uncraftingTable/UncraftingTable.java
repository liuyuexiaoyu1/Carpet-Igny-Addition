package com.liuyue.igny.helper.uncraftingTable;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
//#if >= 1.21.3
/*$$import net.minecraft.world.item.crafting.CraftingInput;
import java.util.Optional;
import com.liuyue.igny.mixins.rule.uncraftingTable.ShapelessRecipeAccessor;$$*/
//#endif
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder; //?>= 1.20.2
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

//#if >= 1.21.3
/*$$import java.util.Iterator;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;$$*/
//#endif

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("deprecation")
public final class UncraftingTable {

    private static boolean filling;

    public static final int CRAFTER_RESULT_SLOT = 0;

    public static boolean isActive() {
        return com.liuyue.igny.IGNYSettings.UNCRAFTING_TABLE.value();
    }

    public static boolean isUncraftMode(@Nullable net.minecraft.network.chat.Component name) {
        return isActive() && indexOf(name) > 0;
    }

    public static int indexOf(@Nullable net.minecraft.network.chat.Component name) {
        int result = -1;
        if (name == null) {
            return result;
        }

        String text = name.getString().trim();

        if (text.isEmpty() || text.length() > 8) {
            return result;
        }

        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return result;
            }
        }

        try {
            result = Integer.parseInt(text);
        } catch (NumberFormatException ignored) {}
        return result;
    }

    private static final Map<RecipeManager, Map<Item, List<?>>> CANDIDATE_CACHE =
            Collections.synchronizedMap(new WeakHashMap<>());

    private static final Map<Object, int[]> REACHABLE_METRICS =
            Collections.synchronizedMap(new WeakHashMap<>());

    public static List<?> candidates(Level level, ItemStack product) {
        if (product.isEmpty()) {
            return List.of();
        }

        RecipeManager manager = level.getRecipeManager(); //#replace >= 1.21.3 ? RecipeManager manager = level.recipeAccess() instanceof RecipeManager recipeManager ? recipeManager : null;

        if (manager == null) {
            return List.of();
        }

        Map<Item, List<?>> perManager;

        synchronized (CANDIDATE_CACHE) {
            perManager = CANDIDATE_CACHE.computeIfAbsent(manager, ignored -> new ConcurrentHashMap<>());
        }

        Item item = product.getItem();
        List<?> all = perManager.get(item);

        if (all == null) {
            all = scan(manager, level, item);
            perManager.put(item, all);
        }

        return refine(level, all, product.getCount());
    }

    private static List<?> scan(RecipeManager manager, Level level, net.minecraft.world.item.Item item) {
        List<Object> found = new ArrayList<>();

        for (Object holder : manager.getRecipes()) {
            CraftingRecipe recipe = recipeOf(holder);

            if (recipe == null || recipe.isSpecial()) {
                continue;
            }

            ItemStack output = outputOf(level, recipe);

            if (output.isEmpty() || output.getItem() != item) {
                continue;
            }

            ItemStack[] base = decompose(recipe);

            // Bleaching recipes such as orange_wool + white_dye -> white_wool would let a white
            // item be taken apart into a white dye plus a coloured item, an infinite dye loop.
            if (isWhiteVariant(output) && containsDye(base)) {
                continue;
            }

            if (base == null) {
                continue;
            }

            found.add(holder);
        }

        if (found.size() > 1) {
            Map<Object, String> sortKeys = new IdentityHashMap<>(found.size() * 2);

            for (Object holder : found) {
                sortKeys.put(holder, keyOf(level, holder));
            }

            found.sort(Comparator.comparing(sortKeys::get));
        }

        return found;
    }

    public static List<?> refine(Level level, @Nullable List<?> candidates, int productCount) {
        if (candidates == null || candidates.isEmpty()) {
            return List.of();
        }

        List<Object> kept = new ArrayList<>(candidates.size());

        for (Object holder : candidates) {
            if (reachable(level, holder, productCount)) {
                kept.add(holder);
            }
        }

        return kept;
    }

    private static boolean reachable(Level level, @Nullable Object holder, int productCount) {
        int[] metrics = reachableMetrics(level, holder);

        if (metrics == null) {
            return false;
        }

        int applications = productCount / Math.max(1, metrics[0]);

        return applications > 0 && applications <= metrics[1];
    }

    @Nullable
    private static int[] reachableMetrics(Level level, @Nullable Object holder) {
        if (holder == null) {
            return null;
        }

        synchronized (REACHABLE_METRICS) {
            if (REACHABLE_METRICS.containsKey(holder)) {
                return REACHABLE_METRICS.get(holder);
            }
        }

        int[] computed = computeReachableMetrics(level, holder);

        synchronized (REACHABLE_METRICS) {
            REACHABLE_METRICS.put(holder, computed);
        }

        return computed;
    }

    @Nullable
    private static int[] computeReachableMetrics(Level level, Object holder) {
        CraftingRecipe recipe = recipeOf(holder);

        if (recipe == null) {
            return null;
        }

        ItemStack output = outputOf(level, recipe);

        if (output.isEmpty()) {
            return null;
        }

        ItemStack[] base = decompose(recipe);

        if (base == null) {
            return null;
        }

        int bound = Integer.MAX_VALUE;

        for (ItemStack stack : base) {
            if (!stack.isEmpty()) {
                bound = Math.min(bound, stack.getMaxStackSize());
            }
        }

        return new int[]{output.getCount(), bound};
    }

    private static String keyOf(Level level, Object holder) {
        //#if >= 1.20.2
        if (holder instanceof RecipeHolder<?> recipeHolder) {
            return recipeHolder.id().toString();
        }
        //#endif

        CraftingRecipe recipe = recipeOf(holder);

        if (recipe == null) {
            return "";
        }

        StringBuilder builder = new StringBuilder(registryName(outputOf(level, recipe)));
        ItemStack[] base = decompose(recipe);

        if (base != null) {
            for (ItemStack stack : base) {
                builder.append('|').append(registryName(stack));
            }
        }

        return builder.toString();
    }

    private static String registryName(ItemStack stack) {
        return stack.isEmpty() ? "" : net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
    }

    @Nullable
    public static CraftingRecipe recipeOf(@Nullable Object holder) {
        if (holder == null) {
            return null;
        }

        return holder instanceof RecipeHolder<?> recipeHolder && recipeHolder.value() instanceof CraftingRecipe recipe ? recipe : null; //#replace < 1.20.2 ? return holder instanceof CraftingRecipe recipe ? recipe : null;
    }

    private static ItemStack outputOf(Level level, CraftingRecipe recipe) {
        //#if >= 26.1
        //$$ ItemStack[] grid = decompose(recipe);

        /*$$if (grid == null) {
            return ItemStack.EMPTY;
        }$$*/

        //$$ return recipe.assemble(CraftingInput.of(3, 3, Arrays.asList(grid)));
        //#elseif >= 1.21.3
        //$$ ItemStack[] grid = decompose(recipe);

        /*$$if (grid == null) {
            return ItemStack.EMPTY;
        }$$*/

        //$$ return recipe.assemble(CraftingInput.of(3, 3, Arrays.asList(grid)), level.registryAccess());
        //#else
        return recipe.getResultItem(level.registryAccess());
        //#endif
    }

    @Nullable
    public static ItemStack[] decompose(CraftingRecipe recipe) {
        int width = 3;
        int height = 3;
        List<ItemStack> items = new ArrayList<>();

        //#if >= 1.21.3
        /*$$if (recipe instanceof ShapedRecipe shaped) {
            for (Optional<Ingredient> optional : shaped.getIngredients()) {
                items.add(optional.map(UncraftingTable::representative).orElse(ItemStack.EMPTY));
        }$$*/
        //$$
        /*$$width = shaped.getWidth();
            height = shaped.getHeight();
        } else if (recipe instanceof ShapelessRecipe shapeless) {
            for (Ingredient ingredient : ((ShapelessRecipeAccessor) shapeless).igny$ingredients()) {
                items.add(representative(ingredient));
        }
        } else {
            return null;
        }$$*/
        //#else
        if (recipe instanceof ShapedRecipe shaped) {
            for (Ingredient ingredient : shaped.getIngredients()) {
                items.add(representative(ingredient));
            }

            width = shaped.getWidth();
            height = shaped.getHeight();
        } else if (recipe instanceof ShapelessRecipe shapeless) {
            for (Ingredient ingredient : shapeless.getIngredients()) {
                items.add(representative(ingredient));
            }
        } else {
            return null;
        }
        //#endif

        if (width <= 0 || height <= 0) {
            return null;
        }

        ItemStack[] grid = new ItemStack[9];
        Arrays.fill(grid, ItemStack.EMPTY);

        boolean isShaped = recipe instanceof ShapedRecipe;
        int offsetX = isShaped ? Math.max(0, (3 - width) / 2) : 0;
        int offsetY = isShaped ? Math.max(0, (3 - height) / 2) : 0;
        int limit = Math.min(items.size(), width * height);

        for (int i = 0; i < limit; i++) {
            ItemStack material = items.get(i);

            if (material.isEmpty()) {
                continue;
            }

            int x = offsetX + i % width;
            int y = offsetY + i / width;
            int slot = x + y * 3;

            if (slot >= 0 && slot < 9) {
                grid[slot] = single(material);
            }
        }

        return grid;
    }

    private static ItemStack representative(@Nullable Ingredient ingredient) {
        if (ingredient == null) {
            return ItemStack.EMPTY;
        }

        //#if >= 1.21.3
        /*$$Iterator<Holder<Item>> iterator = ingredient.items().iterator();
        ItemStack fallback = ItemStack.EMPTY;
        while (iterator.hasNext()) {
            ItemStack candidate = new ItemStack(iterator.next().value());
            if (fallback.isEmpty()) {
                fallback = candidate;
            }
            if (isWhiteVariant(candidate)) {
                return single(candidate);
            }
        }
        return single(fallback);$$*/
        //#else
        ItemStack[] stacks = ingredient.getItems();
        if (stacks.length == 0) {
            return ItemStack.EMPTY;
        }

        for (ItemStack stack : stacks) {
            if (isWhiteVariant(stack)) {
                return single(stack);
            }
        }

        return single(stacks[0]);
        //#endif
    }

    private static boolean containsDye(@Nullable ItemStack[] base) {
        if (base == null) {
            return false;
        }

        for (ItemStack stack : base) {
            if (!stack.isEmpty() && stack.getItem() instanceof net.minecraft.world.item.DyeItem) {
                return true;
            }
        }

        return false;
    }

    private static boolean isWhiteVariant(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        String path = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return path.startsWith("white_");
    }

    public static ItemStack single(ItemStack stack) {
        ItemStack copy = stack.copy();
        copy.setCount(1);
        return copy;
    }

    public static boolean decomposable(ItemStack stack) {
        return !stack.isEmpty() && !stack.isEnchanted() && !stack.isDamaged();
    }

    @Nullable
    public static ItemStack[] gridOf(@Nullable Object holder) {
        CraftingRecipe recipe = recipeOf(holder);
        return recipe == null ? null : decompose(recipe);
    }

    public static int outputCount(Level level, @Nullable Object holder) {
        int[] metrics = reachableMetrics(level, holder);
        return metrics == null ? 1 : Math.max(1, metrics[0]);
    }

    public static void writeGrid(AbstractContainerMenu menu, @Nullable ItemStack[] grid) {
        CraftingContainer container = gridContainer(menu);

        if (container == null) {
            return;
        }

        filling = true;

        try {
            int size = container.getContainerSize();

            for (int i = 0; i < size; i++) {
                container.setItem(i, grid != null && i < grid.length && grid[i] != null ? grid[i] : ItemStack.EMPTY);
            }
        } finally {
            filling = false;
        }
    }

    public static boolean writeGrid(AbstractContainerMenu menu, @Nullable ItemStack[] base, int factor) {
        CraftingContainer container = gridContainer(menu);

        if (container == null) {
            return false;
        }

        filling = true;

        try {
            int size = container.getContainerSize();

            for (int i = 0; i < size; i++) {
                ItemStack material = base != null && i < base.length ? base[i] : ItemStack.EMPTY;
                if (material == null) continue;

                if (material.isEmpty()) {
                    container.setItem(i, ItemStack.EMPTY);
                    continue;
                }

                if (factor <= 0 || factor > material.getMaxStackSize()) {
                    for (int j = 0; j < size; j++) {
                        container.setItem(j, ItemStack.EMPTY);
                    }

                    return false;
                }

                ItemStack scaled = material.copy();
                scaled.setCount(factor);
                container.setItem(i, scaled);
            }
        } finally {
            filling = false;
        }

        return true;
    }

    public static void readGrid(AbstractContainerMenu menu, int @Nullable [] target) {
        if (target == null) {
            return;
        }

        CraftingContainer container = gridContainer(menu);
        int size = container == null ? 0 : container.getContainerSize();

        for (int i = 0; i < target.length; i++) {
            target[i] = i < size ? container.getItem(i).getCount() : 0;
        }
    }

    public static void clearGrid(AbstractContainerMenu menu) {
        writeGrid(menu, null);
    }

    public static void returnGrid(AbstractContainerMenu menu, Player player) {
        CraftingContainer container = gridContainer(menu);

        if (container == null) {
            return;
        }

        int size = container.getContainerSize();

        for (int i = 0; i < size; i++) {
            ItemStack stack = container.getItem(i);

            if (stack.isEmpty()) {
                continue;
            }

            container.setItem(i, ItemStack.EMPTY);

            if (!player.getInventory().add(stack)) {
                player.drop(stack, false); //#replace >= 26.3 ? player.drop(stack, false, net.minecraft.util.Prediction.PREDICTED);
            }
        }
    }

    public static boolean gridEmpty(@Nullable CraftingContainer container) {
        if (container == null) {
            return true;
        }

        int size = container.getContainerSize();

        for (int i = 0; i < size; i++) {
            if (!container.getItem(i).isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public static boolean isFilling() {
        return filling;
    }

    @Nullable
    public static CraftingContainer gridContainer(AbstractContainerMenu menu) {
        if (menu.slots.size() < 10) {
            return null;
        }

        Slot slot = menu.slots.get(1);

        if (slot.container instanceof CraftingContainer container && container.getContainerSize() == 9) {
            return container;
        }

        return null;
    }

    public static boolean isUncraftable(AbstractContainerMenu menu) {
        return gridContainer(menu) != null;
    }
}
