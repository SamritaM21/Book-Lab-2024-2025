class App {
  public static void main(String[] args) {
    Book aBook = new Book("https://www.gutenberg.org/cache/epub/6130/pg6130.txt");
    Book aBook3 = new Book("https://www.gutenberg.org/cache/epub/12122/pg12122.txt");
    //System.out.println(aBook.pigLatin("hello!"));
    //System.out.println(aBook.pigLatin("can"));
    //System.out.println(aBook.pigLatin("What?!?"));
    //System.out.println(aBook.pigLatin("Allons-y"));
    
    System.out.println("Total words: " + (aBook.count + aBook3.count));       
  }
}
