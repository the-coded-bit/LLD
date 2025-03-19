package mode;

import commands.CommandExecutorFactory;
import commands.ExitCommandExecutor;
import models.Command;
import utils.OutputPrinter;

import java.io.IOException;
import java.util.Scanner;

public class InteractiveMode extends Mode {
    public InteractiveMode(final CommandExecutorFactory commandExecutorFactory, final OutputPrinter outputPrinter) {
        super(commandExecutorFactory, outputPrinter);
    }

    @Override
    public void process() throws IOException {
        outputPrinter.welcome();
        final Scanner sc = new Scanner(System.in);

        while (true) {
            final String input = sc.nextLine();
            final Command command = new Command(input);

            processCommand(command);

            if(command.getCommandName().equals(ExitCommandExecutor.COMMAND_NAME)) {
                break;
            }
        }
    }
}
