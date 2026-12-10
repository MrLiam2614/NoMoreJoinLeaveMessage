package net.mrliam2614.nomorejoinleavemessage;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.mrliam2614.nomorejoinleavemessage.config.ConfigManager;
import net.mrliam2614.nomorejoinleavemessage.config.impl.NotificationConfig;

public final class NoMoreJoinLeaveMessage
        implements ModInitializer {

    private NotificationConfig config;

    @Override
    public void onInitialize() {
        System.out.println("[NoMoreJoinLeaveMessage] Initializing...");
        config = ConfigManager.loadConfig(NotificationConfig.class);

        if (config == null) {
            config = new NotificationConfig();
        }

        ServerMessageEvents.ALLOW_GAME_MESSAGE.register(
                (server, message, overlay) -> {

                    if (overlay || !(message.getContents()
                            instanceof TranslatableContents contents)) {
                        return true;
                    }

                    boolean allowed = MessageFilter.allow(
                            contents.getKey(), config
                    );

                    if (!allowed && !config.isDisableOnConsole()) {
                        server.sendSystemMessage(message);
                    }

                    return allowed;
                });
    }
}