class DivisionByZeroException extends Exception {
    DivisionByZeroException(String msg) {
        super(msg);
    }
}

class CustomExceptionDemo {

    public static void main(String[] args) {

        int a = 10, b = 0;

        try {
            if (b == 0)
                throw new DivisionByZeroException("Cannot divide by zero!");

            System.out.println(a / b);
        }
        catch (DivisionByZeroException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
}
