package sistemagestionestudiantes; 
  
public class Main { 
    public static void main(String[] args) { 
        Estudiante estudiante = 
                new Estudiante("C12345", "Ana", "ana@gmail.com"); 
  System.out.println("Sistema de Gestión de Estudiantes"); 
        System.out.println(estudiante.mostrarInformacion()); 
    } 
} 
