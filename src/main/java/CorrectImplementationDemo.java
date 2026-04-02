import java.util.*;

public class CorrectImplementationDemo {
    static class Employee {
        private final String id;
        private final String name;
        private final int age;
        private final String email;

        Employee(String id, String name, int age, String email) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.email = email;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Employee other = (Employee) obj;
            return age == other.age &&
                    Objects.equals(id, other.id) &&
                    Objects.equals(name, other.name) &&
                    Objects.equals(email, other.email);
        }

        @Override
        public int hashCode() {
            // Same fields as equals — this is the critical requirement
            return Objects.hash(id, name, age, email);
        }

        @Override
        public String toString() {
            return "Employee{id='" + id + "', name='" + name + "'}";
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("EMP001", "Alice", 30, "alice@example.com");
        Employee e2 = new Employee("EMP001", "Alice", 30, "alice@example.com");
        Employee e3 = new Employee("EMP002", "Bob", 25, "bob@example.com");

        Map<Employee, String> directory = new HashMap<>();
        directory.put(e1, "Engineering");
        directory.put(e3, "Marketing");

        System.out.println("e1.equals(e2): " + e1.equals(e2));
        System.out.println("Same hashCode: " + (e1.hashCode() == e2.hashCode()));
        System.out.println("Lookup with e2: " + directory.get(e2));

        Set<Employee> team = new HashSet<>();
        team.add(e1);
        team.add(e2); // Recognized as duplicate
        team.add(e3);

        System.out.println("\nSet size (expected 2): " + team.size());
        System.out.println("Contains e2: " + team.contains(e2));
    }
}