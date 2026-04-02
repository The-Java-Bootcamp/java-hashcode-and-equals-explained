import java.util.*;

public class HashMapMechanicsDemo {
    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Point)) return false;
            Point p = (Point) obj;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {
        Map<Point, String> locations = new HashMap<>();

        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4); // Different object, same logical value
        Point p3 = new Point(5, 6);

        locations.put(p1, "Warehouse");
        locations.put(p3, "Depot");

        System.out.println("Retrieve with p1 (original): " + locations.get(p1));
        System.out.println("Retrieve with p2 (equal copy): " + locations.get(p2));
        System.out.println("p1 == p2: " + (p1 == p2));
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("Same hashCode: " + (p1.hashCode() == p2.hashCode()));

        Set<Point> visited = new HashSet<>();
        visited.add(p1);
        boolean addedDuplicate = visited.add(p2);

        System.out.println("\nAdded duplicate to set: " + addedDuplicate);
        System.out.println("Set size: " + visited.size());
        System.out.println("Contains p2: " + visited.contains(p2));
    }
}