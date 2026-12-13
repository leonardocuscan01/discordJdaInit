package ProjectJda.command;

import ProjectJda.Interfaces.CommandInterface;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class PongCommand implements CommandInterface {

    /**
     * Comando que mede o ping e o termpo de rest da api.
     *
     * @param event evento de requicição.
     */
    @Override
    public void run(SlashCommandInteractionEvent event) {

        long gatewayPing = event.getJDA().getGatewayPing();
        event.getJDA().getRestPing().queue(restPing -> {
            event.reply(
                    "🏓 **Pong**\n" +
                            "- **Gateway: **" + gatewayPing + "ms\n" +
                            "- **Rest api:** " + restPing + "ms"
                    ).setEphemeral(true).queue();
        });

    }

    @Override
    public String getId() {
        return "ping";
    }

    @Override
    public CommandData getCommandData() {
        return Commands.slash(getId(), "Mostra o ping do servidor");
    }
}
