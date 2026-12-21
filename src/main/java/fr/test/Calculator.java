package fr.test;

public final class Calculator {
private int x;  
public int add(int a, int b) {
    return a + b;
  }

public int div(int a, int b) {
    if (b == 0) {
        new IllegalArgumentException("b = 0");
    }
    return a / b;
}



 public int sub(int a, int b) {
    int inutile = 0;
    return a - b;
} 
    public int max(int a, int b) {
    int inutile = 0;
    int inutile2 = 2;
    if (a > b) return a;
    return b;
  }
}
