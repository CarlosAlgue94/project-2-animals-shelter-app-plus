package org.nouscolls.repository;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationLevel;
import com.mongodb.client.model.ValidationOptions;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.mongo.transitions.Mongod;
import de.flapdoodle.embed.mongo.transitions.RunningMongodProcess;
import de.flapdoodle.embed.mongo.types.DatabaseDir;
import de.flapdoodle.reverse.TransitionWalker;
import de.flapdoodle.reverse.transitions.Start;
import org.bson.Document;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MongoConnection {
    private static final String LOCAL_URI = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "nous_colls_db";
    private static final String EMBEDDED_DATA_DIR = "embedded_db";

    private static MongoClient client;
    private static MongoDatabase database;
    private static TransitionWalker.ReachedState<RunningMongodProcess> embeddedMongo;

    private MongoConnection() {}

    public static synchronized MongoDatabase getDatabase() {
        if (database == null) {
            client = connectLocalOrEmbedded();
            database = client.getDatabase(DATABASE_NAME);
            initializeSchemas(database);
        }
        return database;
    }

    private static MongoClient connectLocalOrEmbedded() {
        try {
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(LOCAL_URI))
                    .applyToClusterSettings(builder ->
                            builder.serverSelectionTimeout(2, TimeUnit.SECONDS))
                    .build();

            MongoClient localClient = MongoClients.create(settings);
            localClient.getDatabase("admin").runCommand(new Document("ping", 1));
            System.out.println("Conectado a MongoDB local (" + LOCAL_URI + ")");
            return localClient;
        } catch (Exception e) {
            System.out.println("MongoDB local no disponible. Iniciando MongoDB embebido (Flapdoodle)...");
        }

        try {
            Path dataPath = Paths.get(EMBEDDED_DATA_DIR).toAbsolutePath();
            Files.createDirectories(dataPath);

            Mongod mongod = Mongod.builder()
                    .databaseDir(Start.to(DatabaseDir.class)
                            .initializedWith(DatabaseDir.of(dataPath)))
                    .build();

            embeddedMongo = mongod.start(Version.Main.V8_0);
            String host = embeddedMongo.current().getServerAddress().getHost();
            int port = embeddedMongo.current().getServerAddress().getPort();
            String embeddedUri = "mongodb://" + host + ":" + port;

            System.out.println("MongoDB embebido iniciado en " + embeddedUri);
            return MongoClients.create(embeddedUri);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo iniciar ni conectar a MongoDB", e);
        }
    }

    private static void initializeSchemas(MongoDatabase db) {
        List<String> existingCollections = db.listCollectionNames().into(new ArrayList<>());

        if (!existingCollections.contains("questions")) {
            Document questionSchema = Document.parse("""
                {
                  "$jsonSchema": {
                    "bsonType": "object",
                    "required": ["category", "language", "statement", "options", "correctIndex", "educationalTip"],
                    "properties": {
                      "category": {
                        "enum": ["DOGS", "CATS", "BIRDS", "SMALL_MAMMALS", "REPTILES_AMPHIBIANS"],
                        "description": "Valid pet category"
                      },
                      "language": {
                        "enum": ["CA", "ES", "EN"],
                        "description": "Question language"
                      },
                      "statement": {
                        "bsonType": "string",
                        "minLength": 5
                      },
                      "options": {
                        "bsonType": "array",
                        "minItems": 3,
                        "maxItems": 3,
                        "items": { "bsonType": "string", "minLength": 1 }
                      },
                      "correctIndex": {
                        "bsonType": "int",
                        "minimum": 0,
                        "maximum": 2
                      },
                      "educationalTip": {
                        "bsonType": "string",
                        "minLength": 5
                      }
                    }
                  }
                }
                """);

            ValidationOptions valOpts = new ValidationOptions()
                    .validator(questionSchema)
                    .validationLevel(ValidationLevel.STRICT)
                    .validationAction(ValidationAction.ERROR);

            db.createCollection("questions", new CreateCollectionOptions().validationOptions(valOpts));
        }

        if (!existingCollections.contains("game_records")) {
            Document recordSchema = Document.parse("""
                {
                  "$jsonSchema": {
                    "bsonType": "object",
                    "required": ["username", "category", "correctCount", "incorrectCount", "scorePercentage", "playedAt"],
                    "properties": {
                      "username": {
                        "bsonType": "string",
                        "minLength": 1,
                        "maxLength": 20
                      },
                      "category": {
                        "enum": ["DOGS", "CATS", "BIRDS", "SMALL_MAMMALS", "REPTILES_AMPHIBIANS"]
                      },
                      "correctCount": {
                        "bsonType": "int",
                        "minimum": 0
                      },
                      "incorrectCount": {
                        "bsonType": "int",
                        "minimum": 0
                      },
                      "scorePercentage": {
                        "bsonType": "int",
                        "minimum": 0,
                        "maximum": 100
                      },
                      "playedAt": {
                        "bsonType": "string",
                        "minLength": 10
                      }
                    }
                  }
                }
                """);

            ValidationOptions valOpts = new ValidationOptions()
                    .validator(recordSchema)
                    .validationLevel(ValidationLevel.STRICT)
                    .validationAction(ValidationAction.ERROR);

            db.createCollection("game_records", new CreateCollectionOptions().validationOptions(valOpts));
        }
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
            database = null;
        }
        if (embeddedMongo != null) {
            embeddedMongo.close();
            embeddedMongo = null;
        }
    }
}