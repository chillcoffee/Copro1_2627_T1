
package finals;

public class StringMethodsDemo {
    public static void main(String[] args) {
        String input = "     Rhea Merano               ";
        System.out.println(input.charAt(2));
        int etoYungHanapKoNaIndex = input.indexOf('e');
        System.out.println(etoYungHanapKoNaIndex);
        int size = input.length();
        System.out.println("There are "+size+" letters in your word.");
        System.out.println(input.toUpperCase());
        System.out.println(input.trim());
    }
    
}
