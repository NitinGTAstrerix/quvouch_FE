public class Practics {
    public String method(String str, int num) {
        str = Integer.toString(num);
        return str;
    }
    void main() {

        int num = 21231;
        int rev = 0;
        String str;
        int digit;
        method(str="new string", digit=2);
        while (num != 0) {
            digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        System.out.println("Reversed Number: " + rev);

    }
}
