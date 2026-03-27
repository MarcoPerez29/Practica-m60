package com.ebac.modulo60.model;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import javax.sound.midi.Soundbank;
import java.util.Objects;
import java.util.Optional;

public class TelefonoModel {

    private final MongoCollection<Document> collection;

    public TelefonoModel(MongoDatabase database) {
        collection = database.getCollection("telefono");
    }
    public void save(Document document) {
        //Insertar el nuevo libro en la colección
        collection.insertOne(document);
    }

    public void get() {
        //Obtener todos los documentos (telefonos) de la colección
        FindIterable<Document> telefonos = collection.find();

        //Mostrar los resultados
        for (Document telefono : telefonos) {
            /*ObjectId id = telefono.getObjectId("_id");
            String numero = telefono.getString("numero");
            String tipo = telefono.getString("tipo");*/

            System.out.println(telefono);
        }
    }

    public Optional<Document> getById(Document document) {
        //obtener todos los documentos (usuarios) que hagan match con el documento
        Document telefono = collection.find().first();

        if (!Objects.isNull(telefono)) {
            /*//Mostrar los resultados
            ObjectId id = telefono.getObjectId("_id");
            String numero = telefono.getString("numero");
            String tipo = telefono.getString("tipo");
            System.out.println("Id: " + id + ", Numero: " + numero + ", Tipo: " + tipo);*/

            System.out.println(telefono);
            return Optional.of(telefono);
        }
        return Optional.empty();
    }

    public void update(Document documentoActual, Document documentoNuevo) {
        //Actualizar el libro que cumple con el filtro
        UpdateResult updateResult = collection.updateOne(documentoActual, documentoNuevo);

        if (updateResult.getModifiedCount() > 0) {
            System.out.println("Telefono actualizado con éxito");
        } else {
            System.out.println("El telefono no fue encontrado");
        }
    }

    public void delete(Document document) {
        //Eliminar el telefono que cumple con el filtro
        DeleteResult deleteResult = collection.deleteOne(document);

        if (deleteResult.getDeletedCount() > 0) {
            System.out.println("Telefono eliminado con éxito");
        } else {
            System.out.println("El telefono no fue encontrado");
        }
    }
}
