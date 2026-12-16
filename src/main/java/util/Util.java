package util;

public class Util {
    /**
     * Capitalizes each word and removes extra spaces.
     * Making sure it will be respecting the ToTitleCase condition
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String result = "";
        for (String word : str.split(" ")) {
            if (!word.isEmpty()) {
                if (!result.isEmpty()) {
                    result += " ";
                }
                result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            }
        }
       return result;
    }
}
