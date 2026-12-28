package hexlet.code;

import hexlet.code.schemas.BaseSchema;
import hexlet.code.schemas.MapSchema;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MapSchemaTest {

    @Test
    void testDefaultAndRequired() {
        Validator v = new Validator();
        MapSchema schema = v.map();

        assertTrue(schema.isValid(null));

        schema.required();

        assertFalse(schema.isValid(null));
        assertTrue(schema.isValid(new HashMap<>()));

        Map<String, String> data = new HashMap<>();
        data.put("key1", "value1");
        assertTrue(schema.isValid(data));
    }

    @Test
    void testSizeof() {
        Validator v = new Validator();
        MapSchema schema = v.map();

        Map<String, String> data = new HashMap<>();
        data.put("key1", "value1");

        schema.sizeof(2);
        assertFalse(schema.isValid(data));

        data.put("key2", "value2");
        assertTrue(schema.isValid(data));
    }

    @Test
    void testSizeofOverride() {
        Validator v = new Validator();
        MapSchema schema = v.map().sizeof(2);
        schema.sizeof(1);

        Map<String, String> data = new HashMap<>();
        data.put("key1", "value1");
        assertTrue(schema.isValid(data));
    }

    @Test
    void testShape() {
        Validator v = new Validator();
        MapSchema schema = v.map();

        Map<String, BaseSchema<String>> schemas = new HashMap<>();
        schemas.put("firstName", v.string().required());
        schemas.put("lastName", v.string().required().minLength(2));

        schema.shape(schemas);

        Map<String, String> human1 = new HashMap<>();
        human1.put("firstName", "John");
        human1.put("lastName", "Smith");
        assertTrue(schema.isValid(human1));

        Map<String, String> human2 = new HashMap<>();
        human2.put("firstName", "John");
        human2.put("lastName", null);
        assertFalse(schema.isValid(human2));

        Map<String, String> human3 = new HashMap<>();
        human3.put("firstName", "Anna");
        human3.put("lastName", "B");
        assertFalse(schema.isValid(human3));
    }

    @Test
    void testShapeWithSizeofAndOptionalFields() {
        Validator v = new Validator();
        Map<String, BaseSchema<String>> schemas = new HashMap<>();
        schemas.put("firstName", v.string().required());
        schemas.put("middleName", v.string()); // необязательное поле

        MapSchema schema = v.map().sizeof(2).shape(schemas);

        Map<String, String> human = new HashMap<>();
        human.put("firstName", "John");
        human.put("middleName", null);
        assertTrue(schema.isValid(human));

        human.put("extra", "value");
        assertFalse(schema.isValid(human)); // нарушен sizeof(2)
    }

    @Test
    void testNestedMapShape() {
        Validator v = new Validator();

        Map<String, BaseSchema<String>> userSchemas = new HashMap<>();
        userSchemas.put("name", v.string().required().minLength(2));

        MapSchema userSchema = v.map().shape(userSchemas);

        Map<String, BaseSchema<?>> rootSchemas = new HashMap<>();
        rootSchemas.put("user", userSchema);

        MapSchema rootSchema = v.map().shape(rootSchemas);

        Map<String, Object> user = new HashMap<>();
        user.put("name", "Alice");

        Map<String, Object> validRoot = new HashMap<>();
        validRoot.put("user", user);
        assertTrue(rootSchema.isValid(validRoot));

        Map<String, Object> invalidUser = new HashMap<>();
        invalidUser.put("name", "A");

        Map<String, Object> invalidRoot = new HashMap<>();
        invalidRoot.put("user", invalidUser);
        assertFalse(rootSchema.isValid(invalidRoot));
    }
}