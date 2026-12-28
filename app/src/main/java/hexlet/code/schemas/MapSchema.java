package hexlet.code.schemas;

import java.util.Map;

public class MapSchema extends BaseSchema<Map<?, ?>> {
    private Integer expectedSize;
    private Map<String, ? extends BaseSchema<?>> shapes;

    @Override
    public MapSchema required() {
        this.required = true;
        return this;
    }

    public MapSchema sizeof(int size) {
        this.expectedSize = size;
        return this;
    }

    public MapSchema shape(Map<String, ? extends BaseSchema<?>> schemas) {
        this.shapes = schemas;
        return this;
    }

    @Override
    protected boolean checkValue(Map<?, ?> value) {
        if (expectedSize != null && value.size() != expectedSize) {
            return false;
        }
        if (shapes != null) {
            for (Map.Entry<String, ? extends BaseSchema<?>> entry : shapes.entrySet()) {
                String key = entry.getKey();
                BaseSchema<?> schema = entry.getValue();
                Object fieldValue = value.get(key);

                if (schema != null && !isValidField(schema, fieldValue)) {
                    return false;
                }
            }
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    private boolean isValidField(BaseSchema<?> schema, Object value) {
        return ((BaseSchema<Object>) schema).isValid(value);
    }
}