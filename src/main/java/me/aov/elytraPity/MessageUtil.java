package me.aov.elytraPity;

import java.util.Map;

public class MessageUtil {

    // Converts & codes + hex → Component
    public static Component parse(String msg) {
        if (msg == null) return Component.empty();

        // Convert legacy & codes to MiniMessage format
        msg = msg.replace("&", "§");

        // Parse using Adventure API (Paper)
        return LegacyComponentSerializer.legacySection().deserialize(msg);
    }

    // Sends a parsed message to a player
    public static void send(Player player, String msg) {
        player.sendMessage(parse(msg));
    }

    // Allows placeholders
    public static void send(Player player, String msg, Map<String, String> placeholders) {
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            msg = msg.replace("%" + entry.getKey() + "%", entry.getValue());
        }
        player.sendMessage(parse(msg));
    }
}
