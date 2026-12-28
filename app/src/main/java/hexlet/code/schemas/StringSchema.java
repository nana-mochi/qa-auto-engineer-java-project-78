package hexlet.code.schemas;

public class StringSchema extends BaseSchema<String> {
    private Integer minLength;
    private String contains;

    @Override
    public StringSchema required() {
        this.required = true;
        return this;
    }

    public StringSchema minLength(int length) {
        this.minLength = length;
        return this;
    }

    public StringSchema contains(String substring) {
        this.contains = substring;
        return this;
    }

    @Override
    protected boolean isMissing(String value) {
        return value == null || value.isEmpty();
    }

    @Override
    protected boolean checkValue(String value) {
        if (minLength != null && value.length() < minLength) {
            return false;
        }
        if (contains != null && !value.contains(contains)) {
            return false;
        }
        return true;
    }
}