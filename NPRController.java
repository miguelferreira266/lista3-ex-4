package controller;

import pilha.PilhaInt;

public class NPRController {
    public void insereValor(PilhaInt p, int valor) { p.push(valor); }
    public int npr(PilhaInt p, String op) throws Exception {
        if (op == null || op.length() == 0) throw new IllegalArgumentException("Operação inválida");
        char c = op.charAt(0);
        if ("+-*/".indexOf(c) < 0) throw new IllegalArgumentException("Operação inválida: " + op);
        if (p.size() < 2) throw new Exception("Pilha com valores insuficientes");
        int b = p.pop();
        int a = p.pop();
        int r;
        switch (c) {
            case '+': r = a + b; break;
            case '-': r = a - b; break;
            case '*': r = a * b; break;
            case '/': r = a / b; break;
            default: throw new IllegalArgumentException("Operação inválida");
        }
        p.push(r);
        return r;
    }
}