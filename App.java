class App {
  public static void main(String[] args) {

    Book aBook = new Book("https://www.gutenberg.org/cache/epub/6130/pg6130.txt");

    String translated = aBook.translateBook();

    System.out.println(translated);

    System.out.println("Word count: " + aBook.translatedWordCount());
  }
}
