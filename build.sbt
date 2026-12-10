ThisBuild / version := "0.1.0"
ThisBuild / scalaVersion := "3.3.4"
ThisBuild / organization := "it.unibo.pps"

lazy val root = (project in file("."))
  .settings(
    name := "scaloons",
    scalacOptions ++= Seq(
      "-deprecation",
      "-feature",
      "-unchecked",
      "-Wunused:all"
    ),
    libraryDependencies ++= Seq(
      "org.scalatest" %% "scalatest" % "3.2.19" % Test,
      "it.unibo.tuprolog" % "solve-classic-jvm" % "2.0.3",
      "it.unibo.tuprolog" % "parser-theory-jvm" % "2.0.3"
    ),
    assembly / assemblyJarName := "scaloons-heroes.jar",
    ThisBuild / assemblyMergeStrategy := {
      case PathList("META-INF", "MANIFEST.MF") => MergeStrategy.discard
      case PathList("META-INF", xs @ _*) if xs.lastOption.exists(s => s.endsWith(".SF") || s.endsWith(".DSA") || s.endsWith(".RSA")) =>
        MergeStrategy.discard
      case PathList("META-INF", "versions", _*) => MergeStrategy.first
      case "module-info.class" => MergeStrategy.discard
      case x if x.endsWith(".kotlin_module") => MergeStrategy.first
      case x =>
        val oldStrategy = (ThisBuild / assemblyMergeStrategy).value
        oldStrategy(x)
    }
  )
