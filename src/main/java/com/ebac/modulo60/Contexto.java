package com.ebac.modulo60;

import com.ebac.modulo60.model.TelefonoModel;
import com.ebac.modulo60.model.DireccionModel;
import com.ebac.modulo60.model.UsuarioModel;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Optional;

public class Contexto {

    public static void main(String[] args) {
        String connectionString = "mongodb://root:toor@localhost:27017";
        MongoClient mongoClient = MongoClients.create(connectionString);
        MongoDatabase database = mongoClient.getDatabase("modulo60");


        /// Usuario
        /*UsuarioModel usuarioModel = new UsuarioModel(database);
        //Crear un usuario
        *//*Document document = new Document("nombre", "Isaac")
                .append("edad", 31)
                        .append("profesion", "Programador Java");
        usuarioModel.save(document);*//*

        // Listar usuario por id
        ObjectId objectId = new ObjectId("69c709044c6e3b5e49434b61");
        Document documentoABuscar = new Document("_id", objectId);
        Optional<Document> usuarioEncontrado = usuarioModel.getById(documentoABuscar);

        // Actualizar usuario
        usuarioEncontrado.ifPresent(usuarioActual -> {
            Document document = new Document("nombre", "Pedro").append("edad", 20);
            Document usuarioActualizado = new Document("$set", document);

            usuarioModel.update(usuarioActual, usuarioActualizado);
        });

        // Listar usuarios
        usuarioModel.get();*/





        /// Telefono
        TelefonoModel telefonoModel = new TelefonoModel(database);
        // Crear un telefono
        /*Document document = new Document("numero", "+52 123-456-7890")
                .append("tipo", "celular");
        telefonoModel.save(document);*/

        // Listar telefonos
        /*telefonoModel.get();*/





        /// Direccion
        DireccionModel direccionModel = new DireccionModel(database);
        //Crear una direccion
        /*Document document = new Document("calle", "Reforma")
                .append("numero", 23)
                .append("estado", "Veracruz");
        direccionModel.save(document);*/

        // Listar usuario por id
        ObjectId objectId = new ObjectId("69c70be49de81629deda3eed");
        Document documentoABuscar = new Document("_id", objectId);
        Optional<Document> usuarioEncontrado = direccionModel.getById(documentoABuscar);

        /*// Actualizar usuario
        usuarioEncontrado.ifPresent(usuarioActual -> {
            Document document = new Document("calle", "San Juan").append("numero", 18);
            Document usuarioActualizado = new Document("$set", document);

            direccionModel.update(usuarioActual, usuarioActualizado);
        });*/

        // Eliminar usuario
        usuarioEncontrado.ifPresent(direccionModel::delete);

        // Listar direcciones
        direccionModel.get();
    }
}
