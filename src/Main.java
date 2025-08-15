import classe.Person;
import interfaces.Smartphone;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        var Julia = new Person("Julia");
        Julia.setAge(24);

        Julia.sayHi();

        Smartphone samsung = new Smartphone();

        samsung.obterCoordernadas();
        System.out.println(); // só para pular linha
        samsung.getWifi();
        System.out.println();
        System.out.println(samsung.ligar());
        System.out.println(samsung.Desligar());

        /// Lidando com collections
        int[] codes = new int[2];

    }
}