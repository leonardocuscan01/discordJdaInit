package ProjectJda.control.event;

import ProjectJda.Interfaces.CommandInterface;
import ProjectJda.util.EventsGrap;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CommandEvent extends ListenerAdapter {

    /**
     * Recebe as requicições dos comandos.
     *
     * @param event dados sobre o comando.
     */

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        String name = event.getInteraction().getName();

        for (CommandInterface command : EventsGrap.getListCommands()) {

            if (command.getId().equalsIgnoreCase(name)) {
                command.run(event);
                return;
            }

        }
        System.err.println("Command not found!");


    }

}
