public class CommandMain { public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command fanOn = new FanOnCommand(fan);
        Command fanOff = new FanOffCommand(fan);

        RemoteControl remote = new RemoteControl();
        remote.pressButton(lightOn);
        remote.pressButton(fanOn);
        remote.pressButton(lightOff);
        remote.pressButton(fanOff);

        System.out.println("Undo last two actions:");
        remote.pressUndo();
        remote.pressUndo();
} }