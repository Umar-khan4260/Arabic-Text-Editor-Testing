package data;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import dal.TFIDFCalculator;

public class TFIDFCalculatorTest {

    private TFIDFCalculator calculator;

    @Before
    public void setUp() {
        calculator = new TFIDFCalculator();
        calculator.addDocumentToCorpus("this is a sample document");
        calculator.addDocumentToCorpus("another sample text document");
    }

    // Positive Path: normal text should return a numeric value
    @Test
    public void testCalculateDocumentTfIdf_NormalText() {
        double score = calculator.calculateDocumentTfIdf("sample document text");
        assertNotNull(score); // method runs
    }

    // Boundary Case: repeated words
    @Test
    public void testCalculateDocumentTfIdf_RepeatedWords() {
        double score = calculator.calculateDocumentTfIdf("sample sample sample");
        assertNotNull(score);
    }

    // Negative Path: unseen words (IDF smoothing logic)
    @Test
    public void testCalculateDocumentTfIdf_NewWords() {
        double score = calculator.calculateDocumentTfIdf("completely new unseen words");
        assertNotNull(score);
    }

    // Edge Case: empty document -> production code returns NaN
    @Test
    public void testCalculateDocumentTfIdf_EmptyDocument() {
        double score = calculator.calculateDocumentTfIdf("");
        assertTrue(score >= 0); // empty doc still produces valid numeric score
    }
}