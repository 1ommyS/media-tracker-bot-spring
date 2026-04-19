package com.indistudia.mediatrackerbotspring.bot;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.context.SmartLifecycle;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.generics.BotSession;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Slf4j
@Component
@RequiredArgsConstructor
public class BotRunner implements SmartLifecycle {
    private final MediaTrackerBot mediaTrackerBot;
    private volatile BotSession botSession;
    private volatile boolean running;

    @Override
    public synchronized void start() {
        if (running) {
            return;
        }
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botSession = botsApi.registerBot(mediaTrackerBot);
            running = true;
            log.info("Telegram bot started: {}", mediaTrackerBot.getBotUsername());
        } catch (Exception e) {
            throw new IllegalStateException("Failed to start telegram bot", e);
        }
    }

    @Override
    public synchronized void stop() {
        if (botSession != null) {
            botSession.stop();
            botSession = null;
        }
        running = false;
        log.info("Telegram bot stopped");
    }

    @Override
    public void stop(Runnable callback) {
        stop();
        callback.run();
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    @Override
    public boolean isAutoStartup() {
        return true;
    }
}
