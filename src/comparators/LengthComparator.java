package comparators;

import template.WordComparator;

public class LengthComparator extends WordComparator {
  @Override
  protected String getSortKey(String word) {
    return String.format("%010d", word.length());
  }
}