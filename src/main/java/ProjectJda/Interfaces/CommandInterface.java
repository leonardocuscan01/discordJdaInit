package ProjectJda.Interfaces;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;

/**
 * cria um comando do jda.
 */
public interface CommandInterface {
    void run(SlashCommandInteractionEvent event);
    String getId();
    CommandData getCommandData();
}
