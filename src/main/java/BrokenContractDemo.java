import java.util.*;

public class BrokenContractDemo {
    // BROKEN: equals overridden, hashCode is not
    static class BrokenKey {
        int id;

        BrokenKey(int id) { this.id = id; }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof BrokenKey)) return false;
            return id == ((BrokenKey) obj).id;
        }
        // hashCode not overridden — uses Object's memory-based implementation
    }

    // BROKEN: hashCode only uses x, but equals uses both x and y
    static class InconsistentKey {
        int x, y;

        InconsistentKey(int x, int y) { this.x = x; this.y = y; }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof InconsistentKey)) return false;
            InconsistentKey k = (InconsistentKey) obj;
            return x == k.x && y == k.y;
        }

        @Override
        public int hashCode() {
            return x; // y is ignored — inconsistent with equals
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Missing hashCode ---");
        Map<BrokenKey, String> map = new HashMap<>();
        BrokenKey k1 = new BrokenKey(100);
        BrokenKey k2 = new BrokenKey(100);

        map.put(k1, "found me");
        System.out.println("k1.equals(k2): " + k1.equals(k2));
        System.out.println("k1 hashCode: " + k1.hashCode());
        System.out.println("k2 hashCode: " + k2.hashCode());
        System.out.println("get(k1): " + map.get(k1));
        System.out.println("get(k2): " + map.get(k2)); // null — wrong bucket

        System.out.println("\n--- Inconsistent fields ---");
        Set<InconsistentKey> set = new HashSet<>();
        InconsistentKey a = new InconsistentKey(1, 2);
        InconsistentKey b = new InconsistentKey(1, 3);

        set.add(a);
        set.add(b);

        // Same hash (both have x=1), but not equal — ends up in same bucket
        // HashSet correctly keeps both, but performance degrades with many collisions
        System.out.println("Set size: " + set.size());
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("Same hashCode: " + (a.hashCode() == b.hashCode()));
    }
}