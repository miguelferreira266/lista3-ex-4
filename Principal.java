package view;

import java.util.Scanner;
import controller.NPRController;
import pilha.PilhaInt;

public class Principal {
    public static void main(String[] args) {
        NPRController c = new NPRController();
        PilhaInt p = new PilhaInt();
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite tokens (número ou + - * /). 'sair' para encerrar.");
        while (true) {
            System.out.print("> ");
            if (!sc.hasNext()) break;
            if (sc.hasNextInt()) {
                int v = sc.nextInt();
                c.insereValor(p, v);
                System.out.println("push(" + v + ") -> pilha: " + p);
            } else {
                String tok = sc.next();
                if (tok.equalsIgnoreCase("sair")) break;
                try {
                    int r = c.npr(p, tok);
                    System.out.println("op '" + tok + "' -> resultado=" + r + ", pilha: " + p);
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        }
        sc.close();
    }
}