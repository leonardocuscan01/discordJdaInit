package ProjectJda.control.event;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class OnMessageEvent extends ListenerAdapter {


    /**
     * Recebe as requicições de mensagens dos chats
     *
     * @param event evento do jda com as informações da mensagem.
     */
    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) {
            return;
        }
        Message message = event.getMessage();
        String messageContent = message.getContentRaw();

        if (messageContent.startsWith("!") && messageContent.equalsIgnoreCase("!ping")) {
            event.getChannel().sendMessage("pong").queue();
        }

    }
}
