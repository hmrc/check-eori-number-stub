import play.core.PlayVersion.current
import sbt.*

object AppDependencies {

  val bootstrapVersion = "10.10.0"
  val playVersion      = 30

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"        %% s"bootstrap-backend-play-$playVersion" % bootstrapVersion exclude("org.apache.commons", "commons-lang3"),
    "at.yawk.lz4"        % "lz4-java"                              % "1.16.0",
    "org.mozilla"        % "rhino"                                 % "1.9.3",
    "ch.qos.logback"     % "logback-core"                          % "1.6.8",
    "ch.qos.logback"     % "logback-classic"                       % "1.6.8",
    "org.apache.commons" % "commons-lang3"                         % "3.22.0",
    "uk.gov.hmrc"        %% "stub-data-generator"                  % "1.6.0",
    "io.chrisdavenport"  %% "cats-scalacheck"                      % "0.5.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"            %% s"bootstrap-test-play-$playVersion" % bootstrapVersion,
    "org.playframework"      %% "play-test"                         % current,
    "org.scalatestplus.play" %% "scalatestplus-play"                % "7.0.2"
  ).map(_ % Test)
}
