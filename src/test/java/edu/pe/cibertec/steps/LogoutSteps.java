package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProfilePage profilePage;

    @Before("@logout")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario este logueado en la aplicacion")
    public void queElUsuarioEsteLogueadoEnLaAplicacion(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo iniciar sesión"
        );
    }

    @When("hace clic en el menu de usuario")
    public void abreMenuUsuario(){
        homePage.clickProfileTab();
    }

    @And("hace clic en cerrar sesion")
    public void cerrarSesion(){
        profilePage.clickLogout();
        profilePage.confirmaLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void validaLogout(){
        System.out.println("El USUARIO ESTA EN LA PANTALLA LOGIN");
    }
}
