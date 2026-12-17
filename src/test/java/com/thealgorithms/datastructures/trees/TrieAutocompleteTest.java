package com.thealgorithms.datastructures.trees;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TrieAutocompleteTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testSearchExistingAndMissingWords() {
        TrieAutocomplete trie = new TrieAutocomplete();
        TrieAutocomplete.TrieNode root = TrieAutocomplete.getNode();
        TrieAutocomplete.insert(root, "hello");
        TrieAutocomplete.insert(root, "help");
        TrieAutocomplete.insert(root, "cat");

        assertTrue(trie.search(root, "hello"));
        assertTrue(trie.search(root, "help"));
        assertTrue(trie.search(root, "cat"));
        assertFalse(trie.search(root, "hel"));
        assertFalse(trie.search(root, "helps"));
        assertFalse(trie.search(root, "dog"));
        assertFalse(trie.search(null, "cat"));
        assertFalse(trie.search(root, null));
    }

    @Test
    void testIsLastNode() {
        TrieAutocomplete.TrieNode root = TrieAutocomplete.getNode();
        assertTrue(TrieAutocomplete.isLastNode(root));

        TrieAutocomplete.insert(root, "a");
        assertFalse(TrieAutocomplete.isLastNode(root));
        assertTrue(TrieAutocomplete.isLastNode(root.children[0]));
    }

    @Test
    void testPrintAutoSuggestionsMultipleMatches() {
        TrieAutocomplete.TrieNode root = TrieAutocomplete.getNode();
        String[] words = {"hello", "dog", "hell", "cat", "a", "hel", "help", "helps", "helping"};
        for (String word : words) {
            TrieAutocomplete.insert(root, word);
        }

        int result = TrieAutocomplete.printAutoSuggestions(root, "hel");
        assertEquals(1, result);

        List<String> lines = Arrays.asList(outContent.toString(StandardCharsets.UTF_8).trim().split("\\R"));
        assertEquals(List.of("hel", "hell", "hello", "help", "helping", "helps"), lines);
    }

    @Test
    void testPrintAutoSuggestionsExactLeafWord() {
        TrieAutocomplete.TrieNode root = TrieAutocomplete.getNode();
        TrieAutocomplete.insert(root, "cat");

        int result = TrieAutocomplete.printAutoSuggestions(root, "cat");
        assertEquals(-1, result);
        assertEquals("cat", outContent.toString(StandardCharsets.UTF_8).trim());
    }

    @Test
    void testPrintAutoSuggestionsNoMatch() {
        TrieAutocomplete.TrieNode root = TrieAutocomplete.getNode();
        TrieAutocomplete.insert(root, "hello");

        int result = TrieAutocomplete.printAutoSuggestions(root, "xyz");
        assertEquals(0, result);
        assertTrue(outContent.toString(StandardCharsets.UTF_8).isEmpty());
    }
}
