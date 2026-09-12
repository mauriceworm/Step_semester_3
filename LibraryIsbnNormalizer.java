public class LibraryIsbnNormalizer {

    static String normalizeCode(String raw) {
        String trimmed = raw.trim();
        if (trimmed.length() < 3) return trimmed.toUpperCase();
        String first3 = trimmed.substring(0, 3).toUpperCase();
        String rest = trimmed.substring(3);
        return first3 + rest;
    }

    static String validateAndFormat(String code) {
        if (code.length() != 13) {
            return "Invalid: wrong length";
        }
        String pubCode = code.substring(0, 3);
        for (int i = 0; i < 3; i++) {
            if (!Character.isLetter(pubCode.charAt(i))) {
                return "Invalid: publisher code must be 3 letters";
            }
        }
        String body = code.substring(3);
        for (int i = 0; i < body.length(); i++) {
            if (!Character.isDigit(body.charAt(i))) {
                return "Invalid: code body must be digits";
            }
        }
        String year = code.substring(3, 7);
        String catalog = code.substring(7, 13);
        return "[" + pubCode + "] YEAR: " + year + " | CATALOG: " + catalog;
    }

    public static void main(String[] args) {
        String n1 = normalizeCode(" pen2026004251 ");
        System.out.println(validateAndFormat(n1));

        String n2 = normalizeCode("12N2026004251");
        System.out.println(validateAndFormat(n2));
    }
}
