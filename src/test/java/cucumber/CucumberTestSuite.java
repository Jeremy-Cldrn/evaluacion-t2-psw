package cucumber;


import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite                              //Suite de JUnit 5
@IncludeEngines("cucumber")         //La ejecuta el motor de Cucumber
@SelectPackages("features")    //Lee src/test/resource/features
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "cucumber.stepDefs") //Paquete de los pasos
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-report.html"      //Consola + reporte HTML

)
public class CucumberTestSuite {

}
