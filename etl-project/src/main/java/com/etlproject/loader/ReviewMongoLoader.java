package com.etlproject.loader;

import com.etlproject.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReviewMongoLoader
        implements Loader {

    @Override
    public void load(
            List<Map<String, Object>>
                    data
    ) {

        try {

            MongoCollection<Document>
                    collection =
                    MongoDBConfig
                            .getDatabase()
                            .getCollection(
                                    "product_reviews"
                            );

            collection.drop();

            List<Document>
                    documents =
                    new ArrayList<>();

            for (
                    Map<String, Object>
                            row : data
            ) {

                Document document =
                        new Document(row);

                documents.add(
                        document
                );
            }

            collection.insertMany(
                    documents
            );

            System.out.println(
                    documents.size()
                            + " product reviews inserted"
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
}