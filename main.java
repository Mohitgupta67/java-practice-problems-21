public class Recursion2 {

    public static int first = -1;
    public static int last = -1;

    public static void getIndices(String str, char el, int idx) {

        // Base case
        if (idx == str.length()) {
            return;
        }

        // Check if current character matches
        if (str.charAt(idx) == el) {

            if (first == -1) {
                first = idx;
            } else {
                last = idx;
            }
        }

        // Recursive call
        getIndices(str, el, idx + 1);
    }

    public static void main(String args[]) {

        String str = "tabaacfgjhjakk";
        char el = 'a';

        getIndices(str, el, 0);

        System.out.println("First occurrence = " + first);
        System.out.println("Last occurrence = " + last);
    }
}