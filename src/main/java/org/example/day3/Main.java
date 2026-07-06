package org.example.day3;

public class Main {

    public static void main(String[] args) {

        String str = "Won has india";

        StringBuilder ans =new StringBuilder();
        //ans = "";
        StringBuilder temp = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {

            if (str.charAt(i) == ' ') {
                ans.append(' ');
                temp.reverse();
                ans.append(temp);
                temp = new StringBuilder();
                continue;
            }
            char t = Character.toLowerCase(str.charAt(i));
            temp.append(t);
        }
        ans.append(' ');
        temp.reverse();
        ans.append(temp);
        ans.deleteCharAt(0);
        ans.setCharAt(0, Character.toUpperCase(ans.charAt(0)));

        //System.out.println(ans.charAt(1));
        for (int i = 0; i < ans.length(); i++) {
            System.out.print(ans.charAt(i));
        }

    }
}
