package stack1;

import java.util.Stack;

public class infix_Evaluation {
    public static void main(String[] args){
        String s = "9-(3+4)/4*3"; // 6
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int ascii = (int)ch;
            if (ascii >= 48 && ascii <= 57){
                val.push(ascii - 48);
            }
            else if (op.size() == 0 || ch == '('){
                op.push(ch);
            }
            else if(ch == ')'){
                while (op.peek() != '('){
                    //work
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if (op.peek() == '+') val.push(v1 + v2);
                    if (op.peek() == '-') val.push(v1 - v2);
                    if (op.peek() == '*') val.push(v1 * v2);
                    if (op.peek() == '/') val.push(v1 / v2);
                   op.pop();
                }
                op.pop();
            }
            else {
                if (ch == '+' || ch == '-'){
                    if (op.peek() == '(') {
                        op.push(ch);
                    }
                    else {
                        // work
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (op.peek() == '+') val.push(v1 + v2);
                        if (op.peek() == '-') val.push(v1 - v2);
                        if (op.peek() == '*') val.push(v1 * v2);
                        if (op.peek() == '/') val.push(v1 / v2);
                        op.pop();
                        // push
                        op.push(ch);
                    }
                }
                if (ch == '*' || ch == '/'){
                    if (op.peek() == '*' || op.peek() == '/'){
                        // work
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (op.peek() == '*') val.push(v1 * v2);
                        if (op.peek() == '/') val.push(v1 / v2);
                        op.pop();
                        // push
                        op.push(ch);
                    }
                    else { // op.peek() == '+' || op.peek() == '-'
                        op.push(ch);
                    }
                }
            }
        }
        while (val.size() > 1){
            // work
            int v2 = val.pop();
            int v1 = val.pop();
            if (op.peek() == '+') val.push(v1 + v2);
            if (op.peek() == '-') val.push(v1 - v2);
            if (op.peek() == '*') val.push(v1 * v2);
            if (op.peek() == '/') val.push(v1 / v2);
            op.pop();
        }
        System.out.println(val);
    }
}
