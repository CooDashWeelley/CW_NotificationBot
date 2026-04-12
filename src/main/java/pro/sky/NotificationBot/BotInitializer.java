package pro.sky.NotificationBot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.BotSession;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotInitializer {
    private final Logger log = LoggerFactory.getLogger(BotInitializer.class);
    private final RemainderBot remainderBot;
    private TelegramBotsApi telegramBotsApi;
    private BotSession botSession;

    public BotInitializer(RemainderBot remainderBot) {
        this.remainderBot = remainderBot;
    }

    @PostConstruct
    public void init() {
        try {
            log.info("bot starting");
            telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
            botSession = telegramBotsApi.registerBot(remainderBot);
            log.info("bot started");
        } catch (TelegramApiException e) {
            log.info("exception");
            throw new RuntimeException(e);
        }
    }

    @PreDestroy
    public void destroy() {
        if (botSession != null) {
            log.info("bot stoping");
            try {
//                botSession.stop();
                remainderBot.onClosing();
                log.info("bot stopped");
            } catch (Exception e) {
                log.info("error to stoping");
            }
        }
    }
}
