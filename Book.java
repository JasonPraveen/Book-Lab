import java.io.IOException;
import java.util.Scanner;
import java.net.URL;

public class Book
{
  private String book = "";

  public Book(String url)
  {
    load(url);
  }

  private void load(String link)
  {
    try {
      Scanner s = new Scanner(new URL(link).openStream());
      while (s.hasNextLine()) {
        book += s.nextLine() + "\n";
      }
      s.close();
    }
    catch(IOException e) {
      e.printStackTrace();
    }
  }

  private String pigLatinWord(String w)
  {
    if (w.isEmpty()) return w;

    String vowels = "aeiouy";
    String lower = w.toLowerCase();

    if (vowels.indexOf(lower.charAt(0)) >= 0)
      return lower + "yay";

    for (int i = 0; i < lower.length(); i++)
      if (vowels.indexOf(lower.charAt(i)) >= 0)
        return lower.substring(i) + lower.substring(0, i) + "ay";

    return lower + "ay";
  }

  private String translateWord(String w)
  {
    if (w.isEmpty()) return w;

    int cut = w.length();
    while (cut > 0 && !Character.isLetter(w.charAt(cut - 1)))
      cut--;

    String letters = w.substring(0, cut);
    String punct   = w.substring(cut);

    if (letters.isEmpty()) return punct;

    boolean cap = Character.isUpperCase(letters.charAt(0));
    String result = pigLatinWord(letters);

    if (cap)
      result = result.substring(0, 1).toUpperCase() + result.substring(1);

    return result + punct;
  }

  // NO SPLIT — manually builds words
  private String translateLine(String line)
  {
    StringBuilder out = new StringBuilder();
    StringBuilder word = new StringBuilder();

    for (int i = 0; i < line.length(); i++)
    {
      char c = line.charAt(i);

      if (Character.isWhitespace(c)) {
        // End of word → translate
        out.append(translateWord(word.toString()));
        word.setLength(0);            // clear word
        out.append(c);                // keep original space(s)
      }
      else {
        word.append(c);               // build word
      }
    }

    // Last word of line
    out.append(translateWord(word.toString()));

    return out.toString();
  }

  public String translateBook()
  {
    StringBuilder out = new StringBuilder();
    Scanner s = new Scanner(book);

    while (s.hasNextLine()) {
      out.append(translateLine(s.nextLine())).append("\n");
    }
    s.close();

    return out.toString();
  }
  public int translatedWordCount() {
    String t = translateBook();
    t = t.replaceAll("[^A-Za-z ]", ""); // remove punctuation
    t = t.trim();

    if (t.isEmpty()) return 0;

    return t.split("\\s+").length;
}

}
