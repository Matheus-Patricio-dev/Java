package classe;

import java.util.Scanner;

public class Person {
    Scanner sc = new Scanner(System.in);

    public String name;
    public String lastname;
    public int age;
    public String hobbie;
    public Double height;
    public Double weight;

    //Construtor com parametros, faz com que seja necessario enviar o nome ao instanciar uma pessoa
   public Person(String name) {
       this.name = name; // recebe o nome na instanciação
       this.age = 1;     // recebe 1 como padrão ao criar, deṕois deve ser modificado
      // Construtor não pode retornar nada!
   }

   public String sayHi() {
       System.out.print("Sobre nome da pessoa: ");
       this.lastname = sc.nextLine();

       // montando mensagem
       String msg = String.format("Olá %s %s! Posso te chamar de %s? \n", name, lastname, name);

       System.out.print(msg);
       System.out.print("Claro!");
       return msg;
   }


   public int setAge(int age) {
       return this.age = age; // Manipulando idade
   }

   public String Comer(String name) {
        String msg = String.format("%s está comendo!", name);
       System.out.println(msg);
       return msg;
   }

    public String Beber(String name) {
        String msg = String.format("%s está bebendo!", name);
        System.out.println(msg);
        return msg;
    }


}
