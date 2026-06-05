package com.app.functional;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/com/app/functional", 
glue = "com.app.functional", 
monochrome = true, 
dryRun = false,
tags = "@POST")

public class Runner {

}
