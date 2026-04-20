import java.util.*;
public class QuestionOnString {
    public static void main(String[] args) {

        // 1->Reverse a string-
        // String str="hello";
        //a->   1st method using string-
        // char[]arr=str.toCharArray();
        // int i=0; int j=arr.length-1;
        // while(i<j){
        //     char temp=arr[i];
        //     arr[i]=arr[j];
        //     arr[j]=temp;
        //     i++;
        //     j--;
        // }
        // System.out.println(new String(arr));

        // b->   second method using stringbuilder-

        // StringBuilder sb=new StringBuilder(str);
        // sb.reverse();
        // str=sb+"";
        // System.out.println(str);

        // 2-> palindrome or not->

            // a) using sb->
        // String str="abccba";
        // StringBuilder sb=new StringBuilder(str);
        // sb.reverse();
        // String s=sb+"";
        // if(str.equals(s)){
        //     System.out.println("palindrome");
        // }else{
        //     System.out.println("not palindrome");
        // }

        // b)using string->

        // String str="abccba";
        // char[]arr=str.toCharArray();
        // int i=0; int j=str.length()-1;
        // while(i<j){
        //     char temp=arr[i];
        //     arr[i]=arr[j];
        //     arr[j]=temp;
        //     i++;
        //     j--;
        // }
        // String s=new String(arr);
        // if(str.equals(s)){
        //     System.out.println("palindrome");
        // }else{
        //     System.out.println("not palindrome");
        // }

        // 3-> count total number of character in string->

        // String str="kunal";
        // int count=0;
        // for(int i=0;i<str.length();i++){
        //     // char ch=str.charAt(i);
        //     count++;
        // }
        // System.out.println(count);

        // 4-> count total number of vowel in a string-

        // String s="kunal"; int count=0;
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(ch=='a' || ch=='e'|| ch=='i'||ch=='o'||ch=='u'||ch=='A' ||ch=='E' ||ch=='I'||ch=='O'||ch=='U' ){
        //         count++;
        //     }
        // }
        // System.out.println(count);

        // 5->count total number of consonant in a string->
        // String s="kunal sharma";int count=0;
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(ch!='a' && ch!='e'&& ch!='i'&&ch!='o'&&ch!='u'&&ch!='A' &&ch!='E' &&ch!='I'&&ch!='O'&&ch!='U' && ch!=' ' ){
        //         count++;
        //     }
        // }
        // System.out.println(count);

        // 6->count total  number of space in a string-

        // String s="i am a online educator from aligarh";int count=0;
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(ch==' '){
        //         count++;
        //     }
        // }
        // System.out.println(count);

        // 7->convert string into uppercase with out function-

        // String s="kunal sharma";
        // StringBuilder sb=new StringBuilder(s);
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     int asci=(int)ch;
        //     if(asci>=97)
        //     {
        //         asci-=32;
        //         char dh=(char)asci;
        //         sb.setCharAt(i,dh);
        //     }
        // }
        // System.out.println(sb);

        // 8-> convert string into lowercase without function-

        // String s="KUNAL SHARMA";
        // StringBuilder sb=new StringBuilder(s);
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     int asci=(int)ch;
        //     if(asci>=65)
        //     {
        //         asci+=32;
        //         char dh=(char)asci;
        //         sb.setCharAt(i,dh);
        //     }
        // }
        // System.out.println(sb);

        // 9-> count total number of digits in a string-

        // String s="k1u2n3a4l5"; int count=0;
        // StringBuilder sb=new StringBuilder(s);
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     int asci=(int)ch;
        //     if(asci>=48 && asci<=57){
        //         count++;
        //     }
        // }
        // System.out.println(count);

        // 10-> find largest character in a string-

        // String str="kunal";
        // char max=str.charAt(0);
        // for(int i=1;i<str.length();i++){
        //     char ch=str.charAt(i);
        //     if(ch>max){
        //         max=ch;
        //     }
        // }
        // System.out.println(max);

    //    11-> find smallest character in a string-
    
    // String s="kunalsharma";
    // char min=s.charAt(0);
    // for(int i=1;i<s.length();i++){
    //     char ch=s.charAt(i);
    //     if(ch!=' '&&ch<min){
    //         min=ch;
    //     }
    // }
    // System.out.println(min);

    // 12->find duplicate character in string-

    // a)
    // String s="kunalsharma";
    // char []arr=s.toCharArray();
    // char[] drr=new char[arr.length];
    // Arrays.sort(arr);
    // int j=0;int k=0;
    // int i=1;
    // while(i<arr.length && j<arr.length){
    //     if(arr[i]!=arr[j]){
    //         i++;
    //     }else{
    //         drr[k]=arr[j];
    //         i++;
    //         j++;
    //         k++;
    //         break;
    //     }
    // }
    // String sb=new String(drr);
    // System.out.println(sb);

    // b)
    // String s="aabbccddee";
    // for(int i=0;i<s.length();i++){
    //     for(int j=i+1;j<s.length();j++){
    //         if(s.charAt(i)==s.charAt(j)){
    //             System.out.print(s.charAt(i)+" ");
    //             break;
    //         }
    //     }
    // }

    // c)

        // String s="aabbccddeeff";
        // HashSet<Character>set=new HashSet<>();
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(set.contains(ch)){
        //         System.out.println(ch+" ");
                
        //     }else{
        //         set.add(ch);
        //     }
        // }

        // 13-> count special character in a string-
        // String s="k@u#n$a%l@"; int count=0;
        // StringBuilder sb=new StringBuilder(s);
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     int asci=(int)ch;
        //     if(asci>=32 && asci<=47 || asci>=58 && asci<=64){
        //         count++;
        //     }
        // }
        // System.out.println(count);

        // 14-> print all character of string 1 by 1-

        // String s="kunal";
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     System.out.println(ch);
        // }

        // 15-> count total number of letters in a string-

        // String s="kunal sharma"; int count=0;
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(ch==' ') continue;
        //     count++;
        // }
        // System.out.println(count);

        // 16->find sum of digits in a  string-

        // String s="k1u2n3a4l5"; int sum=0;
        // StringBuilder sb=new StringBuilder(s);
        // for(int i=0;i<sb.length();i++){
        //     char ch=sb.charAt(i);
        //     int asci=(int)ch;
        //     if(asci>=48 && asci<=57){
                
        //         int number=ch-'0';
        //         sum+=number;
        //     }
        // }
        // System.out.println(sum);

        // 17-> find the largest length word in a string-

        String s="Java is very easy";
        String ans="";
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!=' '){
                sb.append(ch);
            }
            else{
                ans+=ch;
                ans+=' ';
                sb=new StringBuilder("");
            }
        }

    }
}
