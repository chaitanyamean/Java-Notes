package Strings;

public class StringsExamples {
    public static void main(String[] args) {
        // Strings types and it's methods
        // Type 1
        char []newchar = {'k','r'};
        System.out.println(newchar);

        // Type 2
        String str = "geeks";
        String str22 = "geeksforgeeks";
        // Immuttable - content cannot be changed

        // StringBuilder - It is a non thread safe class
        StringBuilder str2 = new StringBuilder("GeeksBuilder");

        // StringBuffer - It is a thread safe class, we can use it in multithreaded env
        StringBuffer str1 = new StringBuffer("Geeks");



        // Types of string methods
        System.out.println(str.length()); // 5
        System.out.println(str.charAt(2)); //e
        System.out.println(str.substring(2)); // eks
        System.out.println(str.substring(2,4)); // ek
        System.out.println(str22.contains(str)); // true
        System.out.println(str22.equals(str)); // false
        System.out.println(str22.compareTo(str)); // 8
        System.out.println(str22.indexOf(str)); // 0
        // concat examples




//        StringBuilder and StringBuffer examples
    }
}
