package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    private Integer expectedSize;

    @Override
    public MapSchema required() {
        this.required = true;
        return this;
    }

    public MapSchema sizeof(int size) {
        this.expectedSize = size;
        return this;
    }

    @Override
    protected boolean checkValue(Map<?, ?> value) {
        if (expectedSize != null && value.size() != expectedSize) {
            return false;
        }
        return true;
    }
}