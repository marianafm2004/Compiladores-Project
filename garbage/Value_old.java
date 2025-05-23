// generic class for all possible value types
public class Value_old {
  public static final Value_old VOID = new Value_old("void", null);

  private final String type; // data type
  private final Object value; // the actual value

  public Value_old(String type, Object value) {
    this.type = type;
    this.value = value;
  }

  public String getType() {
    return this.type;
  }

  public Object getValue() {
    return this.value;
  }

  @Override
  public String toString() {
    if (this.value != null) {
      return this.value.toString();
    }
    return "null";
  }

  // type conversion
  public Value_old convertTo(String targetType) {

    switch (targetType) {
      case "text":

        return new Value_old("text", String.valueOf(value));

      case "integer":

        if (value instanceof String) {
          return new Value_old("integer", Integer.parseInt((String) value));
        } else if (value instanceof Number) {
          return new Value_old("integer", ((Number) value).intValue());
        }
        break;

      case "real":

        if (value instanceof String) {
          return new Value_old("real", Double.parseDouble((String) value));
        } else if (value instanceof Number) {
          return new Value_old("real", ((Number) value).doubleValue());
        }
        break;

    }

    throw new RuntimeException("Cannot convert " + this.type + " to " + targetType);
  }

  // arithmetic expressions

  // adding
  public Value_old add(Value_old other) {

    // for integer types
    if (this.type.equals("integer") && other.getType().equals("integer")) {
      return new Value_old("integer", (Integer) this.value + (Integer) other.getValue());
    }

    // for real types
    if (this.type.equals("real") && other.getType().equals("real")) {
      return new Value_old("real", ((Number) this.value).doubleValue() + ((Number) other.getValue()).doubleValue());
    }

    // for text
    if (this.type.equals("text") && other.getType().equals("text")) {
      return new Value_old("text", this.toString() + other.toString());
    }

    // any other data type (program) - error
    throw new RuntimeException("Unsupported types for addition: " + this.type + " + " + other.type);
  }

  // subtracting
  public Value_old subtract(Value_old other) {

    // for integer types
    if (this.type.equals("integer") && other.getType().equals("integer")) {
      return new Value_old("integer", (Integer) this.value - (Integer) other.getValue());
    }

    // for real types
    if (this.type.equals("real") && other.getType().equals("real")) {
      return new Value_old("real", ((Number) this.value).doubleValue() - ((Number) other.getValue()).doubleValue());
    }

    // any other data type (program and text) - error
    throw new RuntimeException("Unsupported types for subtraction: " + this.type + " - " + other.type);
  }

  // multiplication
  public Value_old multiply(Value_old other) {

    // for integer types
    if (this.type.equals("integer") && other.getType().equals("integer")) {
      return new Value_old("integer", (Integer) this.value * (Integer) other.getValue());
    }

    // for real types
    if (this.type.equals("real") && other.getType().equals("real")) {
      return new Value_old("real", ((Number) this.value).doubleValue() * ((Number) other.getValue()).doubleValue());
    }

    // any other data type (program and text) - error
    throw new RuntimeException("Unsupported types for multiplication: " + this.type + " * " + other.type);
  }

  // division
  public Value_old divide(Value_old other) {
    double divisor = ((Number) other.getValue()).doubleValue();

    // check if we're dividing by 0
    if (divisor == 0.0) {
      throw new ArithmeticException("Division by zero!");
    }

    // for integer types
    if (this.type.equals("integer") && other.getType().equals("integer")) {
      return new Value_old("integer", (Integer) this.value / (Integer) other.getValue());
    }

    // for real types
    if (this.type.equals("real") && other.getType().equals("real")) {
      return new Value_old("real", ((Number) this.value).doubleValue() / ((Number) other.getValue()).doubleValue());
    }

    // any other data type (program and text) - error
    throw new RuntimeException("Unsupported types for division: " + this.type + " / " + other.type);
  }

  // unary
  public Value_old unary(String sign) {

    if (type.equals("integer")) {
      int val = (Integer) this.value;
      return new Value_old("integer", sign.equals("-") ? -val : val);
    }

    if (type.equals("real")) {
      double val = ((Number) this.value).doubleValue();
      return new Value_old("real", sign.equals("-") ? -val : val);
    }

    throw new RuntimeException("Unary operator " + sign + " not supported for type " + type);
  }

}
