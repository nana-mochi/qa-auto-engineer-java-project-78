package hexlet.code.schemas;

public abstract class BaseSchema<T> {
    protected boolean required = false;

    public BaseSchema<T> required() {
        this.required = true;
        return this;
    }

    public boolean isValid(T value) {
        if (isMissing(value)) {
            return !required;
        }
        return checkValue(value);
    }

    protected boolean isMissing(T value) {
        return value == null;
    }

    protected abstract boolean checkValue(T value);
}