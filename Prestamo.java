abstract class Prestamo {
    // PATRONES CREACIONALES Se enfocan en cómo crear objetos de manera flexible y controlada.
    abstract void tienePrestamo();
}

class vivienda extends Prestamo{
    void tienePrestamo() { System.out.println("tiene prestamos de vivienda"); }
}

class vehiculo extends Prestamo{
    void tienePrestamo() { System.out.println("tiene prestamos vehicular"); }
}

class libre extends Prestamo{
    void tienePrestamo() { System.out.println("tiene prestamos libre inversión"); }
}