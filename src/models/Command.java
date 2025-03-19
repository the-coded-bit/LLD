package models;

import exceptions.InvalidCommandException;

import java.util.Arrays;
import java.util.List;

public class Command {
    private static final String delimiter = " ";
    private final String commandName;
    private final List<String> params;

    public String getCommandName() {
        return commandName;
    }

    public List<String> getParams() {
        return params;
    }

    public Command(final String inputLine) {
        List<String> tokens = Arrays.stream(inputLine.trim().split(delimiter))
                .map(String::trim)
                .filter(token -> (!token.isEmpty()))
                .toList();

        if (tokens.isEmpty()) {
            throw new InvalidCommandException();
        }

        commandName = tokens.get(0).toLowerCase();
        params = tokens.subList(1, tokens.size());
    }
}
