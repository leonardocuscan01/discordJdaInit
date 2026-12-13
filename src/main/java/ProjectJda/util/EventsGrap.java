package ProjectJda.util;

import ProjectJda.Interfaces.CommandInterface;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfo;
import io.github.classgraph.ScanResult;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * classe responsavel por Automatiza o processo de listagem de eventos do jda.
 */
public class EventsGrap {

    /**
     * Busca e lista todos os eventos do jda que estendem ListenerAdapter.
     *
     * @return uma lista de eventos.
     */
    public static List<ListenerAdapter> getEventsJda() {
        ArrayList<ListenerAdapter> listenerAdapters = new ArrayList<>();

        try (ScanResult scanResult = new ClassGraph()
                .enableClassInfo()
                .enableClasspath()
                .acceptPackages("ProjectJda.control.event")
                .scan()
        ) {
            for (ClassInfo classInfo : scanResult.getAllSubclasses(ListenerAdapter.class)) {

                if(classInfo.isAbstract() || classInfo.isAbstract()) {
                    continue;
                }

                ListenerAdapter eventsClass = Class.forName(classInfo.getName()).asSubclass(ListenerAdapter.class).getConstructor().newInstance();
                listenerAdapters.add(eventsClass);

            }

            return listenerAdapters;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    /**
     * Lista e retorna todos os comandos que implementa CommandInterface.
     *
     * @return uma lista com os dados dos Comandos.
     */
    public static List<CommandInterface> getListCommands() {
        List<CommandInterface> classes = new ArrayList<>();

        try (ScanResult scanResult = new ClassGraph().
                enableClassInfo()
                .enableClasspath()
                .acceptPackages("corujaoProject.command")
                .scan()
        ) {

            System.out.println(scanResult.getAllClassesImplementing(CommandInterface.class.getName()).size() + "classes");

            for (ClassInfo classInfo : scanResult.getAllClassesImplementing(CommandInterface.class.getName())) {

                if (classInfo.isAbstract() || classInfo.isInterface()) {
                    continue;
                }

                CommandInterface instance = Class.forName(classInfo.getName()).asSubclass(CommandInterface.class).getDeclaredConstructor().newInstance();
                classes.add(instance);
            }

            return classes;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }

    }
}

