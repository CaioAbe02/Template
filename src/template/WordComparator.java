package template;

import java.util.Comparator;

public abstract class WordComparator implements Comparator<String> {
  @Override
  public int compare(String word1, String word2) {
    String keyA = getSortKey(word1);
    String keyB = getSortKey(word2);
    return keyA.compareTo(keyB);
  }

  protected abstract String getSortKey(String word);
}