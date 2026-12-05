package com.liuyue.igny.manager;

//#if >= 1.20.6

import com.google.gson.reflect.TypeToken;
import com.liuyue.igny.network.PacketUtil;
import com.mojang.brigadier.StringReader;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.arguments.item.ItemPredicateArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.lang.reflect.Type;
import java.util.*;
import java.util.function.Predicate;
//#endif

//#if >= 1.20.6
public class CustomItemMaxStackSizeDataManager extends BaseDataManager<Map<String, Integer>> {
    public static final CustomItemMaxStackSizeDataManager INSTANCE = new CustomItemMaxStackSizeDataManager();

    private final Map<String, Integer> customStacks = new HashMap<>();
    private final List<StackRule> runtimeRules = new ArrayList<>();

    @Override
    protected String getFileName() {
        return "custom_item_max_stack_size.json";
    }

    @Override
    protected int getCurrentVersion() {
        return 1;
    }

    @Override
    protected Type getDataType() {
        return new TypeToken<Map<String, Integer>>() {
        }.getType();
    }

    @Override
    public Map<String, Integer> getDefaultData() {
        return new HashMap<>();
    }

    @Override
    protected StorageScope getScope() {
        return StorageScope.WORLD;
    }

    @Override
    protected SideRestraint getSideRestraint() {
        return SideRestraint.SERVER;
    }

    @Override
    public void clear() {
        this.customStacks.clear();
        this.runtimeRules.clear();
    }

    @Override
    protected void applyData(Map<String, Integer> data) {
        this.customStacks.clear();
        this.customStacks.putAll(data);
        if (server != null) {
            //#if >= 26.4
            //$$ rebuildRuntimeRules(CommandBuildContext.simple(server.getWorldData().enabledFeatures()));
            //#else
            rebuildRuntimeRules(CommandBuildContext.simple(server.registryAccess(), server.getWorldData().enabledFeatures()));
            //#endif
        }
    }

    public void set(String pattern, int count, CommandBuildContext context) {
        customStacks.put(pattern, count);
        rebuildAndBroadcast(context);
    }

    public void remove(String pattern, CommandBuildContext context) {
        if (customStacks.remove(pattern) != null) {
            rebuildAndBroadcast(context);
        }
    }

    public void clearData() {
        customStacks.clear();
        runtimeRules.clear();
        save();
    }

    private void rebuildAndBroadcast(CommandBuildContext context) {
        rebuildRuntimeRules(context);
        save();
        broadcastToClients();
    }

    private void broadcastToClients() {
        if (server != null) {
            server.getPlayerList().getPlayers().forEach(PacketUtil::sendCustomStackSizeToClient);
        }
    }

    @Override
    public Map<String, Integer> getCurrentData() {
        return new HashMap<>(customStacks);
    }

    public int getCustomStackSize(ItemStack stack) {
        for (StackRule rule : runtimeRules) {
            if (rule.predicate.test(stack)) return rule.size;
        }
        return -1;
    }

    public void clientUpdateData(Map<String, Integer> newData) {
        this.customStacks.clear();
        this.customStacks.putAll(newData);
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null && mc.getConnection() != null) {
            //#if >= 26.4
            //$$ rebuildRuntimeRules(CommandBuildContext.simple(mc.getConnection().enabledFeatures()));
            //#else
            rebuildRuntimeRules(CommandBuildContext.simple(
                    mc.getConnection().registryAccess(),
                    mc.getConnection().enabledFeatures()
            ));
            //#endif
        }
    }

    private void rebuildRuntimeRules(CommandBuildContext context) {
        List<StackRule> newRules = new ArrayList<>();
        customStacks.forEach((pattern, count) -> {
            try {
                //#if >= 26.4
                //$$ var result = ItemPredicateArgument.itemPredicate().parse(new StringReader(pattern));
                //#else
                var result = ItemPredicateArgument.itemPredicate(context).parse(new StringReader(pattern));
                //#endif
                newRules.add(new StackRule(pattern, result, count));
            } catch (Exception e) {
                ResourceLocation rl = ResourceLocation.tryParse(pattern);
                if (rl != null) {
                    Item item = BuiltInRegistries.ITEM.
                            //#if >= 1.21.2
                            //$$ getValue(rl);
                            //#else
                                    get(rl);
                    //#endif
                    if (item != BuiltInRegistries.ITEM.
                            //#if >= 1.21.2
                            //$$ getValue(BuiltInRegistries.ITEM.getDefaultKey()))
                            //#else
                                    get(BuiltInRegistries.ITEM.getDefaultKey()))
                    //#endif
                    {
                        newRules.add(new StackRule(pattern, stack -> stack.is(item), count));
                    }
                }
            }
        });
        runtimeRules.clear();
        runtimeRules.addAll(newRules);
    }

    private record StackRule(String pattern, Predicate<ItemStack> predicate, int size) {
    }
}
//#else
//$$ public class CustomItemMaxStackSizeDataManager {}
//#endif
