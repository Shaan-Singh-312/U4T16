public class RecursiveCounter {
    public static void main(String [] args) {
        recursiveCounter(10);
    }

    public static void recursiveCounter(int number) {
        System.out.println(number);
        if (number > 0) {
            recursiveCounter(number -1);
        }
    }
}
