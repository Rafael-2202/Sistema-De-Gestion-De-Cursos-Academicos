/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemadegestiondecursosacademicos;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

class Nodo {
    String nombre;
    List<Nodo> hijos;
    HashSet<String> inscritos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
        this.inscritos = new HashSet<>();
    }
}

class GestorAcademico{
    private HashMap<String, String> baseAlumnos = new HashMap<>();
    private Nodo raiz;
    
    public GestorAcademico(String nombreCarrera) {
        this.raiz = new Nodo(nombreCarrera);  
    }
    
    public void registrarAlumno(String matricula, String nombre) {
        baseAlumnos.put(matricula, nombre);
        System.out.println("Alumno [" + nombre + "] guardado en el sistema.");
    }
    
    public Nodo getRaiz() {
        return raiz;
    }
    
    public Nodo buscarMateria(Nodo actual, String nombreMateria) {
    // 1. ¿Es este el nodo que buscamos?
        if (actual.nombre.equalsIgnoreCase(nombreMateria)) {
            return actual;
        }

        // 2. Si no, buscamos en todos sus hijos (recursividad)
        for (Nodo hijo : actual.hijos) {
            Nodo encontrado = buscarMateria(hijo, nombreMateria);
            if (encontrado != null) {
                return encontrado; // ¡Lo encontramos!
            }
        }

        // 3. Si terminamos y no hay nada
        return null;
    }
    
    public void nodos_hijos() {
        // 1. Definimos las Carreras (Hijos de la Raíz/Universidad)
        Nodo ingSoftware = new Nodo("Software");
        Nodo ingCivil = new Nodo("Civil");

        this.raiz.hijos.add(ingSoftware);
        this.raiz.hijos.add(ingCivil);

        // 2. Definimos Semestres para Software
        Nodo sem1Software = new Nodo("1er Semestre - Software");
        Nodo sem2Software = new Nodo("2do Semestre - Software");
        ingSoftware.hijos.add(sem1Software);
        ingSoftware.hijos.add(sem2Software);

        // 3. Definimos Materias para Software
        sem1Software.hijos.add(new Nodo("Programacion"));
        sem1Software.hijos.add(new Nodo("Calculo Diferencial"));
        sem2Software.hijos.add(new Nodo("Estructura de Datos"));

        // 4. Definimos Semestres y Materias para Civil
        Nodo sem1Civil = new Nodo("1er Semestre - Civil");
        Nodo sem2Civil = new Nodo("2do Semestre - Civil");
        ingCivil.hijos.add(sem1Civil);
        ingCivil.hijos.add(sem2Civil);
        sem1Civil.hijos.add(new Nodo("Ladrillo 1"));
        sem2Civil.hijos.add(new Nodo("Cemento 2"));

        System.out.println(">>> Mapa curricular de la UPLC cargado correctamente.");
}
    
    public void inscribirAlumno(String matricula, Nodo materia) {
        // 1. Validar en el Diccionario
        if (!baseAlumnos.containsKey(matricula)) {
            System.out.println("ERROR: La matrícula " + matricula + " no existe.");
            return;
        }

        // 2. Validar en el Conjunto de la materia
        if (materia.inscritos.add(matricula)) {
            System.out.println("¡ÉXITO! " + baseAlumnos.get(matricula) + " inscrito en " + materia.nombre);
        } else {
            System.out.println("AVISO: El alumno ya está inscrito en esta materia (Duplicado evitado).");
        }
    }
    
}

public class SistemaDeGestionDeCursosAcademicos {
    public static void main(String[] args) {
        // Usamos el nombre del Scanner que pusiste, me gustó el detalle
        Scanner Abby = new Scanner(System.in);
        
        // 1. Iniciamos el gestor con el nombre de tu Uni
        GestorAcademico gestor = new GestorAcademico("Universidad Politecnica de Lazaro Cardenas");
        
        // 2. ¡IMPORTANTE! Cargamos las carreras y materias que definiste
        gestor.nodos_hijos();
        
        int opcion = 0;
        while (opcion != 3) {
            System.out.println("\n=== SISTEMA GESTIÓN SIKIBIDI TOILETTE BR BR PATAPIM ===");
            System.out.println("1. Registrar nuevo alumno");
            System.out.println("2. Inscribir alumno a una materia");
            System.out.println("3. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = Abby.nextInt();
            Abby.nextLine(); // Limpiar el buffer

            if (opcion == 1) {
                System.out.print("Ingresa matricula: ");
                String mat = Abby.nextLine();
                System.out.print("Ingresa nombre completo: ");
                String nom = Abby.nextLine();
                gestor.registrarAlumno(mat, nom);

            } else if (opcion == 2) {
                System.out.println("\nCarreras disponibles:");
                     for (Nodo carrera : gestor.getRaiz().hijos) {
                        System.out.println("- " + carrera.nombre);
                    }
                System.out.print("¿A que materia se quiere inscribir?: ");
                String nombreMat = Abby.nextLine();
                
                // Usamos tu buscador recursivo
                Nodo materiaEncontrada = gestor.buscarMateria(gestor.getRaiz(), nombreMat);

                if (materiaEncontrada != null) {
                    System.out.print("Matricula del alumno: ");
                    String mat = Abby.nextLine();
                    gestor.inscribirAlumno(mat, materiaEncontrada);
                } else {
                    System.out.println("ERROR: La materia '" + nombreMat + "' no existe en el sistema.");
                }
            }
        }
        System.out.println("Cerrando sistema... ¡Exito en la entrega, Nine Studio!");
    }
}
