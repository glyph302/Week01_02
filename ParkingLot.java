public class ParkingLot {
private static String[] spots = new String[500]; // 500 spots [cite:210]
public static void main(String[] args) {
System.out.println("Plate ABC-1234: " + parkVehicle("ABC-1234"));
System.out.println("Plate ABC-1235 (Collision): " + parkVehicle("ABC-1235"));
}
private static int hash(String plate) {
return Math.abs(plate.hashCode() % spots.length);
}
public static String parkVehicle(String licensePlate) {
int index = hash(licensePlate);
int probes = 0;

// Linear Probing: spot, spot+1, spot+2... [cite: 225]
while (spots[index] != null) {
index = (index + 1) % spots.length;
probes++;
if (probes == spots.length) return "Parking Lot Full";
}
spots[index] = licensePlate;
return "Assigned spot #" + index + " after " + probes + "probes";
}
}