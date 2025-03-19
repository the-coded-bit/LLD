package mode;

import commands.CommandExecutor;
import commands.CommandExecutorFactory;
import exceptions.InvalidCommandException;
import models.Command;
import utils.OutputPrinter;

import java.io.IOException;

public abstract class Mode {
    private CommandExecutorFactory commandExecutorFactory;
    protected OutputPrinter outputPrinter;

    public Mode(CommandExecutorFactory commandExecutorFactory, OutputPrinter outputPrinter) {
        this.commandExecutorFactory = commandExecutorFactory;
        this.outputPrinter = outputPrinter;
    }

    protected void processCommand(Command command) {
        CommandExecutor commandExecutor = commandExecutorFactory.getCommandExecutor(command);

        if(commandExecutor.validate(command)){
            commandExecutor.execute(command);
        } else {
            throw new InvalidCommandException();
        }
    }

    public abstract void process() throws IOException;
}
