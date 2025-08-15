package listasArrays.app;

import listasArrays.model.Batata;
import listasArrays.model.FormaDePagamento;
import listasArrays.model.Hamburguer;
import listasArrays.model.Pagamento;
import listasArrays.model.Pedido;
import listasArrays.model.Refri;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PedidosRestaurante {

    public static void print(String msg, int msTime) {
        try { Thread.sleep(msTime); } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(msg);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Pedido> pedidos = new ArrayList<>();


       while (true) {
           System.out.println("Seja bem vindo ao JavaRestaurante!");
           System.out.println("=== MENU ===");
           System.out.println("1 - Adicionar pedido!  ");
           System.out.println("2 - Listar pedidos!  ");
           System.out.println("3 - Somar valor total de pedidos!  ");
           System.out.println("4 - Pagar pedidos!  ");
           System.out.println("0 - Sair do sistema!  ");
           System.out.print("Escolha uma opção: ");

           String res = sc.nextLine();

           try {
               // tenta converter para integer, caso nao seja numero entra no catch
               int finalRes = Integer.parseInt(res);

               if(finalRes == 0) {
                   System.out.println("Saindo do sistema...");
                   break;
               }
               else if (finalRes >= 1 && finalRes <= 4) {
                   if (finalRes == 1) {

                   // mostra os hamburguer disponiveis
                   for (Hamburguer h : Hamburguer.values()) {
                       System.out.println(h.ordinal() + 1 + " - " + h);
                   }
                   int escolhaH = Integer.parseInt(sc.nextLine()) -1;

                   // mostra as batatas disponiveis
                   System.out.println("Escolha um tamanho de batata:");
                   for (Batata b : Batata.values()) {
                       System.out.println(b.ordinal() + 1 + " - " + b);
                   }
                   int escolhaB = Integer.parseInt(sc.nextLine()) - 1;

                   // mostra os refri disponiveis
                   System.out.println("Escolha um refrigerante:");
                   for (Refri r : Refri.values()) {
                       System.out.println(r.ordinal() + 1 + " - " + r);
                   }
                   int escolhaR = Integer.parseInt(sc.nextLine()) - 1;

                   // instancia a classe pedido
                   Pedido pedido = new Pedido(
                           Hamburguer.values()[escolhaH],
                           Batata.values()[escolhaB],
                           Refri.values()[escolhaR]
                   );

                   pedidos.add(pedido);
                   System.out.println("Pedido adicionado: " + pedido);
                   }
                   if (finalRes == 2 ) {
                       if (pedidos.isEmpty()) {
                           System.out.println("Nenhum pedido registrado ainda!");
                       } else {
                           for (int i = 0; i < pedidos.size(); i++) {
                               System.out.println((i + 1) + " - " + pedidos.get(i));
                           }
                       }
                   }
                   if (finalRes == 3) {
                       BigDecimal total = BigDecimal.ZERO;
                       for (Pedido p : pedidos) {
                           total = total.add(p.calcularTotal());
                       }
                       System.out.println("Valor total dos pedidos: R$ " + total);
                   }
                   if (finalRes == 4) {
                       if (pedidos.isEmpty()) {
                           System.out.println("Nenhum pedido para pagar!");
                       } else {
                           BigDecimal total = BigDecimal.ZERO;
                           for (Pedido p : pedidos) {
                               total = total.add(p.calcularTotal());
                           }
                           System.out.println("Total a pagar: R$ " + total);

                           //Escolher a forma de pagamento
                           System.out.println("Escolha a forma de pagamento:");
                           FormaDePagamento[] formas = FormaDePagamento.values();
                           for (int i = 0; i < formas.length; i++) {
                               System.out.println((i + 1) + " - " + formas[i]);
                           }
                           int escolhaForma = Integer.parseInt(sc.nextLine()) - 1;
                           FormaDePagamento formaEscolhida = formas[escolhaForma];

                           System.out.println("Forma de pagamento escolhida: " + formaEscolhida);


                           // Criar objeto Pagamento
                           Pagamento pagamento = new Pagamento(formaEscolhida, total);


                           // Verifica se a forma de pagamento é em dinheiro, pois não envolve servidor
                           if (formaEscolhida == FormaDePagamento.DINHEIRO ) {
                               print("Pagamento realizado com sucesso! Obrigado, volte sempre!", 0);
                               pedidos.clear();
                           } else {

                               print("Conectando com o servidor...", 2000);
                               print("Servidor conectado!", 2000);
                               print("Efetuando pagamento...", 2000);
                               print("Pagamento realizado com sucesso! Obrigado, volte sempre!", 0);

                           }

                           // Limpar pedidos após pagamento
                           pedidos.clear();
                       }
                   }
               }
               else {
                   System.out.println("Digito inválido!");
               }
           } catch (NumberFormatException e) {
               System.out.println("Dígito inválido! Digite apenas números.");
           }
       }
       sc.close();
    }
}
