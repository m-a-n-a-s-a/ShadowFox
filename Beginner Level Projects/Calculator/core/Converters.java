
package core;
public class Converters {
    
    
  
    public static double celsiusToFahrenheit(double c) { return (c * 9 / 5) + 32; }
    public static double fahrenheitToCelsius(double f) { return (f - 32) * 5 / 9; }

    public static double usdToEur(double usd) {
        double rate = 0.85;
        return usd * rate;
    }
}


