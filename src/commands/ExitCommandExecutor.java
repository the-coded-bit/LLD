package commands;

import models.Command;
import services.ParkingLotService;
import utils.OutputPrinter;

public class ExitCommandExecutor extends CommandExecutor {
    public static final String COMMAND_NAME = "exit";

    public ExitCommandExecutor(ParkingLotService parkingLotService, final OutputPrinter outputPrinter) {
        super(parkingLotService, outputPrinter);
    }

    @Override
    public void execute(Command command) {
        outputPrinter.print("end");
    }

    @Override
    public boolean validate(Command command) {
        return command.getParams().isEmpty();
    }
}
