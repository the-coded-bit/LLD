package commands;

import models.Car;
import models.Command;
import models.Slot;
import services.ParkingLotService;
import utils.OutputPrinter;

import java.util.List;

public class StatusCommandExecutor extends CommandExecutor {
    public static final String COMMAND_NAME = "status";

    public StatusCommandExecutor(final ParkingLotService parkingLotService, final OutputPrinter outputPrinter) {
        super(parkingLotService, outputPrinter);
    }

    @Override
    public boolean validate(final Command command) {
        return command.getParams().isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void execute(Command command) {
        final List<Slot> occupiedSlots = parkingLotService.getOccupiedSlots();

        if (occupiedSlots.isEmpty()) {
            outputPrinter.print("Slots are empty");
            return;
        }

        outputPrinter.print("Slot No.    Registration No    Colour");
        for (Slot slot : occupiedSlots) {
            final Car parkedCar = slot.getParkedCar();
            final String slotNumber = Integer.toString(slot.getSlotNumber());

            outputPrinter.print(padString(slotNumber, 12)
                    + padString(parkedCar.getRegistrationNumber(), 19) + parkedCar.getColor());
        }
    }

    private static String padString(final String word, final int length) {
        return word + " ".repeat(Math.max(0, length - word.length()));
    }
}
