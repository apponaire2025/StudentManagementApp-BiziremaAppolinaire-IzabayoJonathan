package util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final Pattern REGNO = Pattern.compile("^[A-Za-z0-9-]{3,20}$");
    private static final Pattern NAME = Pattern.compile("^[A-Za-z]{2,50}$");
    private static final Pattern EMAIL = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$");
    private static final Pattern PHONE = Pattern.compile("^\\+?[0-9]{8,15}$");

    public static boolean validRegno(String r) {
        return REGNO.matcher(r).matches();
    }

    public static boolean validName(String n) {
        return NAME.matcher(n).matches();
    }

    public static boolean validEmail(String e) {
        return EMAIL.matcher(e).matches();
    }

    public static boolean validPhone(String p) {
        return PHONE.matcher(p).matches();
    }
}
