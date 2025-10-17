package consulta;

import java.util.Scanner;
import model.Usuario;
import repository.UsuarioRepository;

public class ConsultaUsuarioPorId {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();

        System.out.print("Ingrese el ID del usuario: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // Limpiar buffer

        System.out.println("¿Qué desea hacer?");
        System.out.println("1. Consultar usuario");
        System.out.println("2. Actualizar usuario");
        System.out.println("3. Eliminar usuario");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        switch (opcion) {
            case 1:
                Usuario usuario = usuarioRepository.buscarUsuarioPorId(id);
                if (usuario != null) {
                    System.out.println("Usuario encontrado:");
                    System.out.println("Id: " + usuario.getId() +
                                       " Nombre: " + usuario.getNombre() +
                                       " Edad: " + usuario.getEdad());
                } else {
                    System.out.println("No se encontró usuario con ese ID.");
                }
                break;
            case 2:
                System.out.print("Ingrese nuevo nombre: ");
                String nuevoNombre = scanner.nextLine();
                System.out.print("Ingrese nueva edad: ");
                Long nuevaEdad = scanner.nextLong();
                boolean actualizado = usuarioRepository.actualizarUsuario(id, nuevoNombre, nuevaEdad);
                if (actualizado) {
                    System.out.println("Usuario actualizado correctamente.");
                } else {
                    System.out.println("No se pudo actualizar el usuario.");
                }
                break;
            case 3:
                boolean eliminado = usuarioRepository.eliminarUsuario(id);
                if (eliminado) {
                    System.out.println("Usuario eliminado correctamente.");
                } else {
                    System.out.println("No se pudo eliminar el usuario.");
                }
                break;
            default:
                System.out.println("Opción no válida.");
        }

        scanner.close();
    }
}