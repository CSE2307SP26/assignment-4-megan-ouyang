package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void test() {
		//create object to be tested
		SpellChecker checker = new SpellChecker();

		//call method being tested
		int words = checker.getNumberOfWords();

		//use assertions to validate
		assertEquals(0, words);
	}

	@Test
	void testAddWord() {
		SpellChecker checker = new SpellChecker();
		int originalWords = checker.getNumberOfWords();
		checker.addWord("world");
		int updatedWords = checker.getNumberOfWords();
		assertEquals(updatedWords, (originalWords + 1));
	}

	@Test
	void testDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		int words = checker.getNumberOfWords();
		checker.addWord("hello");
		int duplicateWords = checker.getNumberofWords();
		assertEquals(words, duplicateWords);
	}

	@Test
	void testProperSpelling() {
		SpellChecker checker = new SpellChecker();
		String properWord = "cat";
		checker.addWord(properWord);
		assertTrue(checker.properSpelling(properWord));
	}

	@Test
	void testImproperSpelling() {
		SpellChecker checker = new SpellChecker();
		String improperWord = "bcasue";
		checker.addWord(improperWord);
		assertFalse(checker.properSpelling(improperWord));
	}

	@Test
	void testIgnoreCase() {
		SpellChecker checker = new SpellChecker();
		String upperWord = "DoG";
		String lowerWord = "dog";
		checker.addWord(upperWord);
		int words = checker.getNumberOfWords();
		checker.addWord(lowerWord);
		int ignoreCaseWords = checker.getNumberOfWords();
		assertEquals(words, ignoreCaseWords);
	}

	@Test
	void testRecommendWord() {
		SpellChecker checker = new SpellChecker();
		String testWord = "bamk";
		assertTrue(checker.properSuggestionMade(testWord));
	}

	@Test
	void testAlreadyProperlySpelled() {
		SpellChecker checker = new SpellChecker();
		String testWord = "food";
		checker.addWord(testWord);
		assertEquals(testWord, checker.recommend(testWord));
	}

	@Test
	void testLanguageMode() {
		// makes sure the checker is in the right language as the new word that is added.
		SpellChecker checker = new SpellChecker();
		String testWord = "hola";
		Language languageOfWord = testWord.getLanguage();
		assertEquals(languageOfWord, checker.languageMode());
	}

	@Test
	void testRemoveWord() {
		// makes sure that number of words a spellchecker knows about decreases by 1 whenever a word is removed
		SpellChecker checker = new SpellChecker();
		String testWord = "world";
		checker.addWord(testWord);
		int originalWords = checker.getNumberOfWords();
		checker.removeWord(testWord);
		int updatedWords = checker.getNumberOfWords();
		assertEquals(updatedWords, (originalWords - 1));
	}
}
