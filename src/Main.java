import java.util.Arrays;

import comparators.AlphabeticalComparator;
import comparators.LastLetterComparator;
import comparators.LengthComparator;

public class Main {
  public static void main(String[] args) {
    String[] words = {"banana", "apple", "car", "house", "computer", "dog", "zebra"};

    System.out.println("Original array: " + Arrays.toString(words));

    Arrays.sort(words, new AlphabeticalComparator());
    System.out.println("Sorted alphabetically: " + Arrays.toString(words));

    Arrays.sort(words, new LastLetterComparator());
    System.out.println("Sorted by last letter: " + Arrays.toString(words));

    Arrays.sort(words, new LengthComparator());
    System.out.println("Sorted by length: " + Arrays.toString(words));
  }
}