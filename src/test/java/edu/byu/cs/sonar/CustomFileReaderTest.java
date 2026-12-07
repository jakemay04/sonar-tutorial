package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

    // ---- New tests for coverage ----

    @Test
    void testHowManyWordsInFileTwiceDoesNotAccumulate() throws FileNotFoundException {
        sut.howManyWordsInFile();
        assertEquals(4, sut.howManyWordsInFile(), "Counting twice should still give 4");
    }

    @Test
    void testMissingFileThrows() {
        final CustomFileReader missing = new CustomFileReader("doesNotExist.txt");
        assertThrows(FileNotFoundException.class, missing::howManyWordsInFile);
        assertThrows(FileNotFoundException.class, () -> missing.returnThatWord(1));
        assertThrows(FileNotFoundException.class, () -> missing.findNewWord("C"));
    }

    @Test
    void testToString() throws FileNotFoundException {
        assertEquals(" 0", sut.toString());
        sut.howManyWordsInFile();
        sut.setNewSentence("Hi");
        assertEquals("Hi 4", sut.toString());
    }

    @Test
    void testEqualsSameState() {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");
        assertEquals(other, sut);
    }

    @Test
    void testNotEqualsNull() {
        assertNotEquals(null, sut);
    }

    @Test
    void testNotEqualsDifferentClass() {
        final Object other = "readMe1.txt";
        assertNotEquals(other, sut);
    }

    @Test
    void testNotEqualsDifferentSentence() {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Different");
        assertNotEquals(other, sut);
    }

    @Test
    void testNotEqualsDifferentCount() throws FileNotFoundException {
        final CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.howManyWordsInFile();
        assertNotEquals(other, sut);
    }

    @Test
    void testNotEqualsDifferentPath() {
        final CustomFileReader other = new CustomFileReader("readMe2.txt");
        assertNotEquals(other, sut);
    }
}