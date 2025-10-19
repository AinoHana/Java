package desafiopoo;

public class CodeChadsAcademy {
    private Estudiante[] listaAlumnos;

    public static void main(String[] args){
        CodeChadsAcademy academia = new CodeChadsAcademy();
        academia.inicializarClase();

        Estudiante alumnoPrincipal = new Estudiante("Estudiante Principal", new int[]{85, 55, 90, 0, 0});

        System.out.println("=== CodeChads Academy: Evaluación De Estudiantes ===");
        System.out.println("Evaluando a: " + alumnoPrincipal.getNombre());

        System.out.print("\nNotas Finales: [");
        int j = 0;
        while (j < alumnoPrincipal.getNotas().length){
            System.out.print(alumnoPrincipal.getNotas()[j]);
            if (j < alumnoPrincipal.getNotas().length - 1){
                System.out.print(", ");
            }
            j++;
        }
        System.out.println("]");
        System.out.println("Puntaje total: " + alumnoPrincipal.getTotal());

        System.out.println("\n--- 1. Verificar si aprobó todas: ---");
        System.out.println("Resultado: " + alumnoPrincipal.evaluarAprobacion());

        System.out.println("\n--- 2. Prueba más inconsistente: ---");
        System.out.println("Mayor salto fue de " + alumnoPrincipal.evaluarInconsistencia() + " puntos.");

        if (alumnoPrincipal.esProgresivo()){
            System.out.println("\n--- 3. Bonus por progreso: ---");
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
        }

        int[] ordenadas = alumnoPrincipal.getNotasOrdenadas();
        System.out.println("\n--- 4. Mostrar notas ordenadas: ---");
        System.out.print("Ranking de notas: [");
        int l = 0;
        while (l < ordenadas.length){
            System.out.print(ordenadas[l]);
            if (l < ordenadas.length - 1){
                System.out.print(", ");
            }
            l++;
        }
        System.out.println("]");

        System.out.println("\n--- 5. Evaluación final por nivel: ---");
        System.out.println("Tu nivel es: " + alumnoPrincipal.getNivel());

        System.out.println("\n=========================================================");

        academia.generarRanking();
    }

    public void inicializarClase(){
        this.listaAlumnos = new Estudiante[]{
            new Estudiante("Pablo", new int[]{85, 55, 92, 0, 0}),
            new Estudiante("Franco", new int[]{90, 80, 70, 0, 0}),
            new Estudiante("Lara", new int[]{48, 95, 44, 0, 0}),
            new Estudiante("Kayla", new int[]{70, 79, 70, 0, 0})
        };
    }

    public void generarRanking(){
        double maxPromedio = -1;
        String mejorAlumno = "";

        int minRango = 200;
        String masRegular = "";

        int peorNotaTercera = 101;
        String peorTercera = "";

        System.out.println("\n--- 6. (Desafío final) Ranking entre varios alumnos: ---");

        for (int i = 0; i < this.listaAlumnos.length; i++){
            Estudiante alumno = this.listaAlumnos[i];

            double promedio = alumno.getPromedio();
            if (promedio > maxPromedio){
                maxPromedio = promedio;
                mejorAlumno = alumno.getNombre();
            }

            int rango = alumno.getRango();
            if (rango < minRango){
                minRango = rango;
                masRegular = alumno.getNombre();
            }

            if (alumno.getNotas()[2] < peorNotaTercera){
                peorNotaTercera = alumno.getNotas()[2];
                peorTercera = alumno.getNombre();
            }
        }

        System.out.println("Estudiante con el promedio más alto: ¡" + mejorAlumno + "! (" + (int)(maxPromedio * 100) / 100.0 + ")");
        System.out.println("Estudiante más regular (menor variación): ¡" + masRegular + "! (Rango de " + minRango + " puntos)");
        System.out.println("Estudiante con el peor rendimiento en la prueba 3: ¡" + peorTercera + "! (" + peorNotaTercera + " puntos)");
        System.out.println("=========================================================");
    }
}
