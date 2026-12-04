package stacks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class StackXChar {
    private final char[] storage;
    private int topIndex;

    public StackXChar(int max) {
        storage = new char[max];
        topIndex = -1;
    }

    public void push(char j) {
        storage[++topIndex] = j;
    }

    public char pop() {
        return storage[topIndex--];
    }

    public char peek() {
        return storage[topIndex];
    }

    public boolean isEmpty() {
        return topIndex == -1;
    }
}

class Reverser {
    private final String input;

    public Reverser(String in) {
        input = in;
    }

    public String doRev() {
        int stackSize = input.length();
        StackXChar characters = new StackXChar(stackSize);

        for (int j = 0; j < input.length(); j++) {
            char ch = input.charAt(j);
            characters.push(ch);
        }

        StringBuilder reversed = new StringBuilder();
        while (!characters.isEmpty()) {
            reversed.append(characters.pop());
        }
        return reversed.toString();
    }
}

public class StringReversalDemo {
    public static void main(String[] args) throws IOException {
        String input, output;
        while (true) {
            System.out.print("Enter a string: ");
            System.out.flush();
            input = getString();
            if (input.equals(""))
                break;

            Reverser theReverser = new Reverser(input);
            output = theReverser.doRev();
            System.out.println("Reversed: " + output);
        }
    }

    public static String getString() throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        String s = br.readLine();
        return s;
    }
}