package ru.victory.studies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.ParseMode;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.victory.config.BotConfig;

import static ru.victory.control.MessageConstructor.constructMessage;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Autowired
    private BotConfig botConfig;

    @Override
    public void onUpdateReceived(Update update) {
        System.out.println("onUpdateReceived");
        String chatId = update.getMessage().getChatId().toString();
        String messageText = update.getMessage().getText();
//        processingMessage
//        sendMessageToUser(chatId, messageText);
        sendMessageToUser(chatId, "пошел нахуй");

    }

    @Override
    public String getBotToken() {
        return botConfig.getToken();
//        return "8586226846:AAFS6CpvaPhtJpvdStwYmXRw0xHJTyykuuM";
    }

    @Override
    public String getBotUsername() {
        return botConfig.getBotName();
//        return "atttttta_bot";
    }

//    обработка сообщения
    private void processingMessage(String message) {

    }

    private void sendMessageToUser(String chatId, String messageText) {
        SendMessage sendMessage = constructMessage(chatId, messageText);
        sendMessage.setParseMode(ParseMode.HTML);
        sendMessageToUser(sendMessage);
    }

    private void sendMessageToUser(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}