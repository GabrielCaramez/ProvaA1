package atividade3Prova;
// Exemplo: Calculator.java
class Calculator {
    // ...existing code...
    int sum(int a, int b) {
        return a + b;
    }

    double sum(double a, double b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }
    // ...existing code...
}

class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.sum(2, 3));        // chama sum(int,int) -> 5
        System.out.println(calc.sum(2.5, 3.5));    // chama sum(double,double) -> 6.0
        System.out.println(calc.sum(1, 2, 3));     // chama sum(int,int,int) -> 6
    }
}