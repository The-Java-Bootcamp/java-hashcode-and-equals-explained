import java.util.Objects;

public class ContractDemo {
    static class PersonBroken {
        String name;
        int age;

        PersonBroken(String name, int age) {
            this.name = name;
            this.age = age;
        }
        // Uses Object.equals() — reference equality only
        // Uses Object.hashCode() — based on memory address
    }

    static class PersonFixed {
        String name;
        int age;

        PersonFixed(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            PersonFixed other = (PersonFixed) obj;
            return age == other.age && Objects.equals(name, other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }

    public static void main(String[] args) {
        PersonBroken b1 = new PersonBroken("Alice", 25);
        PersonBroken b2 = new PersonBroken("Alice", 25);

        System.out.println("Default equals (b1, b2): " + b1.equals(b2));
        System.out.println("b1 hashCode: " + b1.hashCode());
        System.out.println("b2 hashCode: " + b2.hashCode());

        PersonFixed f1 = new PersonFixed("Alice", 25);
        PersonFixed f2 = new PersonFixed("Alice", 25);

        System.out.println("\nOverridden equals (f1, f2): " + f1.equals(f2));
        System.out.println("f1 hashCode: " + f1.hashCode());
        System.out.println("f2 hashCode: " + f2.hashCode());
        System.out.println("Same hash: " + (f1.hashCode() == f2.hashCode()));
    }
}