public class Main {
    public static void main(String[] args) {

        long startTime;
        long endTime;

        // String
        startTime = System.currentTimeMillis();

        String str = "Hello";
        for (int i = 0; i < 1_000_000; i++) {
            str += " World";
        }

        endTime = System.currentTimeMillis();
        System.out.println("String: " + (endTime - startTime) + " ms");

        // StringBuilder
        startTime = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < 1_000_000; i++) {
            sb.append(" World");
        }

        endTime = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (endTime - startTime) + " ms");

        // StringBuffer
        startTime = System.currentTimeMillis();

        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 0; i < 1_000_000; i++) {
            sbf.append(" World");
        }

        endTime = System.currentTimeMillis();
        System.out.println("StringBuffer: " + (endTime - startTime) + " ms");
    }
}