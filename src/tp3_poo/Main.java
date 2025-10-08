package tp3_poo;

public class Main {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        // ====== EJERCICIO 1: Estudiante ======
        Estudiante e1 = new Estudiante();
        e1.nombre = "Valentin";
        e1.apellido = "Rodriguez";
        e1.curso = "Programación II";
        e1.calificacion = 7.5;

        e1.mostrarInfo();
        e1.subirCalificacion(1.0);
        e1.bajarCalificacion(0.5);
        e1.mostrarInfo();

        // ====== EJERCICIO 2: Mascota ======
        System.out.println("\n===== REGISTRO DE MASCOTAS =====");
        Mascota m1 = new Mascota();
        m1.nombre = "Toby";
        m1.especie = "Perro";
        m1.edad = 3;
        m1.mostrarInfo();
        m1.cumplirAnios();
        m1.mostrarInfo();

        // ====== EJERCICIO 3: LIBRO ======
        System.out.println("\n===== REGISTRO DE LIBRO =====");
        Libro l1 = new Libro();
        l1.setTitulo("El Principito");
        l1.setAutor("Antoine de Saint-Exupéry");
        l1.setAñoPublicacion(1300); // inválido
        l1.setAñoPublicacion(1943); // válido
        l1.mostrarInfo();

        // ====== EJERCICIO 4: GALLINAS ======
        System.out.println("\n===== GESTIÓN DE GALLINAS EN GRANJA DIGITAL =====");
        Gallina g1 = new Gallina(); g1.idGallina = 1; g1.edad = 2; g1.huevosPuestos = 10;
        Gallina g2 = new Gallina(); g2.idGallina = 2; g2.edad = 1; g2.huevosPuestos = 5;

        g1.ponerHuevo(); g1.envejecer();
        g2.ponerHuevo(); g2.ponerHuevo(); g2.envejecer();

        System.out.println("\n📋 Estado final de las gallinas:");
        g1.mostrarEstado();
        g2.mostrarEstado();

        // ====== EJERCICIO 5: NAVE ESPACIAL ======
        System.out.println("\n===== SIMULACIÓN DE NAVE ESPACIAL =====");
        NaveEspacial nave1 = new NaveEspacial();
        nave1.nombre = "Explorer I";
        nave1.combustible = 50;

        nave1.mostrarEstado();   // estado inicial
        nave1.despegar();
        nave1.avanzar(100);      // debe avisar que no alcanza
        nave1.recargarCombustible(40);
        nave1.avanzar(50);       // ahora sí

        System.out.println("\n📊 Estado final de la nave:");
        nave1.mostrarEstado();
    }
}

