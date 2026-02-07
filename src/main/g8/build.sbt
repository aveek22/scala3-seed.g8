ThisBuild / version           := "0.1.0"
ThisBuild / scalaVersion      := "3.8.1"
ThisBuild / versionScheme     := Some("early-semver")
ThisBuild / organization      := "com.github"
ThisBuild / semanticdbEnabled := true
ThisBuild / semanticdbVersion := scalafixSemanticdb.revision
ThisBuild / scalacOptions += "-Wunused:imports"

// Comment out the libraries that you don't need, and add the ones you do need. 
// You can find the latest versions on https://mvnrepository.com/ or https://search.maven.org/
val kafka          = "4.0.0"
val confluentKafka = "8.0.2"
val prometheus     = "0.16.0"
val logback        = "1.5.27"
val logbackEncoder = "9.0"
val pureconfig     = "0.17.10"
val jsoniterScala  = "2.38.8"
val scalaLogging   = "3.9.6"
val mockito        = "3.2.10.0"
val awsSdk         = "2.41.20"
val scalatest      = "3.2.19"
val testContainers = "0.44.1"
val scalamock      = "7.5.5"
val http4s         = "0.23.33"
val http4sBlaze    = "0.23.17"

val applicationDependencies = Seq(
    "org.apache.kafka"                       % "kafka-streams"            % kafka,
    "ch.qos.logback"                         % "logback-classic"          % logback,
    "com.github.pureconfig"                 %% "pureconfig-core"          % pureconfig,
    "com.typesafe.scala-logging"            %% "scala-logging"            % scalaLogging,
    "net.logstash.logback"                   % "logstash-logback-encoder" % logbackEncoder,
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-core"      % jsoniterScala,
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-macros" % jsoniterScala % "compile-internal, test",
    "io.prometheus"          % "simpleclient"             % prometheus,
    "io.prometheus"          % "simpleclient_httpserver"  % prometheus,
    "io.prometheus"          % "simpleclient_hotspot"     % prometheus,
    "software.amazon.awssdk" % "imds"                     % awsSdk,
    "software.amazon.awssdk" % "apache-client"            % awsSdk,
    "io.confluent"           % "kafka-streams-avro-serde" % confluentKafka,
    "org.http4s"            %% "http4s-dsl"               % http4s,
    "org.http4s"            %% "http4s-blaze-server"      % http4sBlaze,
    "org.http4s"            %% "http4s-circe"             % http4s,
    "org.scalatest"         %% "scalatest"                % scalatest % "test",
    "org.apache.kafka"       % "kafka-streams-test-utils" % kafka     % "test",
    "org.scalamock"         %% "scalamock"                % scalamock % "test"
)

val integrationTestDependencies = Seq(
    "com.dimafeng" %% "testcontainers-scala-scalatest" % testContainers % "test",
    "com.dimafeng" %% "testcontainers-scala-kafka"     % testContainers % "test",
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-macros" % jsoniterScala  % "test",
    "org.scalamock"                         %% "scalamock"             % scalamock      % "test",
    "io.confluent"                           % "kafka-avro-serializer" % confluentKafka % "test"
)

lazy val root = (project in file("."))
    .settings(
        name                       := $name$,
        assembly / mainClass       := Some("com.github.MainApplication"),
        assembly / assemblyJarName := $name$.value + "-assembly.jar",
        publish / skip             := true,
        libraryDependencies ++= applicationDependencies
    )

lazy val integration = (project in file("it"))
    .settings(
        name           := $name$ + "-it",
        publish / skip := true,
        libraryDependencies ++= integrationTestDependencies
    )
    .dependsOn(root % "test->test;compile->compile")

ThisBuild / assemblyMergeStrategy := {
    case PathList("META-INF", "services", "org.slf4j.spi.SLF4JServiceProvider") =>
        MergeStrategy.concat
    // You might want to handle other META-INF files differently
    case PathList("META-INF", xs @ _*) => MergeStrategy.discard
    case "module-info.class"           => MergeStrategy.discard
    case "application.conf"            => MergeStrategy.concat
    case x                             =>
        val oldStrategy = (ThisBuild / assemblyMergeStrategy).value
        oldStrategy(x)
}
