ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.7"

lazy val root = (project in file("."))
  .settings(
    name := "advent_of_code_2025",
    idePackagePrefix := Some("com.pgoellner")
  )

libraryDependencies += "com.lihaoyi" %% "os-lib" % "0.11.3"
libraryDependencies += "org.scalactic" %% "scalactic" % "3.2.19"
libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % "test"
