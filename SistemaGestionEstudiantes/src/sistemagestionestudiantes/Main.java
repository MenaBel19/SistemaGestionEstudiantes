package sistemagestionestudiantes; 
  
public class Main { 
    public static void main(String[] args) { 
        Estudiante estudiante = 
                new Estudiante("C12345", "Ana"); 
  
        System.out.println(estudiante.mostrarInformacion()); 
    } 
} 
