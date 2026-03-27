package com.ebac.modulo60.model;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Objects;
import java.util.Optional;

public class DireccionModel {

    private final MongoCollection<Document> collection;


    public DireccionModel(MongoDatabase database) {
        collection = database.getCollection("direccion");
    }

    public void save(Document document) {
        //Insertar el nuevo libro en la colección
        collection.insertOne(document);
    }

    public void get() {
        //Obtener todos los documentos (direccion) de la colección
        FindIterable<Document> direcciones = collection.find();

        //Mostrar los resultados
        for (Document direccion : direcciones) {
            /*ObjectId id = direccion.getObjectId("_id");
            String calle = direccion.getString("calle");
            int numero = direccion.getInteger("numero");
            String estado = direccion.getString("estado");
            System.out.println("Id: " + id + ", Calle: " + calle + ",Numero: " + numero + ", Estado: " + estado);*/

            System.out.println(direccion);
        }
    }

    public Optional<Document> getById(Document document) {
        //Obtener todos los documentos (direcciones) que hagan match con el documento
        Document direccion = collection.find(document).first();

        if (!Objects.isNull(direccion)) {
            //Mostrar los resultados
            /*ObjectId id = direccion.getObjectId("_id");
            String calle = direccion.getString("calle");
            int numero = direccion.getInteger("numero");
            String estado = direccion.getString("estado");
            System.out.println("Id: " + id + ", Calle: " + calle + ",Numero: " + numero + ", Estado: " + estado);*/

            System.out.println(direccion);
            return Optional.of(direccion);
        }

        return Optional.empty();
    }

    public void update(Document documentActual, Document documentNuevo) {
        //Actualizar el libro que cumple con el filtro
        UpdateResult updateResult = collection.updateOne(documentActual, documentNuevo);

        if (updateResult.getModifiedCount() > 0) {
            System.out.println("Direccion actualizada con éxito");
        } else {
            System.out.println("La direccion no fue encontrada");
        }
    }

    public void delete(Document document) {
        //Eliminar la direccion que cumple con el filtro
        DeleteResult deleteResult = collection.deleteOne(document);

        if (deleteResult.getDeletedCount() > 0) {
            System.out.println("Direccion eliminada con éxito");
        } else {
            System.out.println("La direccion no fue encontrada");
        }
    }
}
