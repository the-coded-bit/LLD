package commands;

import models.Command;
import models.ParkingLot;
import models.ParkingStrategy.NaturalOrderParkingStrategy;
import services.ParkingLotService;
import utils.OutputPrinter;

import java.util.List;

public class CreateParkingLotCommandExecutor extends CommandExecutor {
    public static final String COMMAND_NAME = "create_parking_lot";

    public CreateParkingLotCommandExecutor(final ParkingLotService service, final OutputPrinter outputPrinter) {
        super(service, outputPrinter);
    }

    public boolean validate(final Command command) {
        final List<String> params = command.getParams();
        if(params.size() != 1) {
            return false;
        }
        try {
            Integer.parseInt(params.get(0));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void execute(final Command command) {
        final int capacity = Integer.parseInt(command.getParams().get(0));
        ParkingLot parkingLot = new ParkingLot(capacity);
        parkingLotService.createParkingLot(parkingLot, new NaturalOrderParkingStrategy());

        outputPrinter.print("Created Parking Lot with " + parkingLot.getCapacity() + " slots");
    }
}
