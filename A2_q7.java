public class A2_q7 {
    public static void main(String[] args) {
        double radiusKm = 6378; // Earth's radius in km
        double pi = Math.PI;

        // Volume of sphere = (4/3) * π * r^3
        double volumeKm3 = (4.0 / 3.0) * pi * Math.pow(radiusKm, 3);

        // 1 km = 0.621371 miles → convert radius
        double radiusMiles = radiusKm * 0.621371;
        double volumeMiles3 = (4.0 / 3.0) * pi * Math.pow(radiusMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " + volumeKm3 +
                           " and cubic miles is " + volumeMiles3);
    }
}
