package org.example;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Entry point for the Cucumber suite.
 * <p>
 * Cucumber configuration (glue, glue classes, features and plugins) lives in
 * {@code src/test/resources/junit-platform.properties}, so the JUnit Platform
 * applies it regardless of how the suite is launched (Maven, IDE, ...).
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class RunCucumberTest {
}
