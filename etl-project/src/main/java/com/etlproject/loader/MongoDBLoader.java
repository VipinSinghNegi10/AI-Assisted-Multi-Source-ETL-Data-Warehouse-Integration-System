package com.etlproject.loader;

import com.etlproject.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.util.*;

public class MongoDBLoader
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
                                    "user_logs"
                            );

            // Group events by user
            Map<Integer, List<Document>>
                    groupedEvents =
                    new HashMap<>();

            for (
                    Map<String, Object>
                            row : data
            ) {

                int userId =
                        Integer.parseInt(
                                row.get(
                                        "userId"
                                ).toString()
                        );

                Document event =
                        new Document(
                                "action",
                                row.get(
                                        "action"
                                )
                        )
                                .append(
                                        "time",
                                        row.get(
                                                "time"
                                        )
                                );

                groupedEvents
                        .computeIfAbsent(
                                userId,
                                k ->
                                        new ArrayList<>()
                        )
                        .add(event);
            }

            List<Document>
                    documents =
                    new ArrayList<>();

            for (
                    Map.Entry<
                            Integer,
                            List<Document>
                            >
                            entry
                    :
                    groupedEvents.entrySet()
            ) {

                Document userDocument =
                        new Document(
                                "userId",
                                entry.getKey()
                        )
                                .append(
                                        "events",
                                        entry.getValue()
                                );

                documents.add(
                        userDocument
                );
            }

            if (
                    !documents.isEmpty()
            ) {

                collection.insertMany(
                        documents
                );
            }

            System.out.println(
                    documents.size()
                            + " nested MongoDB documents inserted"
            );

        } catch (Exception e) {

            System.out.println(
                    "MongoDB Load Failed: "
                            + e.getMessage()
            );
        }
    }
}