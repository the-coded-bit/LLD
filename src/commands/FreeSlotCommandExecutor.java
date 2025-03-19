package commands;

import models.Command;
import services.ParkingLotService;
import utils.OutputPrinter;

import java.util.List;

public class FreeSlotCommandExecutor extends CommandExecutor {
    public static final String COMMAND_NAME = "free_slot";

    public FreeSlotCommandExecutor(ParkingLotService parkingLotService, OutputPrinter outputPrinter) {
        super(parkingLotService, outputPrinter);
    }

    @Override
    public boolean validate(final Command command) {
        final List<String> params = command.getParams();
        if (params.size() != 1) {
            return false;
        }
        try {
            Integer.parseInt(params.get(0));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void execute(final Command command) {
        final int slotNum = Integer.parseInt(command.getParams().get(0));
        parkingLotService.makeSlotFree(slotNum);
        outputPrinter.print("Slot number " + slotNum + " is free");
    }
}
