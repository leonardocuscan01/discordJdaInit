package ProjectJda.config;

import ProjectJda.Interfaces.CommandInterface;
import ProjectJda.util.EventsGrap;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.EnumSet;
import java.util.List;

public class JdaConfig {

    private static JDA jda;


    /**
     * configuração  inicial de instancia, comandos e eventos do Jda.
     */
    public static void configJda() {

       // Configuração de token
       String token = Dotenv.load().get("TOKEN");
       List<CommandInterface> commandsInterface = EventsGrap.getListCommands();

       if (token == null) {
           System.err.println("O token é nulo, verifique o env e tente novamente");
           return;
       }

       JDABuilder jdaBuilder = JDABuilder.create(token, EnumSet.allOf(GatewayIntent.class));

       System.out.println("[info] " + EventsGrap.getEventsJda().size() + " Eventos adicionados");
       System.out.println("[info] " + commandsInterface.size() + " Comandos adicionados.");

       EventsGrap.getEventsJda().forEach(jdaBuilder::addEventListeners);


       jda = jdaBuilder.build();
       List<CommandData> commands = commandsInterface.stream().map(CommandInterface::getCommandData).toList();
       jda.updateCommands().addCommands(commands).queue();

   }

    /**
     * busca a instancia do jda (necessario ja ter configurado antes);
     *
     * @return uma instancia do jda.
     */
    public static JDA getJda() {
        return jda;
    }

}
