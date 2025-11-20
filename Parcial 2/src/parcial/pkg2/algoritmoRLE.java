package parcial.pkg2;

public class algoritmoRLE {

    public static String comprimir(String input) {
        if (input == null || input.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        int cnt = 1;
        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) cnt++;
            else { sb.append(cnt).append(input.charAt(i - 1)); cnt = 1; }
        }
        sb.append(cnt).append(input.charAt(input.length() - 1));
        return sb.toString();
    }

    public static String descomprimir(String input) {
        if (input == null || input.isEmpty()) return "";
        StringBuilder out = new StringBuilder();
        StringBuilder num = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c)) num.append(c);
            else {
                int n = Integer.parseInt(num.toString());
                out.append(String.valueOf(c).repeat(n));
                num.setLength(0);
            }
        }
        return out.toString();
    }
}
