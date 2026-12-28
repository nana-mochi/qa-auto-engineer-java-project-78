package hexlet.code;

import hexlet.code.schemas.NumberSchema;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NumberSchemaTest {

    @Test
    void testDefaultAndRequired() {
        Validator v = new Validator();
        NumberSchema schema = v.number();

        assertTrue(schema.isValid(null));
        assertTrue(schema.positive().isValid(null));

        schema.required();

        assertFalse(schema.isValid(null));
        assertTrue(schema.isValid(10));
        assertFalse(schema.isValid(-10));
        assertFalse(schema.isValid(0));
    }

    @Test
    void testRange() {
        Validator v = new Validator();
        NumberSchema schema = v.number().required().range(5, 10);

        assertTrue(schema.isValid(5));
        assertTrue(schema.isValid(7));
        assertTrue(schema.isValid(10));
        assertFalse(schema.isValid(4));
        assertFalse(schema.isValid(11));
    }

    @Test
    void testRangeOverride() {
        Validator v = new Validator();
        NumberSchema schema = v.number();

        schema.range(5, 10);
        assertTrue(schema.isValid(5));
        assertTrue(schema.isValid(10));

        schema.range(-5, 5);
        assertFalse(schema.isValid(10));
        assertTrue(schema.isValid(5));
        assertTrue(schema.isValid(-5));
    }

    @Test
    void testCombinedRestrictions() {
        Validator v = new Validator();
        NumberSchema schema = v.number().required().positive().range(1, 10);

        assertTrue(schema.isValid(1));
        assertTrue(schema.isValid(10));
        assertFalse(schema.isValid(0));
        assertFalse(schema.isValid(-1));
        assertFalse(schema.isValid(11));
    }
}