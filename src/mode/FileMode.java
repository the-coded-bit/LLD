package mode;

import commands.CommandExecutorFactory;
import models.Command;
import utils.OutputPrinter;

import java.io.*;

public class FileMode extends Mode {
    private String fileName;

    public FileMode(final CommandExecutorFactory commandExecutorFactory, OutputPrinter outputPrinter, String fileName) {
        super(commandExecutorFactory, outputPrinter);
        this.fileName = fileName;
    }

    @Override
    public void process() throws IOException {
        outputPrinter.welcome();

        final File file = new File(fileName);
        final BufferedReader br;

        try{
            br = new BufferedReader(new FileReader(file));
        } catch (FileNotFoundException e) {
            outputPrinter.print("File not found");
            return;
        }

        String inputLine = br.readLine();
        while (inputLine != null) {
            final Command command = new Command(inputLine);
            processCommand(command);
            inputLine = br.readLine();
        }
    }
}
