package com.etlproject;

import com.etlproject.ai.AIAccuracyEvaluator;
import com.etlproject.ai.AIRecommendationLogger;
import com.etlproject.extractor.CSVExtractor;
import com.etlproject.extractor.Extractor;
import com.etlproject.extractor.JSONExtractor;
import com.etlproject.extractor.MySQLExtractor;
import com.etlproject.loader.*;
import com.etlproject.quality.DataQualityReporter;
import com.etlproject.transformer.DataCleaner;
import com.etlproject.transformer.Transformer;
import com.etlproject.utils.ETLLogger;
import com.etlproject.utils.SyncTrackerUpdater;
import com.etlproject.extractor.ReviewExtractor;
import com.etlproject.loader.ReviewMongoLoader;
import com.etlproject.utils.MongoAnalytics;
import com.etlproject.utils.MySQLAnalytics;
import com.etlproject.utils.DatabaseComparison;
import com.etlproject.utils.DataConsistencyValidator;
import com.etlproject.ai.AIDataProfiler;
import com.etlproject.ai.AIValidationReport;


import java.util.List;
import java.util.Map;

public class EtlProjectApplication {

    public static void main(String[] args) {

        System.out.println("===================ETL Project Application========================");

        System.out.println("Company : NIIT CHINA");
        System.out.println("Author : VIPIN SINGH NEGI");

        System.out.println("===================================================================");

        long startTime =
                System.currentTimeMillis();

        DataConsistencyValidator
                validator =
                new DataConsistencyValidator();
        // ====================================
        // Pipeline 1: CSV → MySQL
        // ====================================

        System.out.println(
                "\n===== CSV TO MYSQL PIPELINE ====="
        );

        Extractor csvExtractor =
                new CSVExtractor();

        Transformer transformer =
                new DataCleaner();

        Loader mysqlLoader =
                new MySQLLoader();

        DataQualityReporter reporter =
                new DataQualityReporter();

        List<Map<String, Object>>
                csvData =
                csvExtractor.extract();

        AIDataProfiler
                profiler =
                new AIDataProfiler();

        String aiResponse =
                profiler.analyze(
                        csvData
                );

        AIAccuracyEvaluator
                evaluator =
                new AIAccuracyEvaluator();

        double accuracy =
                evaluator.evaluate(
                        aiResponse
                );

        new AIRecommendationLogger()
                .saveRecommendation(
                        aiResponse,
                        accuracy
                );

        new AIValidationReport()
                .generateReport(
                        aiResponse
                );

        List<Map<String, Object>>
                cleanedData =
                transformer.transform(
                        csvData
                );

        reporter.generateReport(
                cleanedData
        );

        mysqlLoader.load(
                cleanedData
        );
        validator
                .validateCSVPipeline(
                        cleanedData.size()
                );

        // ====================================
        // Pipeline 2: JSON → MongoDB
        // ====================================

        System.out.println(
                "\n===== JSON TO MONGODB PIPELINE ====="
        );

        Extractor jsonExtractor =
                new JSONExtractor();

        Loader mongoLoader =
                new MongoDBLoader();

        List<Map<String, Object>>
                jsonData =
                jsonExtractor.extract();

        mongoLoader.load(
                jsonData
        );
        validator
                .validateMongoPipeline(
                        jsonData.size()
                );
        // ==========================
// Product Review Analytics
// ==========================

        System.out.println(
                "\n===== PRODUCT REVIEW PIPELINE ====="
        );

        Extractor reviewExtractor =
                new ReviewExtractor();

        Loader reviewLoader =
                new ReviewMongoLoader();

        List<Map<String, Object>>
                reviewData =
                reviewExtractor.extract();

        reviewLoader.load(
                reviewData
        );

        MongoAnalytics
                analytics =
                new MongoAnalytics();

        analytics.runAnalytics();
// ==========================
// Product Review Analytics
// ==========================

        System.out.println(
                "\n===== MYSQL ANALYTICS ====="
        );

        MySQLAnalytics
                mysqlAnalytics =
                new MySQLAnalytics();

        mysqlAnalytics
                .runAnalytics();

        // ==========================
// Comparison
// ==========================
        DatabaseComparison
                comparison =
                new DatabaseComparison();

        comparison
                .compareDatabases();
        // ====================================
        // Pipeline 3:
        // Incremental MySQL ETL
        // source_orders → fact_order
        // ====================================

        System.out.println(
                "\n===== INCREMENTAL MYSQL ETL ====="
        );

        Extractor mysqlExtractor =
                new MySQLExtractor();

        Loader factLoader =
                new FactOrderLoader();

        DimensionLoader
                dimensionLoader =
                new DimensionLoader();

        List<Map<String, Object>>
                orderData =
                mysqlExtractor.extract();

        dimensionLoader
                .loadUsers(
                        orderData
                );

        dimensionLoader
                .loadItems(
                        orderData
                );

        dimensionLoader
                .loadDates(
                        orderData
                );

        factLoader.load(
                orderData
        );
        validator
                .validateWarehousePipeline(
                        orderData.size()
                );

        new SyncTrackerUpdater()
                .updateSyncTime();

        // ====================================
        // ETL Logging
        // ====================================

        long endTime =
                System.currentTimeMillis();

        int rowsProcessed =
                csvData.size()
                        + jsonData.size()
                        + orderData.size();

        int successCount =
                rowsProcessed;

        int failureCount =
                0;

        ETLLogger logger =
                new ETLLogger();

        logger.logExecution(
                startTime,
                endTime,
                rowsProcessed,
                successCount,
                failureCount
        );

        System.out.println(
                "\nETL Pipeline Finished Successfully"
        );
    }
}