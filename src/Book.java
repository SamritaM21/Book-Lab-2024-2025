//A few assumptions.......

//Words will be separated by spaces. 
//There can be punctuation in a word, we will only add/keep punctuation at the end of a string if it is at the end of a string.
//    for examples: Hello.==> Ellohay.    Good-bye! ==> Ood-byegay!    so... ==> osay...

import java.io.IOException;
import java.net.URL;
import java.util.Scanner;

public class Book
{
  String noPunc = "";
  String tail = "";
  int firstPunc = -1;
  private String book;
  int count = 0;

  public String translateWord(String word)    //to share with class
  {
    noPunc = endPunctuation(word);
    String caps = "QWERTYUIOPASDFGHJKLZXCVBNM";
    String vowels = "aeiouAEIOU";
    String digits = "0123456789";
    boolean isCap = false;

    if (noPunc.length() == 0)
    {
      return noPunc + tail;
    }
    count++;
     if (digits.indexOf(noPunc.substring(0,1))>=0)
    {
      return noPunc + tail;
    }
    else if (vowels.indexOf(noPunc.substring(0,1))>=0)
    {
      return noPunc + "yay" + tail;
    }
    else if (noPunc.length() == 1)
    {
      return  noPunc + "ay" + tail;
  
    }
    // check if noPunc starts with uppercase, then replace with lowercase temporarily
    if (caps.indexOf(noPunc.substring(0,1))>=0)
    {
      String firstLetter = noPunc.substring(0,1).toLowerCase();
      String restOfWord = noPunc.substring(1);
      noPunc = firstLetter + restOfWord;
      isCap = true;
    }
    for (int i = 0; i < noPunc.length(); i++)
    {
      if (vowels.indexOf(noPunc.substring(i,i+1))>=0)
      {

        String left = noPunc.substring(0,i);
        String right = noPunc.substring (i);
        if(isCap){
          String firstLetter = right.substring(0,1).toUpperCase();
          String restOfWord = right.substring(1);
          right = firstLetter + restOfWord;
        }
        return right + left + "ay" + tail;
      }
    }
    
    // no vowel found (all consonants)
    if (isCap == true){
      String firstLetter = noPunc.substring(0,1).toUpperCase();
      String restOfWord = noPunc.substring(1);
      noPunc = firstLetter + restOfWord;
    }
    return noPunc + "ay" + tail;
  }

  public String translateSentence(String sentence)
  {
    String retSentence = "";
    int space = sentence.indexOf(" ");
    while(space != -1){
      String word = sentence.substring(0, space);
      retSentence += translateWord(word) + " ";
      sentence = sentence.substring(space + 1);
      space = sentence.indexOf(" ");
    }
    retSentence += translateWord(sentence);
    return retSentence;
  }
    

  public String pigLatin(String word)
  {
    return translateWord(word);
  }  
  public String endPunctuation(String word)  //return the index of where the punctuation is at the end of a String. If it is all punctuation return 0, if there is no punctuation return -1
  {
    // no local firstPunc/tail here — update the instance fields
    this.firstPunc = word.length();
    String punc = ".,;!?:'";
    this.tail = "";
    for (int i = 0; i < word.length(); i++) {
      String currentChar = word.substring(i,i+1);
      if (punc.indexOf(currentChar) != -1) {
        this.firstPunc = word.indexOf(currentChar);
        break;
      }
    }
    this.tail = word.substring(this.firstPunc);
    return word.substring(0,this.firstPunc);
  }

  public Book(String url)
  {
    readBook(url);
  }

  private void readBook(String link)
  {
    try{
      URL url = new URL(link);
      Scanner s = new Scanner(url.openStream());

      while(s.hasNext()){
        String text = s.nextLine();
        System.out.println(translateSentence(text));
        book+=text;
    }
  }
    catch (IOException ex){
      ex.printStackTrace();
    }
  
}

}

