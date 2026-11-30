name := "user-profile-service"
version := "0.1.0-SNAPSHOT"
scalaVersion := "2.13.14"

libraryDependencies ++= Seq(
"javax.servlet" % "javax.servlet-api" % "4.0.1" % "provided",
"org.eclipse.jetty" % "jetty-server" % "9.4.44.v20210927",
"org.eclipse.jetty" % "jetty-servlet" % "9.4.44.v20210927",
"org.apache.commons" % "commons-text" % "1.10.0",
"org.owasp.encoder" % "encoder" % "1.2.3"
)