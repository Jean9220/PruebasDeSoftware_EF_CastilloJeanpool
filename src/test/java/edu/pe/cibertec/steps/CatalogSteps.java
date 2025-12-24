package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static CatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("el usuario inicia sesion con credenciales correctas")
    public void elUsuarioInicioSesionConCreedencialesCorrectas(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        boolean loginExitoso = homePage.isHomePageDisplayed();

        Assertions.assertTrue(loginExitoso,"ERROR: no se pudo hacer login");

    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion(){
        homePage.isHomePageDisplayed();
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo(){
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: El usuario no está en el catálogo"
        );
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos(){
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo navegar al catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String producto){
        catalogPage.searchProduct(producto);
    }


    @When("filtra productos por la categoria {string}")
    public void filtraProductosPorLaCategoria(String categoria){catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerUnaListaDeProductosDisponibles(){
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se muestra la lista de productos"
        );
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String producto){
        Assertions.assertTrue(
                catalogPage.areProductsContaining(producto),
                "ERROR: No se encontraron productos con: " + producto
        );
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria){
        Assertions.assertTrue(
                catalogPage.areProductsFromCategory(categoria),
                "ERROR: No se muestran productos de la categoria " + categoria
        );
    }
}
