import java.util.Scanner;

class Weather {
    private String city;
    private String temperature;
    private String humidity;
    private String condition;

    public Weather(String city, String temperature, String humidity, String condition) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.condition = condition;
    }

    public void display() {
        System.out.println("\n------ Weather Report ------");
        System.out.println("City: " + city);
        System.out.println("Temperature: " + temperature);
        System.out.println("Humidity: " + humidity);
        System.out.println("Condition: " + condition);
        System.out.println("----------------------------\n");
    }
}

public class WeatherApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter city name: ");
        String city = sc.nextLine().toLowerCase();

        Weather weather;

        switch (city) {
            case "hyderabad":
                weather = new Weather("Hyderabad", "30°C", "60%", "Sunny");
                break;
            case "delhi":
                weather = new Weather("Delhi", "28°C", "70%", "Cloudy");
                break;
            case "mumbai":
                weather = new Weather("Mumbai", "32°C", "80%", "Humid");
                break;
            case "chennai":
                weather = new Weather("Chennai", "33°C", "75%", "Hot");
                break;
            default:
                weather = new Weather("Unknown City", "N/A", "N/A", "No Data Available");
                break;
        }

        weather.display();
    }
}
