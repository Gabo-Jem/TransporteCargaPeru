
package com.transporte.demo.analytics;

import org.apache.spark.sql.SparkSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SparkConfig {

    @Bean(destroyMethod = "stop")
    public SparkSession sparkSession(
            @Value("${spring.mongodb.uri}") String mongoUri) {

        return SparkSession.builder()
                .appName("TransportePeru-Analitica")
                .master("local[2]")
                .config("spark.driver.extraJavaOptions", "--add-modules=jdk.naming")
                .config("spark.ui.enabled", "false")
                .config("spark.sql.shuffle.partitions", "2")
                .config("spark.mongodb.read.connection.uri", mongoUri)
                .config("spark.mongodb.write.connection.uri", mongoUri)
                .getOrCreate();
    }
}
