public class ObserverMain {
    public static void main(String[] args) throws InterruptedException {
        WeatherStation station = new WeatherStation();
        Observer phone = new PhoneDisplay();
        Observer tv = new TVDisplay();
        Observer web = new WebDashboard();

        station.addObserver(phone);
        station.addObserver(tv);
        station.addObserver(web);

        station.setWeather(26, 58);
        Thread.sleep(1000);
        station.setWeather(28, 60);

        station.removeObserver(tv);
        station.setWeather(30, 65);
    }
}