package codequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.text.DecimalFormat;

public class DidWeCalculateCorrectly {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) return;
        int testCase = Integer.parseInt(scan.nextLine());

        for (int i = 0; i < testCase; i++) {
            String eq = scan.nextLine();
            String[] parts = eq.split("=");
            String expr = parts[0].trim();
            String providedAnswer = parts[1].trim();

            List<String> tokens = tokenize(expr);

            // 1. Resolve Parentheses and SQRT first
            while (tokens.contains("(")) {
                int lastOpen = tokens.lastIndexOf("(");
                int firstClose = -1;
                for (int j = lastOpen; j < tokens.size(); j++) {
                    if (tokens.get(j).equals(")")) {
                        firstClose = j;
                        break;
                    }
                }

                List<String> subExpr = new ArrayList<>(tokens.subList(lastOpen + 1, firstClose));
                double subResult = evaluateRPN(subExpr);
                
                // Check if this parenthesis belongs to a SQRT
                if (lastOpen > 0 && tokens.get(lastOpen - 1).equals("SQRT")) {
                    subResult = Math.sqrt(subResult);
                    // Remove SQRT, (, [content], )
                    replaceRange(tokens, lastOpen - 1, firstClose, String.valueOf(subResult));
                } else {
                    // Remove (, [content], )
                    replaceRange(tokens, lastOpen, firstClose, String.valueOf(subResult));
                }
            }

            // 2. Evaluate remaining expression
            double finalVal = evaluateRPN(tokens);
            String formatted = formatResult(finalVal);

            // 3. Output based on comparison
            if (formatted.equals(providedAnswer)) {
                System.out.println("Correct");
            } else {
                System.out.println(formatted);
            }
        }
        scan.close();
    }

    private static List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        for (int j = 0; j < expr.length(); j++) {
            char c = expr.charAt(j);
            if (Character.isDigit(c) || (c == '-' && (j == 0 || expr.charAt(j-1) == '(' || "+-*/^".indexOf(expr.charAt(j-1)) != -1))) {
                StringBuilder number = new StringBuilder();
                number.append(c);
                j++;
                while (j < expr.length() && (Character.isDigit(expr.charAt(j)) || expr.charAt(j) == '.')) {
                    number.append(expr.charAt(j++));
                }
                tokens.add(number.toString());
                j--;
            } else if (c == 'S') {
                tokens.add("SQRT");
                j += 3;
            } else if (!Character.isWhitespace(c)) {
                tokens.add(String.valueOf(c));
            }
        }
        return tokens;
    }

    private static double evaluateRPN(List<String> tokens) {
        // Order: Exponents (^), then Multi/Div (*, /), then Add/Sub (+, -) 
        processOp(tokens, "^"); 
        processOp(tokens, "*/"); 
        processOp(tokens, "+-"); 
        return Double.parseDouble(tokens.get(0));
    }

    private static void processOp(List<String> tokens, String ops) {
        for (int i = 0; i < tokens.size(); i++) {
            String t = tokens.get(i);
            if (t.length() == 1 && ops.contains(t)) {
                double left = Double.parseDouble(tokens.get(i - 1));
                double right = Double.parseDouble(tokens.get(i + 1));
                double res = 0;
                if (t.equals("^")) res = Math.pow(left, right);
                else if (t.equals("*")) res = left * right;
                else if (t.equals("/")) res = left / right;
                else if (t.equals("+")) res = left + right;
                else if (t.equals("-")) res = left - right;

                tokens.set(i - 1, String.valueOf(res));
                tokens.remove(i); // remove op
                tokens.remove(i); // remove right
                i--;
            }
        }
    }

    private static void replaceRange(List<String> list, int start, int end, String val) {
        for (int i = end; i >= start; i--) list.remove(i);
        list.add(start, val);
    }

    private static String formatResult(double val) {
        // Round to 3 decimal places [cite: 38]
        double rounded = Math.round(val * 1000.0) / 1000.0;
        if (rounded == (long) rounded) {
            return String.valueOf((long) rounded); // No decimal point for integers [cite: 39]
        }
        DecimalFormat df = new DecimalFormat("0.###");
        return df.format(rounded); 
    }
}