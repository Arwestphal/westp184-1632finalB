import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class Main{

    public static ArrayList<ArrayList<String>> solvedEquations = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reader reader = new Reader();
        System.out.print("Enter file: ");
        ArrayList<String> lines = reader.readFile(scanner.nextLine());
        int counter = 1;
        for (String line : lines){
            if (!line.equals("=")) {
                line = line.replace("=", "");
                ArrayList<String> equation = new ArrayList<>();
                equation.add(line);
                splitEquation(equation);
                System.out.println("Problem " + counter);
                if (solvedEquations.isEmpty()) {
                    System.out.println("  IMPOSSIBLE");
                } else {
                    for (ArrayList<String> a : solvedEquations) {
                        System.out.print("  ");
                        for (String s : a) {
                            System.out.print(s);
                        }
                        System.out.println("=");
                    }
                    solvedEquations.clear();
                }
            }
            counter++;
        }
    }

    public static void splitEquation(ArrayList<String> equation){
        validateEquation(equation);
        String targetEquation = equation.getLast();
        equation.removeLast();
        for (int i = 1; i < targetEquation.length(); i++){
            equation.add(targetEquation.substring(0,i));
            equation.add(targetEquation.substring(i));
            splitEquation(equation);
            if (!equation.isEmpty()) {
                equation.removeLast();
            }
        }
    }

    public static void validateEquation(ArrayList<String> equation){
        boolean valid = true;
        for (String i : equation){
            if (i.length()>1 && i.charAt(0)=='0'){
                valid = false;
            }
        }
        if (valid){
            createEquation(equation);
        }
    }

    public static void createEquation(ArrayList<String> equation){

        HashMap<Integer,String> numberToOperator = new HashMap<>();
        numberToOperator.put(1,"+");
        numberToOperator.put(2,"-");
        numberToOperator.put(3,"*");
        ArrayList<Integer> operatorCombos = new ArrayList<>();
        for (int i = 0; i < equation.size() - 1; i++) {
            operatorCombos.add(1);
        }
        if (equation.size()>1) {
            while (!operatorCombos.getLast().equals(4)) {
                ArrayList<String> operatorEquation = new ArrayList<>();
                operatorEquation.add(equation.getFirst());
                for (int i = 0; i < operatorCombos.size(); i++){
                    operatorEquation.add(numberToOperator.get(operatorCombos.get(i)));
                    operatorEquation.add(equation.get(i+1));
                }
                solveEquation(operatorEquation);
                incrementCombos(operatorCombos);
            }
        }
    }

    public static ArrayList<Integer> incrementCombos(ArrayList<Integer> combo){
        combo.set(0,combo.getFirst()+1);
        for (int i = 1; i < combo.size(); i++){
            if (combo.get(i-1).equals(4)){
                combo.set(i, combo.get(i)+1);
                combo.set(i-1,1);
            }
        }
        return combo;
    }

    public static void solveEquation(ArrayList<String> equation){
        ArrayList<String> original = new ArrayList<>(equation);
        equation = multiply(equation);
        int solution = addAndSub(equation);
        if (solution == 2000) {
            solvedEquations.add(original);
        }
    }

    public static ArrayList<String> multiply(ArrayList<String> equation){
        for (int i = 0; i < equation.size(); i++){
            if (equation.get(i).equals("*")){
                String product = Integer.toString(Integer.parseInt(equation.get(i-1)) * Integer.parseInt(equation.get(i+1)));
                equation.set(i,product);
                equation.remove(i+1);
                equation.remove(i-1);
                i = 0;
            }
        }
        return equation;
    }

    public static int addAndSub(ArrayList<String> equation){
        for (int i = 0; i < equation.size(); i++){
            if (equation.get(i).equals("+")){
                String product = Integer.toString(Integer.parseInt(equation.get(i-1)) + Integer.parseInt(equation.get(i+1)));
                equation.set(i,product);
                equation.remove(i+1);
                equation.remove(i-1);
                i = 0;
            } else if (equation.get(i).equals("-")){
                String product = Integer.toString(Integer.parseInt(equation.get(i-1)) - Integer.parseInt(equation.get(i+1)));
                equation.set(i,product);
                equation.remove(i+1);
                equation.remove(i-1);
                i = 0;
            }
        }
        return Integer.parseInt(equation.getFirst());
    }
}