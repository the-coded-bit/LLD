package commands;

import models.Command;
import models.Slot;
import services.ParkingLotService;
import utils.OutputPrinter;

import java.util.List;

public class SlotForRegNumberCommandExecutor extends CommandExecutor {
    public static final String COMMAND_NAME = "slot_number_for_registration_number";

    public SlotForRegNumberCommandExecutor(final ParkingLotService parkingLotService, final OutputPrinter outputPrinter) {
        super(parkingLotService, outputPrinter);
    }

    @Override
    public boolean validate(final Command command) {
        return command.getParams().size() == 1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void execute(final Command command) {
        final List<Slot> occupiedSlots = parkingLotService.getOccupiedSlots();
        final String regNumberToFind = command.getParams().get(0);
        final List<Slot> foundSlot = occupiedSlots.stream()
                .filter(slot -> slot.getParkedCar().getRegistrationNumber().equals(regNumberToFind)).toList();
        if (!foundSlot.isEmpty()) {
            outputPrinter.print(Integer.toString(foundSlot.get(0).getSlotNumber()));
        } else {
            outputPrinter.print("Slot not found");
        }
    }
}
