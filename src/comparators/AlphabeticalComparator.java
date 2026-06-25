package comparators;

import template.WordComparator;

public class AlphabeticalComparator extends WordComparator {
  @Override
  protected String getSortKey(String word) {
    return word;
  }
}