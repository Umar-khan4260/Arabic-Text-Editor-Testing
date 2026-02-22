package business;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import bll.SearchWord;
import dto.Documents;
import dto.Pages;

public class SearchWordTest {

    // Create document with one page using REAL constructors
    private Documents createDocument(String name, String content) {

        List<Pages> pages = new ArrayList<>();

        // pageId=1, fileId=1, pageNumber=1
        Pages page = new Pages(1, 1, 1, content);
        pages.add(page);

        // id=1, hash="h1", lastModified="now", dateCreated="now"
        return new Documents(1, name, "h1", "now", "now", pages);
    }

    // Positive Test
    @Test
    void searchKeyword_shouldReturnMatches_whenKeywordExists() {
        Documents doc = createDocument("File1", "hello world keyword test");
        List<Documents> docs = new ArrayList<>();
        docs.add(doc);

        List<String> result = SearchWord.searchKeyword("keyword", docs);

        assertFalse(result.isEmpty());
        assertTrue(result.get(0).contains("File1"));
    }

    // Negative: keyword length < 3
    @Test
    void searchKeyword_shouldThrowException_whenKeywordTooShort() {
        List<Documents> docs = new ArrayList<>();

        assertThrows(IllegalArgumentException.class, () -> {
            SearchWord.searchKeyword("ab", docs);
        });
    }

    // Negative: keyword not found
    @Test
    void searchKeyword_shouldReturnEmptyList_whenKeywordNotPresent() {
        Documents doc = createDocument("File1", "hello world");
        List<Documents> docs = new ArrayList<>();
        docs.add(doc);

        List<String> result = SearchWord.searchKeyword("keyword", docs);

        assertTrue(result.isEmpty());
    }
}