package com.snoa;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import java.util.Arrays;
import org.bson.Document;

public class TallerMongoDB {

    public static void main(String[] args) {
       // 🔹 Ordenar un arreglo con Arrays
        int[] numeros = {3, 5, 1, 4};
        Arrays.sort(numeros);
        System.out.println("Arreglo ordenado: " + Arrays.toString(numeros));

        // 1️⃣ Conexión a MongoDB
        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase database = mongoClient.getDatabase("tienda_enfoque");

        // 2️⃣ Obtener colecciones
        MongoCollection<Document> usuarios = database.getCollection("usuarios");
        MongoCollection<Document> clientes = database.getCollection("clientes");
        MongoCollection<Document> productos = database.getCollection("productos");
        MongoCollection<Document> ventas = database.getCollection("ventas");

        // 3️⃣ Limpiar colecciones para evitar duplicados
        usuarios.drop();
        clientes.drop();
        productos.drop();
        ventas.drop();

        // 4️⃣ Insertar documentos en usuarios
        usuarios.insertMany(Arrays.asList(
            new Document("_id","U001").append("nombre","Mario").append("rol","administrador").append("correo","mario@tienda.com"),
            new Document("_id","U002").append("nombre","Carlos").append("rol","diseñador").append("correo","carlos@tienda.com"),
            new Document("_id","U003").append("nombre","Silvana Noa").append("rol","contadora").append("correo","silvana@tienda.com"),
            new Document("_id","U004").append("nombre","Ana").append("rol","vendedor").append("correo","ana@tienda.com"),
            new Document("_id","U005").append("nombre","Luis").append("rol","vendedor").append("correo","luis@tienda.com")
        ));

        // 5️⃣ Insertar documentos en clientes
        clientes.insertMany(Arrays.asList(
            new Document("_id","C001").append("nombre","Juan Pérez").append("correo","juan@cliente.com"),
            new Document("_id","C002").append("nombre","María López").append("correo","maria@cliente.com"),
            new Document("_id","C003").append("nombre","Pedro Gómez").append("correo","pedro@cliente.com"),
            new Document("_id","C004").append("nombre","Lucía Torres").append("correo","lucia@cliente.com"),
            new Document("_id","C005").append("nombre","Fernando Díaz").append("correo","fernando@cliente.com")
        ));

        // 6️⃣ Insertar documentos en productos
        productos.insertMany(Arrays.asList(
            new Document("_id","P001").append("nombre","Diseño de Logo").append("precio",50.0).append("stock",10),
            new Document("_id","P002").append("nombre","Tarjetas de Presentación").append("precio",20.0).append("stock",100),
            new Document("_id","P003").append("nombre","Diseño de Flyer Publicitario").append("precio",35.0).append("stock",50),
            new Document("_id","P004").append("nombre","Banner Publicitario").append("precio",80.0).append("stock",20),
            new Document("_id","P005").append("nombre","Diseño para Redes Sociales").append("precio",60.0).append("stock",40),
            new Document("_id","P006").append("nombre","Diseño de Página Web").append("precio",300.0).append("stock",5)
        ));

        // 7️⃣ Insertar documentos en ventas
        ventas.insertMany(Arrays.asList(
            new Document("_id","V001").append("cliente_id","C001").append("productos",Arrays.asList("P001","P002")).append("total",70.0),
            new Document("_id","V002").append("cliente_id","C002").append("productos",Arrays.asList("P003")).append("total",35.0),
            new Document("_id","V003").append("cliente_id","C003").append("productos",Arrays.asList("P004","P005")).append("total",140.0),
            new Document("_id","V004").append("cliente_id","C004").append("productos",Arrays.asList("P006")).append("total",300.0),
            new Document("_id","V005").append("cliente_id","C005").append("productos",Arrays.asList("P001","P005")).append("total",110.0)
        ));

        // 8️⃣ Mostrar documentos para verificar inserción
        System.out.println("----- Usuarios -----");
        for (Document doc : usuarios.find()) {
            System.out.println(doc.toJson());
        }

        System.out.println("----- Clientes -----");
        for (Document doc : clientes.find()) {
            System.out.println(doc.toJson());
        }

        System.out.println("----- Productos -----");
        for (Document doc : productos.find()) {
            System.out.println(doc.toJson());
        }

        System.out.println("----- Ventas -----");
        for (Document doc : ventas.find()) {
            System.out.println(doc.toJson());
        }

        System.out.println("Conexión exitosa y prueba realizada");

    }
}
