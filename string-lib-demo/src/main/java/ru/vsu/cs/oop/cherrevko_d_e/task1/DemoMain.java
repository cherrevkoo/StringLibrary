package ru.vsu.cs.oop.cherrevko_d_e.task1;

import ru.vsu.cs.oop.cherrevko_d_e.task1.stringlib.StringUtils;
import java.util.Arrays;

public class DemoMain {
    public static void main(String[] args) {
        System.out.println("Методы StringLibrary\n");

        String csv = "alpha,beta,gamma";
        String[] parts = StringUtils.split(csv, ',');
        System.out.println("split(\"" + csv + "\", ',') -> " + Arrays.toString(parts));

        String joined = StringUtils.join(parts, "|");
        System.out.println("join(parts, \"|\") -> " + joined);

        String replaced = StringUtils.replace("hello world, world", "world", "earth");
        System.out.println("replace('hello world, world', 'world', 'earth') -> " + replaced);

        System.out.println("equalsIgnoreCase('HeLLo', 'hello') -> "
                + StringUtils.equalsIgnoreCase("HeLLo", "hello"));
        System.out.println("equalsIgnoreCase('абв', 'АБВ') -> "
                + StringUtils.equalsIgnoreCase("абв", "АБВ")
                + " (реализация ASCII-only)");

        System.out.println("indexOf('abracadabra', 'cad') -> "
                + StringUtils.indexOf("abracadabra", "cad"));

        String formatted = StringUtils.format("Пользователь {0} имеет {1} уведомлений", "guest", 7);
        System.out.println("format(...) -> " + formatted);

        System.out.println("format('скобки: \\{\\}') -> "
                + StringUtils.format("скобки: \\{\\}"));

        System.out.println("format('слэш: \\\\') -> "
                + StringUtils.format("слэш: \\\\"));

        try {
            System.out.println("\nПопытка вызвать replace(\"abc\", \"\", \"x\")...");
            System.out.println(StringUtils.replace("abc", "", "x"));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }

        System.out.println("\ntoLowerCase('HeLLo ПРИВЕТ ЁЖИК') -> "
                + StringUtils.toLowerCase("HeLLo ПРИВЕТ ЁЖИК"));

        System.out.println("toUpperCase('HeLLo привет ёжик') -> "
                + StringUtils.toUpperCase("HeLLo привет ёжик"));

        System.out.println("startsWith('hello world', 'hello') -> "
                + StringUtils.startsWith("hello world", "hello"));

        System.out.println("endsWith('hello world', 'world') -> "
                + StringUtils.endsWith("hello world", "world"));

        System.out.println("trim('  hello  \\t\\n') -> "
                + StringUtils.trim("  hello  \t\n"));

        System.out.println("contains('hello world', 'world') -> "
                + StringUtils.contains("hello world", "world"));

        System.out.println("isEmpty('') -> "
                + StringUtils.isEmpty(""));

        System.out.println("lastIndexOf('foobarbazbar', 'bar') -> "
                + StringUtils.lastIndexOf("foobarbazbar", "bar"));

    }
}