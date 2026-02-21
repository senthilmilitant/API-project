package com.omrbranch.runner;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.report.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

/**
 * =============================================================== Class Name :
 * TestRunnerClass Project : OMR Branch API Automation Framework
 *
 * Purpose: - Executes Cucumber scenarios based on tags - Generates JSON report
 * - Triggers JVM report generation after execution
 *
 * Author : Velmurugan
 * ===============================================================
 */
@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources",
		glue = "com.omrbranch.stepdefinition",
		tags = "@Login or @Address or @Profile or  @Favourites or @Remove or @SearchCreateOrder or @CategoryCreateOrder",
		//tags = "@Remove",
		snippets = SnippetType.CAMELCASE,
		dryRun = false, 
		monochrome = false, 
		publish = true, 
		stepNotifications = true, 
		plugin = {"pretty", "json:target/Output.json" }
)
public class TestRunnerClass extends BaseClass {

	/** Logger for Runner-level logging */
	private static final Logger logger = LogManager.getLogger(TestRunnerClass.class);

	/**
	 * Generates JVM report after all scenarios execution.
	 */
	@AfterClass
	public static void afterClass() throws FileNotFoundException, IOException {

		logger.info("Cucumber execution completed. Generating JVM report...");

		// jsonpath is read from Config.properties → target/Output.json
		String jsonReportPath = getProjectPath() + "/" + getProperty("jsonpath");

		Reporting.generateJVMReport(jsonReportPath);

		logger.info("JVM report generated suctgcessfully at: {}", jsonReportPath);
	}
}



