package org.ayosynk.hubparkour.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

@Plugin(id = "hubparkour-velocity", name = "HubParkourVelocity", version = "1.0.0")
public class HubParkourVelocityPlugin {
    private static final MinecraftChannelIdentifier CHANNEL = MinecraftChannelIdentifier.from("hubparkour:records");

    private final ProxyServer proxy;
    private final Logger logger;
    private final LegacyComponentSerializer legacySerializer = LegacyComponentSerializer.legacySection();

    @Inject
    public HubParkourVelocityPlugin(ProxyServer proxy, Logger logger) {
        this.proxy = proxy;
        this.logger = logger;
    }

    @Subscribe
    public void onProxyInitialize(ProxyInitializeEvent event) {
        proxy.getChannelRegistrar().register(CHANNEL);
        logger.info("HubParkourVelocity listening on {}", CHANNEL.getId());
    }

    @Subscribe
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getIdentifier().equals(CHANNEL)) {
            return;
        }
        if (!(event.getSource() instanceof com.velocitypowered.api.proxy.ServerConnection)) {
            return;
        }
        String message = readMessage(event.getData());
        if (message == null || message.isBlank()) {
            return;
        }
        proxy.getAllPlayers().forEach(player -> player.sendMessage(legacySerializer.deserialize(message)));
    }

    private String readMessage(byte[] data) {
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(data))) {
            return in.readUTF();
        } catch (IOException ex) {
            logger.warn("Failed to read HubParkour message", ex);
            return null;
        }
    }
}
