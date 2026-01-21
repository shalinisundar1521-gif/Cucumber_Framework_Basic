//
//package Report;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import com.aventstack.extentreports.reporter.configuration.Theme;
//
//public class ExtentReportManager {
//
//    private static ExtentReports extent;
//
//    public static ExtentReports getReporter() {
//
//        if (extent == null) {
//            // Report path
//            String reportPath = System.getProperty("user.dir") + "/target/ExtentReports/ExtentReport.html";
//
//            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
//            spark.config().setDocumentTitle("Automation Test Report");
//            spark.config().setReportName("Cucumber Selenium Execution Report");
//            spark.config().setTheme(Theme.DARK);
//
//            extent = new ExtentReports();
//            extent.attachReporter(spark);
//
//            // System info shown in report
//            extent.setSystemInfo("Project", "Amazon Automation");
//            extent.setSystemInfo("Tester", "Shalini");
//            extent.setSystemInfo("Browser", System.getProperty("browser", "Chrome"));
//            extent.setSystemInfo("OS", System.getProperty("os.name"));
//        }
//
//        return extent;
//    }
//}
