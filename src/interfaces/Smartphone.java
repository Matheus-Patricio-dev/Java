package interfaces;

public class Smartphone implements Gps, Wifi{

    @Override
    public void obterCoordernadas() {
        System.out.print("Calibrando Gps e obtendo coordenadas...");
    }

    @Override
    public void getWifi() {
        System.out.print("Conectando ao Wifi...");
    }

    public String ligar() {
        String msg = String.format("Ligando o celular!");
        return msg;
    }

    public String Desligar() {
        String msg = String.format("Desligando o celular");
        return msg;
    }

}
