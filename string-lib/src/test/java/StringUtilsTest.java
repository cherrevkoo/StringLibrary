import org.junit.jupiter.api.Test;
import ru.vsu.cs.oop.cherrevko_d_e.task1.stringlib.StringUtils;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    void split_handlesEmptyAndConsecutiveDelimiters() {
        assertArrayEquals(new String[]{"alpha","beta","","gamma"}, StringUtils.split("alpha,beta,,gamma", ','));
        assertArrayEquals(new String[]{""}, StringUtils.split("", ','));
        assertArrayEquals(new String[]{"omega"}, StringUtils.split("omega", ';'));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.split(null, ','));
    }

    @Test
    void join_basicAndNulls() {
        assertEquals("x|y|z", StringUtils.join(new String[]{"x","y","z"}, "|"));
        assertEquals("uno||tre", StringUtils.join(new String[]{"uno", null, "tre"}, "|"));
        assertEquals("", StringUtils.join(new String[]{}, ","));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.join(null, ","));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.join(new String[]{"a"}, null));
    }

    @Test
    void replace_replacesAllOccurrences() {
        assertEquals("xxCxx", StringUtils.replace("abCab", "ab", "xx"));
        assertEquals("hello", StringUtils.replace("hello", "q", "w"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.replace(null, "a", "b"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.replace("abc", null, "b"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.replace("abc", "a", null));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.replace("abc", "", "b"));
    }

    @Test
    void equalsIgnoreCase_asciiOnly() {
        assertTrue(StringUtils.equalsIgnoreCase(null, null));
        assertFalse(StringUtils.equalsIgnoreCase(null, "x"));
        assertTrue(StringUtils.equalsIgnoreCase("MiXeD", "mixed"));
        assertFalse(StringUtils.equalsIgnoreCase("delta", "DELTA!"));
    }

    @Test
    void indexOf_naiveSearch() {
        assertEquals(3, StringUtils.indexOf("foobarbaz", "bar"));
        assertEquals(0, StringUtils.indexOf("xyz", ""));
        assertEquals(-1, StringUtils.indexOf("k", "kangaroo"));
        assertEquals(-1, StringUtils.indexOf("abc", "Q"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.indexOf(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.indexOf("abc", null));
    }

    @Test
    void format_placeholdersAndEscapes() {
        assertEquals("Hello, Orion! Count=7",
                StringUtils.format("Hello, {0}! Count={1}", "Orion", 7));
        assertEquals("{raw}", StringUtils.format("\\{raw\\}"));
        assertEquals("braces: {}", StringUtils.format("braces: \\{\\}"));
        assertEquals("slash: \\", StringUtils.format("slash: \\\\"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.format("bad {x}", 1));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.format("miss {1}", "only0"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.format(null));
    }

    @Test
    void startsWith_basic() {
        assertTrue(StringUtils.startsWith("hello world", "hello"));
        assertFalse(StringUtils.startsWith("hello world", "world"));
        assertTrue(StringUtils.startsWith("abc", ""));
        assertFalse(StringUtils.startsWith("", "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.startsWith(null, "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.startsWith("abc", null));
    }

    @Test
    void endsWith_basic() {
        assertTrue(StringUtils.endsWith("hello world", "world"));
        assertFalse(StringUtils.endsWith("hello world", "hello"));
        assertTrue(StringUtils.endsWith("abc", ""));
        assertFalse(StringUtils.endsWith("", "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.endsWith(null, "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.endsWith("abc", null));
    }

    @Test
    void trim_basic() {
        assertEquals("hello", StringUtils.trim("  hello  "));
        assertEquals("world", StringUtils.trim("\t\nworld\r\n"));
        assertEquals("", StringUtils.trim(""));
        assertEquals("", StringUtils.trim("   "));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.trim(null));
    }
    @Test
    void toLowerCase_asciiAndCyrillic() {
        assertEquals("hello", StringUtils.toLowerCase("HeLLo"));
        assertEquals("привет, мир!", StringUtils.toLowerCase("ПРИВЕТ, МИР!"));
        assertEquals("ёжик", StringUtils.toLowerCase("ЁЖИК"));
        assertEquals("abc123", StringUtils.toLowerCase("ABC123"));
        assertEquals("абвгд", StringUtils.toLowerCase("АБВГД"));
        assertEquals("", StringUtils.toLowerCase(""));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.toLowerCase(null));
    }

    @Test
    void toUpperCase_asciiAndCyrillic() {
        assertEquals("HELLO", StringUtils.toUpperCase("HeLLo"));
        assertEquals("ПРИВЕТ, МИР!", StringUtils.toUpperCase("привет, мир!"));
        assertEquals("ЁЖИК", StringUtils.toUpperCase("ёжик"));
        assertEquals("ABC123", StringUtils.toUpperCase("abc123"));
        assertEquals("АБВГД", StringUtils.toUpperCase("абвгд"));
        assertEquals("", StringUtils.toUpperCase(""));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.toUpperCase(null));
    }

    @Test
    void contains_basic() {
        assertTrue(StringUtils.contains("hello world", "world"));
        assertFalse(StringUtils.contains("hello world", "planet"));
        assertTrue(StringUtils.contains("abc", ""));
        assertFalse(StringUtils.contains("", "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.contains(null, "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.contains("abc", null));
    }

    @Test
    void isEmpty_basic() {
        assertTrue(StringUtils.isEmpty(""));
        assertFalse(StringUtils.isEmpty("abc"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.isEmpty(null));
    }

    @Test
    void lastIndexOf_naiveSearch() {
        assertEquals(9, StringUtils.lastIndexOf("foobarbazbar", "bar"));
        assertEquals(3, StringUtils.lastIndexOf("xyz", ""));
        assertEquals(-1, StringUtils.lastIndexOf("k", "kangaroo"));
        assertEquals(-1, StringUtils.lastIndexOf("abc", "Q"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.lastIndexOf(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> StringUtils.lastIndexOf("abc", null));
    }

}