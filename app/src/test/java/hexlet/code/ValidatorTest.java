package hexlet.code;

import hexlet.code.schemas.StringSchema;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidatorTest {

    @Test
    void testDefaultAndRequired() {
        Validator v = new Validator();
        StringSchema schema = v.string();

        assertTrue(schema.isValid(null));
        assertTrue(schema.isValid(""));

        schema.required();

        assertFalse(schema.isValid(null));
        assertFalse(schema.isValid(""));
        assertTrue(schema.isValid("what does the fox say"));
        assertTrue(schema.isValid("hexlet"));
    }

    @Test
    void testMinLengthAndContains() {
        Validator v = new Validator();
        StringSchema schema = v.string().minLength(5);

        assertTrue(schema.isValid(""));
        assertTrue(schema.isValid(null));

        assertFalse(schema.isValid("hex"));
        assertTrue(schema.isValid("hexlet"));

        schema.contains("hex");
        assertTrue(schema.isValid("hexlet"));
        assertFalse(schema.isValid("what does the fox say"));
    }

    @Test
    void testRuleOverride() {
        Validator v = new Validator();
        StringSchema schema = v.string();

        schema.contains("wh").isValid("what does the fox say");
        schema.contains("what").isValid("what does the fox say");
        assertFalse(schema.contains("whatthe").isValid("what does the fox say"));

        StringSchema schema2 = v.string();
        assertTrue(schema2.minLength(7).minLength(6).isValid("hexlet"));
    }

    @Test
    void testChain() {
        Validator v = new Validator();
        StringSchema schema = v.string().required().minLength(6).contains("hex");

        assertTrue(schema.isValid("hexlet"));

        assertFalse(schema.isValid("hex"));

        assertFalse(schema.isValid("abcdefgh"));
    }
}