public class Value {

    public String type;         // "integer", "real", "text"
    public Object value;        // Integer, Double, String


    public Value(String type, Object value) {
        this.type = type;
        this.value = value;
    }


    public boolean isNumeric() {
        return type.equals("integer") || type.equals("real");
    }

    public boolean isText() {
        return type.equals("text");
    }


    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
