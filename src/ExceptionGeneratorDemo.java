public class ExceptionGeneratorDemo {
    public static void main(String[] args) {
        ExceptionGenerator generator = new ExceptionGenerator();

        try {
            generator.generateNullPointerException();
        } catch (NullPointerException e) {
            System.out.println("An error occurred. Null pointer exception caught");
            System.out.println("\nException details");
            System.out.println(e.toString());
            System.out.println("\nFull stack trace:");
            e.printStackTrace();
        }
    }
}
