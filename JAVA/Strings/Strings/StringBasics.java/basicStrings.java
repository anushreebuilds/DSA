import java.util.*;
public class basicStrings{
    public static void main(String[] args) {
        //declaration
        String name ="xyz";
        String fullname="xyz pqr";
        //print name
        System.out.println(name);
        System.out.println(fullname);
        //get input and print full name
        // System.out.println("enter name");
        // Scanner sc= new Scanner(System.in);
        // String name1 =sc.nextLine();
        // System.out.println(name1);
        //concatenation 
            //using +
        String a ="anu";
        String b ="raanju";
        String res =  a+" "+b;
        System.out.println(res);
            //using concat()
        System.out.println(a.concat(b));
        //length of particular string
        System.out.println(a.length()); 
        //character at particular index
        System.out.println(a.charAt(2));   
        //for loop using length() and charAt()
        System.out.println();
        for(int i=0;i<b.length();i++){
            System.out.println(b.charAt(i));
        }
        //compareTo()
        String s1 = "apple";
        String s2 = "apply";
        System.out.println(s1.compareTo(s2));
        //if all characters are same ,java compares their lengths
        s1="app";
        s2="apple";
        System.out.println(s1.compareTo(s2));
        //case insensitive comparision
        System.out.println(a.compareToIgnoreCase(b));
        //equals()
        if(s1.equals(s2))
        System.out.println("s1==s2");
        else
            System.out.println("s1 !=s2");
        //substring()
        System.out.println(b.substring(1));
        System.out.println(b.substring(1,4));
        //indexOf()
        System.out.println(b.indexOf('a'));
        //toLowerCase()
        System.out.println(a.toUpperCase());
        //contains
        System.out.println(b.contains(" "));
        //startsWith()
        System.out.println(b.startsWith("raan"));
        //startsWith()----at particular index
        System.out.println(b.startsWith("an",2));
        //endsWith()
        System.out.println(a.endsWith("nu"));
        //replace
        System.out.println(a.replace("an","ran"));
        //trim
        String q="  gghhhghhh   ";
        System.out.println(q);
        System.out.println(q.trim());
        //split()
        String ans="my name is xyz";
        String arr[]=ans.split("");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        //toCharArray
        String nam="local";
        char arr1[]=nam.toCharArray();
        System.out.println(arr1[0]);
        System.out.println(arr1); 
        arr1[0]=' ';
        System.out.println(arr1);
       //String creation using string literals point to same object
       String n="hhjj";
       String k="hhjj";
       System.out.println(n==k);//true cuz both points to same object in contant heap pool
        //Strng creattion using 'new' point to differnt objects even though same object already exists in pool
        String s4=new String("hhgg");
        String s5=new String("hhgg");
        System.out.println(s4==s5);//false cuz both points to new "hhgg" object created explicitly
    }
}