package com.etlproject.utils;

import com.etlproject.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.util.Arrays;

public class MongoAnalytics {

    public void runAnalytics() {

        MongoCollection<Document>
                collection =
                MongoDBConfig
                        .getDatabase()
                        .getCollection(
                                "product_reviews"
                        );

        System.out.println(
                "\n===== PRODUCT RATING ANALYTICS ====="
        );

        collection.aggregate(
                Arrays.asList(

                        new Document(
                                "$group",
                                new Document(
                                        "_id",
                                        "$productName"
                                )
                                        .append(
                                                "avgRating",
                                                new Document(
                                                        "$avg",
                                                        "$rating"
                                                )
                                        )
                        ),

                        new Document(
                                "$sort",
                                new Document(
                                        "avgRating",
                                        -1
                                )
                        )
                )
        ).forEach(doc ->
                System.out.println(doc)
        );

        System.out.println(
                "\n===== NEGATIVE REVIEWS ====="
        );

        collection.aggregate(
                Arrays.asList(

                        new Document(
                                "$match",
                                new Document(
                                        "rating",
                                        new Document(
                                                "$lte",
                                                2
                                        )
                                )
                        )
                )
        ).forEach(doc ->
                System.out.println(doc)
        );
    }
}