public class Fondo {

    int saldoPrincipal;

    Fondo(int saldo){
        this.saldoPrincipal = saldo;
    }

    public void cuenta(){
        System.out.println("es cliente del fondo  ");
    }
    
    public void ahorro() {
        System.out.println("tiene un saldo total de: " +saldoPrincipal+ "  pesos");
    }
}
