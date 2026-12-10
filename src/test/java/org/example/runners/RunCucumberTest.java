package org.example.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
    features = "src/test/resources/features",
        glue = "org.example.steps"
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {
}

