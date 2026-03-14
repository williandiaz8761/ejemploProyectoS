import com.co.miempresa.modulo.EjemploLecturaTeclado;
import com.co.miempresa.modulo.EjemploOperaciones;
import ejemplosPOO.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    // TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.println("Hello and welcome!");

    for (int i = 1; i <= 5; i++) {
      // TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon
      // src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
      // for you, but you can always add more by pressing <shortcut
      // actionId="ToggleLineBreakpoint"/>.
      System.out.println("i = " + i);
    }

    int[] enteros = new int[10];
    enteros[7] = 5;
    System.out.println(" que tiene el arreglo ");
    for (int i : enteros) {
      System.out.println("i = " + i);
    }

    Integer[] objetosInt = new Integer[5];
    objetosInt[3] = 4;

    System.out.println(" que tiene el arreglo ");
    for (Integer i : objetosInt) {
      System.out.println("i = " + i);
    }

    EjemploLecturaTeclado prueba = new EjemploLecturaTeclado();
    //prueba.primeraLectura();
    //prueba.segundaLectura();

    EjemploOperaciones ops = new EjemploOperaciones();
    System.out.println("la suma de 2 + 2 es "+ ops.sumar(2,2));
    ops.probarTokenizer();

    Carro miCarro = new Carro("Toyota", "corolla", 2025, 4);
    System.out.println(miCarro.arracar());
    System.out.println(miCarro.detener());

    System.out.println("marca   "+miCarro.getMarca());

    Vehiculo [] vehiculos = new Vehiculo[2];
    vehiculos[0] = new Carro("Honda", "Todo terreno", 2026,4);
    vehiculos[1] = new Moto(2);
    for (Vehiculo v : vehiculos){
        v.conducir();
        System.out.println("numero de ruedas "+v.obtenerNumeroRuedas());
    }

    Animal[] animales = new Animal[4];
    animales[0] = new Gato("Mirringa");
    animales[1] = new Perro("Firulay");
    animales[2] = new Pony("ruperto");
    animales[3] = new PuraSangre("Matin");

    for(Animal a : animales){
        a.hacerSonido();
    }

    CalculadoraDeSumas calculadoraDeSumas = new CalculadoraDeSumas();

    System.out.println("suma dos enteros "+calculadoraDeSumas.sumar(2,4));
    System.out.println("suma tres enteros "+calculadoraDeSumas.sumar(2,4,89));
    System.out.println("suma dos floats "+calculadoraDeSumas.sumar(2.7f,4.8f));
    System.out.println("suma dos doubles "+calculadoraDeSumas.sumar(2.7334d,4.8555556d));

    Caballo[] caballos = new Caballo[2];
    caballos[0] = new Pony("albeiro");
    caballos[1] = new PuraSangre("hector");

    for (Caballo c : caballos){
        System.out.println("numero de patas "+c.getNumeroPatas());
        c.hacerSonido();
        System.out.println("Especialidad "+c.traerEspecialidad());
    }

  }
}
