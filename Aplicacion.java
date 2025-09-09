import clases.Empleado;
import clases.Gerente;
import clases.Director;

public class Aplicacion {
    public static void main(String[] args) {
        Empleado emp1 = new Empleado("Emily", "1", 18000);
        Gerente ger1 = new Gerente("Carlos", "2", 20000, 12000);
        Director dir1 = new Director("Jessica", "3", 22000, 14000, 3000);

        System.out.println(emp1.toString() + ", Salario Total: " + emp1.calcularSalarioTotal());
        System.out.println(ger1.toString() + ", Salario Total: " + ger1.calcularSalarioTotal());
        System.out.println(dir1.toString() + ", Salario Total: " + dir1.calcularSalarioTotal());
    }
}
