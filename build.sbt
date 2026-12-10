name := "compilertoolkit-scala"
version := "0.1"
scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-unchecked",
  "-language:strictEquality",
  "-Wunused:all",
  "-Wvalue-discard",
  "-Wnonunit-statement",
  "-Yexplicit-nulls",
  "-Wsafe-init"
) ++ Option.when(sys.env.contains("CI"))("-Werror")

libraryDependencies ++= Seq(
  "com.monovore"  %% "decline"       % "2.6.2",
  "org.typelevel" %% "cats-parse"    % "1.1.0",
  "org.json4s"    %% "json4s-native" % "4.1.0-M8",
  "org.scalameta" %% "munit"         % "1.3.1" % Test
)

enablePlugins(JavaAppPackaging)
