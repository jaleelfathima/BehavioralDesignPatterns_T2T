public class ObserverCommandMain { public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();

        Command lightOn = new LightOnCommand(light);
        Command fanOn = new FanOnCommand(fan);

        RemoteControlWithObserver remote = new RemoteControlWithObserver();
        remote.addObserver(new CommandLogger());

        remote.pressButton(lightOn, "LightOn");
        remote.pressButton(fanOn, "FanOn");
        remote.pressUndo();
} }