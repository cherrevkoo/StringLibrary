package ru.vsu.cs.oop.cherrevko_d_e.task1.stringlib;

import java.util.ArrayList;
import java.util.List;

public final class StringUtils {
    private StringUtils() {}

    public static String[] split(String s, char delimiter) {
        requireNonNull(s, "s");
        List<String> parts = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == delimiter) {
                parts.add(s.substring(start, i));
                start = i + 1;
            }
        }
        parts.add(s.substring(start));
        return parts.toArray(new String[0]);
    }

    public static String join(String[] elements, String delimiter) {
        requireNonNull(elements, "elements");
        requireNonNull(delimiter, "delimiter");
        if (elements.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.length; i++) {
            if (i > 0) sb.append(delimiter);
            sb.append(elements[i] == null ? "" : elements[i]);
        }
        return sb.toString();
    }

    public static String replace(String s, String target, String replacement) {
        requireNonNull(s, "s");
        requireNonNull(target, "target");
        requireNonNull(replacement, "replacement");
        if (target.isEmpty()) {
            throw new IllegalArgumentException("target must not be empty");
        }
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (startsWithAt(s, target, i)) {
                out.append(replacement);
                i += target.length();
            } else {
                out.append(s.charAt(i));
                i++;
            }
        }
        return out.toString();
    }

    public static boolean equalsIgnoreCase(String a, String b) {
        if (a == b) return true;
        if (a == null || b == null) return false;
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) {
            if (toLowerAscii(a.charAt(i)) != toLowerAscii(b.charAt(i))) return false;
        }
        return true;
    }

    public static int indexOf(String haystack, String needle) {
        requireNonNull(haystack, "haystack");
        requireNonNull(needle, "needle");
        if (needle.isEmpty()) return 0;
        if (needle.length() > haystack.length()) return -1;
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (startsWithAt(haystack, needle, i)) return i;
        }
        return -1;
    }

    public static int lastIndexOf(String haystack, String needle) {
        requireNonNull(haystack, "haystack");
        requireNonNull(needle, "needle");
        if (needle.isEmpty()) return haystack.length();
        if (needle.length() > haystack.length()) return -1;
        for (int i = haystack.length() - needle.length(); i >= 0; i--) {
            if (startsWithAt(haystack, needle, i)) return i;
        }
        return -1;
    }

    public static String format(String template, Object... args) {
        requireNonNull(template, "template");
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < template.length()) {
            char c = template.charAt(i);
            if (c == '{') {
                int close = template.indexOf('}', i + 1);
                if (close == -1) {
                    throw new IllegalArgumentException("Unclosed '{' at pos " + i);
                }
                String idxStr = template.substring(i + 1, close).trim();
                if (idxStr.isEmpty() || !allDigits(idxStr)) {
                    throw new IllegalArgumentException("Invalid placeholder {" + idxStr + "}");
                }
                int idx = parsePositiveInt(idxStr);
                if (idx < 0 || idx >= args.length) {
                    throw new IllegalArgumentException("Argument index out of range: " + idx);
                }
                out.append(String.valueOf(args[idx]));
                i = close + 1;
            } else if (c == '\\') {
                if (i + 1 < template.length()) {
                    char next = template.charAt(i + 1);
                    if (next == '{' || next == '}' || next == '\\') {
                        out.append(next);
                        i += 2;
                        continue;
                    }
                }
                out.append('\\');
                i++;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }

    public static String toLowerCase(String s) {
        requireNonNull(s, "s");
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                out.append((char) (c + ('a' - 'A')));
            } else {
                char lowerC = toLowerCyrillic(c);
                out.append(lowerC != 0 ? lowerC : c);
            }
        }
        return out.toString();
    }

    public static String toUpperCase(String s) {
        requireNonNull(s, "s");
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                out.append((char) (c - ('a' - 'A')));
            } else {
                char upperC = toUpperCyrillic(c);
                out.append(upperC != 0 ? upperC : c);
            }
        }
        return out.toString();
    }

    public static boolean startsWith(String s, String prefix) {
        requireNonNull(s, "s");
        requireNonNull(prefix, "prefix");
        if (prefix.length() > s.length()) return false;
        for (int i = 0; i < prefix.length(); i++) {
            if (s.charAt(i) != prefix.charAt(i)) return false;
        }
        return true;
    }

    public static boolean endsWith(String s, String suffix) {
        requireNonNull(s, "s");
        requireNonNull(suffix, "suffix");
        if (suffix.length() > s.length()) return false;
        int offset = s.length() - suffix.length();
        for (int i = 0; i < suffix.length(); i++) {
            if (s.charAt(offset + i) != suffix.charAt(i)) return false;
        }
        return true;
    }

    public static String trim(String s) {
        requireNonNull(s, "s");
        int start = 0;
        int end = s.length();
        while (start < end && isWhitespace(s.charAt(start))) {
            start++;
        }
        while (end > start && isWhitespace(s.charAt(end - 1))) {
            end--;
        }
        return s.substring(start, end);
    }
    public static boolean contains(String s, String substring) {
        requireNonNull(s, "s");
        requireNonNull(substring, "substring");
        return indexOf(s, substring) != -1;
    }

    public static boolean isEmpty(String s) {
        requireNonNull(s, "s");
        return s.length() == 0;
    }

    private static void requireNonNull(Object o, String name) {
        if (o == null) throw new IllegalArgumentException(name + " must not be null");
    }

    private static boolean startsWithAt(String s, String target, int pos) {
        if (pos < 0 || pos + target.length() > s.length()) return false;
        for (int j = 0; j < target.length(); j++) {
            if (s.charAt(pos + j) != target.charAt(j)) return false;
        }
        return true;
    }

    private static char toLowerAscii(char c) {
        return (c >= 'A' && c <= 'Z') ? (char) (c + ('a' - 'A')) : c;
    }

    private static boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') return false;
        }
        return true;
    }

    private static int parsePositiveInt(String s) {
        int res = 0;
        for (int i = 0; i < s.length(); i++) {
            res = res * 10 + (s.charAt(i) - '0');
        }
        return res;
    }

    private static char toLowerCyrillic(char c) {
        if (c >= 0x0410 && c <= 0x042F) {
            return (char) (c + 0x0020);
        } else if (c == 0x0401) {
            return (char) 0x0451;
        }
        return 0;
    }

    private static char toUpperCyrillic(char c) {
        if (c >= 0x0430 && c <= 0x044F) {
            return (char) (c - 0x0020);
        } else if (c == 0x0451) {
            return (char) 0x0401;
        }
        return 0;
    }

    private static boolean isWhitespace(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r';
    }
}