import java.util.*;
public class RemoteControlWithObserver {
    private Stack<Command> commandHistory = new Stack<>();
    private List<CommandObserver> observers = new ArrayList<>();
    public void addObserver(CommandObserver observer) { observers.add(observer); }
    private void notifyObservers(String message) { for (CommandObserver o : observers) { o.onCommandExecuted(message); } }
    public void pressButton(Command command, String commandName) { command.execute(); commandHistory.push(command); notifyObservers(commandName + " executed!"); }
    public void pressUndo() { if (!commandHistory.isEmpty()) { Command lastCommand = commandHistory.pop(); lastCommand.undo(); notifyObservers("Undo executed!"); } }
}