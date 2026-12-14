package markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MarkdownTest {

    @Test
    void simpleText() {
        assertEquals("hello", new Text("hello").toMarkdown());
    }

    @Test
    void boldText() {
        assertEquals("**hello**", new Text.Bold("hello").toMarkdown());
    }

    @Test
    void italicText() {
        assertEquals("*hello*", new Text.Italic("hello").toMarkdown());
    }

    @Test
    void strikethroughText() {
        assertEquals("~~hello~~", new Text.Strikethrough("hello").toMarkdown());
    }

    @Test
    void inlineCode() {
        assertEquals("`code`", new Text.Code("code").toMarkdown());
    }

    @Test
    void heading() {
        assertEquals("# Title", new Heading(1, "Title").toMarkdown());
        assertEquals("### Sub", new Heading(3, "Sub").toMarkdown());
    }

    @Test
    void headingInvalidLevelThrows() {
        try {
            new Heading(7, "x");
            throw new AssertionError("Ожидалось исключение");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("1–6"));
        }
    }

    @Test
    void quote() {
        assertEquals("> citation", new Quote("citation").toMarkdown());
    }

    @Test
    void link() {
        assertEquals("[text](http://example.com)",
                new Link("text", "http://example.com").toMarkdown());
    }

    @Test
    void image() {
        assertEquals("![alt](http://example.com/pic.png)",
                new Image("alt", "http://example.com/pic.png").toMarkdown());
    }

    @Test
    void codeBlock() {
        String expected = "```java\nint x = 1;\n```";
        assertEquals(expected, new CodeBlock("java", "int x = 1;").toMarkdown());
    }

    @Test
    void bulletList() {
        BulletList list = new BulletList().addItem("a").addItem("b");
        assertEquals("- a\n- b", list.toMarkdown());
    }

    @Test
    void numberedList() {
        NumberedList list = new NumberedList().addItem("a").addItem("b");
        assertEquals("1. a\n2. b", list.toMarkdown());
    }

    @Test
    void taskList() {
        TaskList list = new TaskList()
                .addTask("done", true)
                .addTask("todo", false);
        assertEquals("- [x] done\n- [ ] todo", list.toMarkdown());
    }

    @Test
    void tableBasic() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .addRow("Index", "Random")
                .addRow(1, "a")
                .addRow(2, "b")
                .build();
        String md = t.toMarkdown();
        assertTrue(md.contains("| Index | Random |"));
        assertTrue(md.contains("| -----:| ------ |"));
        assertTrue(md.contains("| 1 | a |"));
    }

    @Test
    void tableRowLimit() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(3)
                .addRow("A")
                .addRow("1")
                .addRow("2")
                .addRow("3")
                .addRow("4")
                .build();
        String md = t.toMarkdown();
        assertTrue(md.contains("1"));
        assertTrue(md.contains("2"));
        assertTrue(md.contains("3"));
        assertTrue(!md.contains("4"));
    }

    @Test
    void tableWithBoldCell() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("H")
                .addRow(new Text.Bold("bold"))
                .build();
        assertTrue(t.toMarkdown().contains("| **bold** |"));
    }

    @Test
    void equalsSameMarkdown() {
        assertEquals(new Text("a"), new Text("a"));
        assertEquals(new Text.Bold("a"), new Text.Bold("a"));
        assertNotEquals(new Text("a"), new Text("b"));
        assertNotEquals(new Text("a"), new Text.Bold("a"));
    }
}