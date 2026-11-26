package com.transporte.demo.analytics;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.stereotype.Service;

@Service
public class ViajeAnalyticsService {

    private final SparkSession spark;

    public ViajeAnalyticsService(SparkSession spark) {
        this.spark = spark;
    }

    public Dataset<Row> obtenerViajes() {

        return spark.read()
                .format("mongodb")
                .option("database", "transporte_carga")
                .option("collection", "viajes")
                .load();
    }
}