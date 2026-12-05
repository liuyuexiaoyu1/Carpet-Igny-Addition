package com.liuyue.igny.utils;

import com.liuyue.igny.IGNYSettings;
import com.liuyue.igny.rule.CommandPermissionLevel;
import net.minecraft.commands.CommandSourceStack;
import carpet.patches.EntityPlayerMPFake;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

//?>= 1.21.11 ? import net.minecraft.commands.Commands;

import java.util.Locale;

public class CommandUtil {
    public static boolean canDropEnderChest(CommandSourceStack source, ServerPlayer targetPlayer) {
        if (source == null) return false;

        if (!(targetPlayer instanceof EntityPlayerMPFake)) {
            //#if >= 26.4
            //$$ return source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.GAMEMASTERS));
            //#elseif >= 1.21.11
            //$$ return Commands.LEVEL_GAMEMASTERS.check(source.permissions());
            //#else
            return source.hasPermission(2);
            //#endif
        }

        return IGNYSettings.COMMAND_PLAYER_ENDER_CHEST_DROP.value().canExecute(source);
    }

    public static boolean canUseCommand(Player source, Object commandLevel) {
        if (source == null) return false;
        if (commandLevel instanceof Boolean) {
            return (Boolean) commandLevel;
        }
        if (commandLevel instanceof CommandPermissionLevel cpl) {
            return cpl.canExecute(source);
        }
        if (commandLevel instanceof String) {
            final String levelStr = ((String) commandLevel).toLowerCase(Locale.ENGLISH);

            switch (levelStr) {
                case "true": return true;
                case "false": return false;
                case "ops": return hasPermissionLevel(source, 2);
            }

            if (levelStr.length() == 1) {
                char c = levelStr.charAt(0);
                if (c >= '0' && c <= '4') {
                    return hasPermissionLevel(source, c - '0');
                }
            }
        }

        return false;
    }

    public static boolean hasPermissionLevel(Player source, int level) {
        //#if >= 26.4
        //$$ return switch (level) {
        //$$     case 0 -> source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.ALL));
        //$$     case 1 -> source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.MODERATORS));
        //$$     case 2 -> source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.GAMEMASTERS));
        //$$     case 3 -> source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.ADMINS));
        //$$     case 4 -> source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.OWNERS));
        //$$     default -> false;
        //$$ };
        //#elseif >= 1.21.11
        //$$ return switch (level) {
        //$$     case 0 -> Commands.LEVEL_ALL.check(source.permissions());
        //$$     case 1 -> Commands.LEVEL_MODERATORS.check(source.permissions());
        //$$     case 2 -> Commands.LEVEL_GAMEMASTERS.check(source.permissions());
        //$$     case 3 -> Commands.LEVEL_ADMINS.check(source.permissions());
        //$$     case 4 -> Commands.LEVEL_OWNERS.check(source.permissions());
        //$$     default -> false;
        //$$ };
        //#else
        return source.hasPermissions(level);
        //#endif
    }

    public static boolean canDropEnderChest(CommandSourceStack source) {
        if (source == null) return false;
        //#if >= 26.4
        //$$ return source.permissions().hasPermission(new net.minecraft.server.permissions.Permission.HasCommandLevel(net.minecraft.server.permissions.PermissionLevel.GAMEMASTERS));
        //#elseif >= 1.21.11
        //$$ return Commands.LEVEL_GAMEMASTERS.check(source.permissions());
        //#else
        return source.hasPermission(2);
        //#endif
    }
}
