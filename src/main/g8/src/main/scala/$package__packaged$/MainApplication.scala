package $package$

import \$package\$.config.AppConfig
import com.typesafe.scalalogging.LazyLogging

/**
 * Main application entry point
 * 
 * This is a Scala 3 application template with:
 * - Type-safe configuration using PureConfig
 * - Structured logging with Logback
 * - Example integrations ready to use
 * 
 * To run: sbt run
 * To test: sbt test
 * To build: sbt assembly
 */
object MainApplication extends LazyLogging:
    
    def main(args: Array[String]): Unit =
        logger.info("Starting application...")
        
        // Load configuration
        val config = AppConfig.load()
        logger.info(s"Loaded configuration for: \${config.name} v\${config.version}")
        logger.info(s"Server will run on \${config.server.host}:\${config.server.port}")
        
        // Log configuration summary
        logConfigSummary(config)
        
        // Your application logic goes here
        println("Hello, World!")
        println(s"Welcome to \${config.name}!")
        
        logger.info("Application started successfully")
        
        // TODO: Start your services here
        // - HTTP server (using http4s)
        // - Kafka streams
        // - Background jobs
        // - Metrics endpoint
        
    private def logConfigSummary(config: AppConfig): Unit =
        logger.debug("Configuration Summary:")
        logger.debug(s"  Kafka Bootstrap Servers: \${config.kafka.bootstrapServers}")
        logger.debug(s"  Kafka Application ID: \${config.kafka.applicationId}")
        logger.debug(s"  AWS Region: \${config.aws.region}")
        logger.debug(s"  Metrics Enabled: \${config.metrics.enabled}")
        if config.metrics.enabled then
            logger.debug(s"  Prometheus Port: \${config.metrics.prometheus.port}")

