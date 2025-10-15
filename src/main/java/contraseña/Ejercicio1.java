//Nombre: Carhuarica Aguilar,Joel Gustavo
//Codigo:20222270I
package contraseña;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

  class Contraseña {
    
    private String contraseña;
    
    // Método para registrar la contraseña
    public void registrarContraseña() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la contraseña: ");
        this.contraseña = scanner.nextLine();
    }
    
    // Método para validar la contraseña
    public void validarContraseña() {
        if (contraseña.length() < 12) {
            System.out.println("Posición: 1 - Muy corta (menos de 12 caracteres)");
            return;
        }
        
        if (!contraseña.matches(".*[A-Z].*")) {
            System.out.println("Posición: 2 - Debe tener al menos una letra mayúscula.");
            return;
        }
        
        if (!contraseña.matches(".*[a-z].*")) {
            System.out.println("Posición: 3 - Debe tener al menos una letra minúscula.");
            return;
        }
        
        if (!contraseña.matches(".*[0-9].*")) {
            System.out.println("Posición: 4 - Debe tener al menos un número.");
            return;
        }//
        
        if (!contraseña.matches(".*[!@#$%^&*()_+=-].*")) {
            System.out.println("Posición: 5 - Debe tener al menos un símbolo del conjunto permitido.");
            return;
        }
        
        // Verificar que no haya caracteres repetidos consecutivameente
        Pattern pattern = Pattern.compile("(.)\\1");
        Matcher matcher = pattern.matcher(contraseña);
        if (matcher.find()) {
            System.out.println("Posición: 6 - No puede tener caracteres repetidos consecutivamente.");
            return;
        }
        
     
        if (contraseña.contains(" ")) {
            System.out.println("Posición: 7 - No puede contener espacios en blanco.");
            return;
        }
        
        // Si la contraseña cumple con todas las reglas
        System.out.println("Posición: 0 - Cumple todas las reglas.");
    }
    
 
    public void visualizarContraseña() {
        System.out.println("Contraseña ingresada: " + contraseña);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Contraseña c = new Contraseña();
        
        while (true) {
            System.out.println("\nMenú:");
            System.out.println("1) Registrar Contraseña ");
            System.out.println("2) Validar Contraseña ");
            System.out.println("3) Visualizar Contraseña ");
            System.out.println("4) Salir");
            
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();  // Consumir el salto de línea
            
            switch (opcion) {
                case 1:
                    c.registrarContraseña();
                    break;
                case 2:
                    c.validarContraseña();
                    break;
                case 3:
                    c.visualizarContraseña();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    return;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        }
    }
}
