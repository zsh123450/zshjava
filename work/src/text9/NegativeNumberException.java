package text9;

// text9.NegativeNumberException.java
public class NegativeNumberException extends Exception {
    public NegativeNumberException() {
        super("输入了负数，不符合要求！");
    }
    public NegativeNumberException(String message) {
        super(message);
    }
}