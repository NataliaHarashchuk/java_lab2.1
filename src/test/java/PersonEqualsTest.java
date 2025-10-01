import com.google.gson.Gson;
import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonEqualsTest {

    @Test
    public void testEqualsContract() {
        // Використовуємо EqualsVerifier для перевірки контракту equals/hashCode
        EqualsVerifier.forClass(org.example.Person.class)
                .verify();
    }

    @Test
    public void testEqualsWithSameValues() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Шевченко", "Тарас", 30);

        assertEquals(person1, person2);
        assertEquals(person1.hashCode(), person2.hashCode());
    }

    @Test
    public void testEqualsWithDifferentValues() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Франко", "Іван", 35);

        assertNotEquals(person1, person2);
    }

    @Test
    public void testEqualsWithDifferentLastName() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Франко", "Тарас", 30);

        assertNotEquals(person1, person2);
    }

    @Test
    public void testEqualsWithDifferentFirstName() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Шевченко", "Іван", 30);

        assertNotEquals(person1, person2);
    }

    @Test
    public void testEqualsWithDifferentAge() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Шевченко", "Тарас", 35);

        assertNotEquals(person1, person2);
    }

    @Test
    public void testEqualsWithNull() {
        org.example.Person person = new org.example.Person("Шевченко", "Тарас", 30);

        assertNotEquals(person, null);
    }

    @Test
    public void testEqualsReflexive() {
        org.example.Person person = new org.example.Person("Шевченко", "Тарас", 30);

        assertEquals(person, person);
    }

    @Test
    public void testEqualsSymmetric() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Шевченко", "Тарас", 30);

        assertEquals(person1, person2);
        assertEquals(person2, person1);
    }

    @Test
    public void testEqualsTransitive() {
        org.example.Person person1 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person2 = new org.example.Person("Шевченко", "Тарас", 30);
        org.example.Person person3 = new org.example.Person("Шевченко", "Тарас", 30);

        assertEquals(person1, person2);
        assertEquals(person2, person3);
        assertEquals(person1, person3);
    }

    @Test
    public void testJsonSerializationDeserialization() {
        org.example.Person original = new org.example.Person("Шевченко", "Тарас", 30);

        Gson gson = new Gson();
        String json = gson.toJson(original);
        org.example.Person deserialized = gson.fromJson(json, org.example.Person.class);

        assertEquals(original, deserialized);
        assertEquals(original.hashCode(), deserialized.hashCode());
    }

    @Test
    public void testJsonWithNullFields() {
        org.example.Person original = new org.example.Person(null, null, 0);

        Gson gson = new Gson();
        String json = gson.toJson(original);
        org.example.Person deserialized = gson.fromJson(json, org.example.Person.class);

        assertEquals(original, deserialized);
    }
}