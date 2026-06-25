package comparators;

import template.WordComparator;

public class LastLetterComparator extends WordComparator {
  @Override
  protected String getSortKey(String word) {
    return String.valueOf(word.charAt(word.length() - 1));
  }
}