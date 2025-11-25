package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {".\\src\\test\\resources\\features"},  glue={"stepDefinition","hook"},
tags="@Feildlevel or  @Sanity or @LoginFeature or @wishList or @Regression", 
plugin= {"pretty","html:target/htmlreport.html"}
)
public class TestRun extends AbstractTestNGCucumberTests{

}
