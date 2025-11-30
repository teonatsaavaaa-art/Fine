package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String text = "ტესტირების ავტომატიზაცია";
        String vowels = "აეიოუ";
        int i = 0, count = 0;

        while (i < text.length()) {
            char c = text.charAt(i);
            if (vowels.indexOf(c) == -1 && Character.isLetter(c)) {
                count++;
            }
            i++;
        }

        System.out.println(count);
    }
}
