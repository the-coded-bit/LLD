package commands;

import exceptions.NoFreeSlotAvailableException;
import models.Car;
import models.Command;
import services.ParkingLotService;
import utils.OutputPrinter;

public class ParkCommandExecutor extends  CommandExecutor {
    public static final String COMMAND_NAME = "park";
    public ParkCommandExecutor(final ParkingLotService parkingLotService, final OutputPrinter outputPrinter) {
        super(parkingLotService, outputPrinter);
    }

    @Override
    public boolean validate(final Command command) {
        return command.getParams().size() == 2;
    }


    @Override
    public void execute(final Command command) {
        final Car car = new Car(command.getParams().get(0), command.getParams().get(1));
        try {
            final int slot = parkingLotService.parkCar(car);
            outputPrinter.print("Allocated slot number: " + slot);
        } catch (NoFreeSlotAvailableException exception) {
            outputPrinter.print("Parking Lot is full");
        }
    }
}
