package net.mrliam2614.nomorejoinleavemessage;

import net.mrliam2614.nomorejoinleavemessage.config.impl.NotificationConfig;

public final class MessageFilter {

    private MessageFilter() {}

    public static boolean allow(
            String key, NotificationConfig config) {

        if (key == null) return true;

        return switch (key) {
            case "multiplayer.player.joined",
                 "multiplayer.player.joined.renamed"
                    -> config.isJoinMessage();

            case "multiplayer.player.left"
                    -> config.isLeaveMessage();

            default -> true;
        };
    }
}