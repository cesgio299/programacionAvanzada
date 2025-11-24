public class Fondo {

    int saldoPrincipal;

    Fondo(int saldo){
        this.saldoPrincipal = saldo;
    }

    public void cuenta(){
        System.out.println("tiene cuenta y ahorra  ");
    }
    
    public void ahorro() {
        System.out.println("tiene un saldo total de: " +saldoPrincipal+ "  pesos");
    }
}
