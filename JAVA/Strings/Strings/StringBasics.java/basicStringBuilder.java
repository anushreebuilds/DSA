public class basicStringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("nice");
        //append()
        sb.append(" nicey").append(" picky");//valid
        sb.append("\n");//goes to next line
        sb.append(-866.0000);
         //System.out.println(sb);
        //insert()
        StringBuilder s = new StringBuilder("gd class");
        s.insert(1,"OO");
        s.insert(3," ");
        // System.out.println(s);
        //delect character of a particular range
        StringBuilder s1 = new StringBuilder("highschool");
        s1.delete(0,4);
        // System.out.println(s1);
        //deleteCharAt specific index
        StringBuilder s3 = new StringBuilder("loveclass");
        s3.deleteCharAt(5);
        // System.out.println(s3);
        //replace characters in a specific range wuth another string
        StringBuilder s4 = new StringBuilder("loveclass");
        s4.replace(0,4,"anu");
        // System.out.println(s4);
        // charAt() accessing a char at particular index
        StringBuilder s5 = new StringBuilder("loveclass");
        // System.out.println(s5.charAt(3));
        //change char at specific index
         StringBuilder s6 = new StringBuilder("leclass");
        s6.setCharAt(3,'-');
        // System.out.println(s6);
        //reverse whole string
         StringBuilder s7 = new StringBuilder("loveclass");
        //  System.out.println(s7.reverse());
        //length of string-------
        // System.out.println(s7.length());
        //capacity of a sb--------
        //System.out.println( s7.capacity());//returns 16(default)+9
        //ensurecapacity()
        s7.ensureCapacity(50);
        // System.out.println(s7.capacity());
        //substring()
         StringBuilder s8 = new StringBuilder("loveclass");
        //  System.out.println(s8.substring(3,6));
        //  System.out.println(s8.substring(3));
        //index of a string start or char------
        // System.out.println(s8.indexOf("l"));
        // System.out.println(s8.indexOf("o",4));//starts checking from 4th index
        //lastindex accessing of a string or a character
        StringBuilder s9 = new StringBuilder("loveclass loveclass");
        // System.out.println(s9.lastIndexOf("class"));
        //convert sb to string---------
        // System.out.println(s9.toString());
        //change the length of a sb--------------
        s9.setLength(4);
        // System.out.println(s9);
        s8.setLength(20);
        // System.out.println(s8);//null characters are added at the end
        //reduce the capacity of string to its length
         StringBuilder u = new StringBuilder(40);
         u.append("wertyh");
         //System.out.println(u.capacity());//before trimming
         u.trimToSize();
         //System.out.println(u.capacity());//after trimming


         //multiple methods
         StringBuilder e = new StringBuilder("rtc,skjskwe");
         e.append("083").reverse().setLength(7);
         System.out.println(e);


    }
}
