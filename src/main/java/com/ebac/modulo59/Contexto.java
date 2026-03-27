package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;
import com.ebac.modulo59.model.DireccionModel;
import com.ebac.modulo59.model.TelefonoModel;
import com.ebac.modulo59.model.UsuarioModel;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Contexto {

    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("coneccionLocalMySQL");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        /// USUARIOS
        UsuarioModel usuarioModel = new UsuarioModel(entityManager);
        /*// Crear usuarios
        Usuario usuarioJuan = new Usuario();
        usuarioJuan.setNombre("Juan");
        usuarioJuan.setEdad(20);
        usuarioModel.save(usuarioJuan);

        //Obtener usuario
        Usuario usuario = usuarioModel.getById(1);
        System.out.println("Usuario Juan: " + usuario);

        // Actualizar usuario
        usuario.setEdad(50);
        usuarioModel.update(usuarioJuan);
        Usuario usuarioJuanActualizado = usuarioModel.getById(1);
        System.out.println("Usuario Juan actualizado: " + usuarioJuanActualizado);*/

        /*// Eliminar usuario
        Usuario usuario = usuarioModel.getById(1);
        usuarioModel.delete(usuario);
        usuario = usuarioModel.getById(1);
        System.out.println("Usuario Juan: " + usuario);*/

        // Crear varios usuarios
//        crearUsuarios(15, usuarioModel);

        /*usuarioModel.getUsuarios()
                .forEach(System.out::println);*/



        /// DIRECCIONES
        DireccionModel direccionModel = new DireccionModel(entityManager);
        /*// Crear direccion
        Direccion direccionNueva = new Direccion();
        direccionNueva.setIdUsuario(2);
        direccionNueva.setCalle("Guerrero");
        direccionNueva.setEstado("Sonora");
        direccionNueva.setNumero(61);
        direccionModel.save(direccionNueva);*/

        /*// Obtener direccion
        Direccion direccion = direccionModel.getById(3);
        System.out.println("Direccion nueva: " + direccion);*/

        /*// Actualizar direccion
        direccion.setCalle("Calvario");
        direccion.setNumero(10);
        direccionModel.update(direccionNueva);
        Direccion direccionNuevaActualizada = direccionModel.getById(3);
        System.out.println("Direccion nueva actualizada: " + direccionNuevaActualizada);*/

        // Eliminar direccion
        Direccion direccionToDelete = direccionModel.getById(3);
        direccionModel.delete(direccionToDelete);
        direccionToDelete = direccionModel.getById(3);
        System.out.println("Direccion nueva: " + direccionToDelete);

        /*direccionModel.getDirecciones()
                .forEach(System.out::println);*/



        /// TELEFONOS
        /*TelefonoModel telefonoModel = new TelefonoModel(entityManager);
        telefonoModel.getTelefonos()
                .forEach(System.out::println);*/


        // Cerrar la conexion
        entityManager.close();
        entityManagerFactory.close();
    }

}
