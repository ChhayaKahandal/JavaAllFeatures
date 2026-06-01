package org.example.java11;

public class StringClassMethods {
    public static void main(String[] args) {
        //introduced strip(), isBlank(), lines(), repeat().

        //strip()->it removes starting and ending spaces of string including unicode spaces.
        //old trim() only removes basic ASCII whitespace," " (normal space),\t(tab),\n(new line) but not unicode spaces
        String str = "  Hello Java 11  ";
        System.out.println(str.strip());     // removes spaces
        String s1 = "\u2003Hello\u2003";
        System.out.println(str.trim());//spaceHellospace  (spaces still there)
        System.out.println(str.strip());//Hello

        //isBlank()->It check string is empty or having space.(empty space is considered as character)
        String str1=" ";
        System.out.println(str1.isBlank());    // true because don't contain any visible character.it ingore space
        //System.out.println(str.isEmpty()); // false because empty space consider as character.and legnth is counted as1

        String str2="";
        System.out.println(str2.isBlank());//true//no visible character.
        //System.out.println(str2.isEmpty()); // true/no any space also and character also

        //lines()->It splits the string into lines//return type is Stream
        String s = "Java is good\nSpring is powerful\nPractice daily";
        s.lines().forEach(line->System.out.println(line));//Java is good
                                                       //Spring is powerful
                                                       //Practice daily
        //String[] arr = text.split(" ");//It breaks into words, not lines
        /*
        Java
         is
          good
         Spring
          is
          powerful
           Practice
           daily

        WHen use split() and when use lines()?
        ->Use split()  when your string has a specific separator like space(" "),or comma(,) etc.
        ->use lines when we want to split data into lines.
           String data = "Amit,25,Mumbai";
           String[] arr = data.split(",");

       for (String s : arr) {
        System.out.println(s);
                  }

                  Amit
                  25
                    Mumbai
         */

        //repeat()->it repats given string multiple times depends upon count we mention.
        String st="Hi";
        System.out.println(st.repeat(3)); // Hi Hi Hi




        /*WHen use split() and when use lines()?
        ->Use split()  when your string has a specific separator like space(" "),or comma(,) etc.

         */
    }
}

