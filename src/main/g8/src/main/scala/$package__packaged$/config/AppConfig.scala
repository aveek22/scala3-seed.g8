package $package$.config

import pureconfig._
import pureconfig.generic.derivation.default._

/**
 * Application configuration case classes
 * 
 * These case classes are automatically populated from application.conf
 * using PureConfig library.
 * 
 * Example usage:
 * {{{
 *   import pureconfig.ConfigSource
 *   
 *   val config = ConfigSource.default.loadOrThrow[AppConfig]
 *   println(s"Server running on \${config.server.host}:\${config.server.port}")
 * }}}
 */
case class AppConfig(
    name: String,
    version: String,
    server: ServerConfig,
    kafka: KafkaConfig,
    aws: AwsConfig,
    logging: LoggingConfig,
    metrics: MetricsConfig
) derives ConfigReader

case class ServerConfig(
    host: String,
    port: Int
) derives ConfigReader

case class KafkaConfig(
    bootstrapServers: String,
    applicationId: String,
    consumer: KafkaConsumerConfig,
    producer: KafkaProducerConfig,
    streams: KafkaStreamsConfig
) derives ConfigReader

case class KafkaConsumerConfig(
    groupId: String,
    autoOffsetReset: String,
    enableAutoCommit: Boolean
) derives ConfigReader

case class KafkaProducerConfig(
    acks: String,
    retries: Int,
    maxInFlightRequests: Int
) derives ConfigReader

case class KafkaStreamsConfig(
    processingGuarantee: String,
    numStreamThreads: Int
) derives ConfigReader

case class AwsConfig(
    region: String,
    useImds: Boolean
) derives ConfigReader

case class LoggingConfig(
    level: String,
    jsonFormat: Boolean
) derives ConfigReader

case class MetricsConfig(
    enabled: Boolean,
    prometheus: PrometheusConfig
) derives ConfigReader

case class PrometheusConfig(
    port: Int
) derives ConfigReader

/**
 * Configuration loader utility
 */
object AppConfig:
    import pureconfig.ConfigSource
    
    /**
     * Load configuration from application.conf
     * 
     * @return AppConfig instance or throws exception if configuration is invalid
     */
    def load(): AppConfig =
        ConfigSource.default.at("app").loadOrThrow[AppConfig]
    
    /**
     * Load configuration with fallback for missing values
     * 
     * @return Either with error description or valid AppConfig
     */
    def loadSafe(): Either[pureconfig.error.ConfigReaderFailures, AppConfig] =
        ConfigSource.default.at("app").load[AppConfig]
