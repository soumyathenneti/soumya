package com.omrbranch.report;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting extends BaseClass {
	public static void generateJVMReport(String jsonfileReport) throws FileNotFoundException, IOException {

		// 1. create the configuration object
		Configuration configuration = new Configuration(
				new File(getProjectPath() + getProperyFileValue("jvmFilePath")), "Omr Branch API Project");

		// 2.design purpose
		configuration.addClassifications("Browser Name", "Chrome");
		configuration.addClassifications("Browser Version", "144");
		configuration.addClassifications("OS", "IOS");
		configuration.addClassifications("Testing", "Reg");
		configuration.addClassifications("Author ", "Soumya");

//3.Read Results from the json file report 
		List<String> jsonFiles = new ArrayList<>();
		jsonFiles.add(jsonfileReport);

		ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);

//4 Buid JVM Report 
		builder.generateReports();

	}
}
