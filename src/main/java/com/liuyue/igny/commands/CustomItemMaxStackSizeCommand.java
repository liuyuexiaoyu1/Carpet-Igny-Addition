package com.liuyue.igny.commands;

import com.liuyue.igny.IGNYSettings;
import com.liuyue.igny.manager.CustomItemMaxStackSizeDataManager;
import com.liuyue.igny.utils.CommandUtil;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider; //#replace >= 26.4 ? import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.arguments.item.ItemPredicateArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.Map;

public class CustomItemMaxStackSizeCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandBuildContext) {
        //#if >= 1.20.6
        dispatcher.register(Commands.literal("customItemMaxStackSize")
                .requires(source -> CommandUtil.canUseCommand(source.getPlayer(), IGNYSettings.COMMAND_CUSTOM_ITEM_MAX_STACK_SIZE.value()))
                .then(Commands.literal("set")
                        //#if >= 26.4
                        //$$ .then(Commands.argument("predicate", ItemPredicateArgument.itemPredicate())
                        //#else
                        .then(Commands.argument("predicate", ItemPredicateArgument.itemPredicate(commandBuildContext))
                        //#endif
                                .then(Commands.argument("count", IntegerArgumentType.integer(1, 99))
                                        .executes(context -> {
                                            String pattern = getRawArgumentString(context, "predicate");
                                            int count = IntegerArgumentType.getInteger(context, "count");
                                            CustomItemMaxStackSizeDataManager.INSTANCE.set(pattern, count, commandBuildContext);
                                            Component nameDisplay = getNameComponent(pattern);
                                            context.getSource().sendSuccess(
                                                    () -> //?> 1.19.4
                                                     Component.translatable("igny.command.CustomItemMaxStackSize.set_success", nameDisplay, count), true
                                            );
                                            return 1;
                                        }))))
                .then(Commands.literal("remove")
                        .then(Commands.argument("pattern", StringArgumentType.string())
                                .suggests((context, builder) -> SharedSuggestionProvider.suggest(CustomItemMaxStackSizeDataManager.INSTANCE.getCurrentData().keySet(), builder)) //#replace >= 26.4 ? .suggests((context, builder) -> SuggestionContext.suggest(CustomItemMaxStackSizeDataManager.INSTANCE.getCurrentData().keySet(), builder))
                                .executes(context -> {
                                    String pattern = StringArgumentType.getString(context, "pattern");
                                    CustomItemMaxStackSizeDataManager.INSTANCE.remove(pattern, commandBuildContext);
                                    Component nameDisplay = getNameComponent(pattern);
                                    context.getSource().sendSuccess(
                                            () -> //?> 1.19.4
                                             Component.translatable("igny.command.CustomItemMaxStackSize.remove_success", nameDisplay), true);
                                    return 1;
                                })))
                .then(Commands.literal("clear")
                        .executes(context -> {
                            CustomItemMaxStackSizeDataManager.INSTANCE.clearData();
                            context.getSource().sendSuccess(
                                    () -> //?> 1.19.4
                                     Component.translatable("igny.command.CustomItemMaxStackSize.clear_success"), true);
                            return 1;
                        }))
                .then(Commands.literal("list")
                        .executes(context -> {
                            Map<String, Integer> stacks = CustomItemMaxStackSizeDataManager.INSTANCE.getCurrentData();
                            if (stacks.isEmpty()) {
                                context.getSource().sendSuccess(
                                        () -> //?> 1.19.4
                                         Component.translatable("igny.command.CustomItemMaxStackSize.list_empty"), false);
                                return 1;
                            }
                            context.getSource().sendSuccess(
                                    () -> //?> 1.19.4
                                     Component.translatable("igny.command.CustomItemMaxStackSize.list_header").withStyle(ChatFormatting.GOLD), false);
                            stacks.forEach((pattern, size) -> {
                                Component deleteButton = Component.literal("[X] ")
                                        .withStyle(ChatFormatting.RED)
                                        .withStyle(style -> style
                                                //#if >= 1.21.5
                                                /*$$.withClickEvent(new ClickEvent.RunCommand("/customItemMaxStackSize remove " + pattern))
                                                .withHoverEvent(new HoverEvent.ShowText(Component.translatable("igny.command.CustomItemMaxStackSize.click_to_remove"))));$$*/
                                                //#else
                                                .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/customItemMaxStackSize remove " + "\"" + pattern + "\""))
                                                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.translatable("igny.command.CustomItemMaxStackSize.click_to_remove"))));
                                                //#endif
                                ChatFormatting color = pattern.startsWith("#") || pattern.startsWith("*") ? ChatFormatting.YELLOW : ChatFormatting.AQUA;
                                MutableComponent nameComponent = getNameComponent(pattern).withStyle(color)
                                            .withStyle(style ->
                                                    style.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal(pattern))) //#replace >= 1.21.5 ? style.withHoverEvent(new HoverEvent.ShowText(Component.literal(pattern)))
                                            );
                                MutableComponent sizeComponent = Component.literal(": " + size).withStyle(ChatFormatting.WHITE);
                                context.getSource().sendSuccess(
                                        () -> //?> 1.19.4
                                        Component.empty().append(deleteButton).append(nameComponent).append(sizeComponent), false);
                            });
                            return 1;
                        }))
        );
        //#endif
    }

    private static MutableComponent getNameComponent(String pattern) {
        if (!pattern.startsWith("#") || pattern.startsWith("*")) {
            ResourceLocation res = ResourceLocation.tryParse(pattern);
            if (res != null) {
                Item item = BuiltInRegistries.ITEM.
                        get(res); //#replace >= 1.21.2 ? getValue(res);
                if (item != BuiltInRegistries.ITEM.
                        get(BuiltInRegistries.ITEM.getDefaultKey()) //#replace >= 1.21.2 ? getValue(BuiltInRegistries.ITEM.getDefaultKey())
                ) {
                    return Component.translatable(item.getDescriptionId());
                }
            }
        }
        return Component.literal(pattern);
    }

    public static String getRawArgumentString(com.mojang.brigadier.context.CommandContext<CommandSourceStack> context, String argumentName) {
        String raw = context.getNodes().stream()
                .filter(node -> node.getNode().getName().equals(argumentName))
                .findFirst()
                .map(node -> context.getInput().substring(node.getRange().getStart(), node.getRange().getEnd()))
                .orElse("");

        if (!raw.isEmpty() && !raw.contains(":")) {
            if (raw.startsWith("#")) {
                return "#minecraft:" + raw.substring(1);
            } else {
                return "minecraft:" + raw;
            }
        }
        return raw;
    }
}