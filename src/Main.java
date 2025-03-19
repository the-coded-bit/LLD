import commands.CommandExecutorFactory;
import exceptions.InvalidModeException;
import mode.FileMode;
import mode.InteractiveMode;
import services.ParkingLotService;
import utils.OutputPrinter;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        ParkingLotService parkingLotService = new ParkingLotService();
        OutputPrinter outputPrinter = new OutputPrinter();
        CommandExecutorFactory commandExecutorFactory = new CommandExecutorFactory(parkingLotService);

        if(isInteractiveMode(args)) {
            new InteractiveMode(commandExecutorFactory, outputPrinter).process();
        } else if(isFileInputMode(args)) {
            new FileMode(commandExecutorFactory, outputPrinter, args[0]).process();
        } else {
            throw new InvalidModeException();
        }
    }

    private static boolean isFileInputMode(final String[] args) {
        return args.length == 1;
    }


    private static boolean isInteractiveMode(final String[] args) {
        return args.length == 0;
    }
}