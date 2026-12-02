package org.nouscolls.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.ValidationAction;
import com.mongodb.client.model.ValidationLevel;
import com.mongodb.client.model.ValidationOptions;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MongoConnection {
    private static final String CONNECTION_URI = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "nous_colls_db";

    private static MongoClient client;
    private static MongoDatabase database;

    private MongoConnection() {}

    public static synchronized MongoDatabase getDatabase() {
        if (database == null) {
            client = MongoClients.create(CONNECTION_URI);
            database = client.getDatabase(DATABASE_NAME);
            initializeSchemas(database);
        }
        return database;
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

    public static void close() {
        if (client != null) {
            client.close();
            client = null;
            database = null;
        }
    }
}