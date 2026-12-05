package com.liuyue.igny.tracker;

import com.liuyue.igny.helper.itemFlowTracker.ItemFlowTrackerSettings;
import com.liuyue.igny.helper.itemFlowTracker.core.Tracking;
import com.liuyue.igny.helper.itemFlowTracker.core.TrackingWatch;
import com.liuyue.igny.helper.itemFlowTracker.display.BlockHighlights;
import com.liuyue.igny.helper.itemFlowTracker.display.EntityHighlights;
import com.liuyue.igny.helper.itemFlowTracker.display.PathTrails;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

public final class ItemFlowTracker {

    private static boolean cleared = true;

    public static void tick(MinecraftServer server) {
        Tracking.sweepExhaustedSessions();

        if (!ItemFlowTrackerSettings.enabled()) {
            if (cleared) {
                clearAll();
                cleared = false;
            }
            return;
        }

        cleared = true;

        for (ServerLevel level : server.getAllLevels()) {
            BlockHighlights.tick(level);
            EntityHighlights.tick(level);
            PathTrails.tick(level);
        }

        PathTrails.expire();
    }

    public static void clearAll() {
        BlockHighlights.clear();
        EntityHighlights.clear();
        PathTrails.clear();
        TrackingWatch.clearAll();
        Tracking.clearAll();
    }
}
