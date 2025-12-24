package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private HomePage homePage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;
    private LoginPage loginPage;


    @Before("@checkout")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After("@checkout")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("el usuario inicia sesion correctamente")
    public void elUsuarioInicioSesionCorrectamente(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        boolean loginExitoso = homePage.isHomePageDisplayed();

        Assertions.assertTrue(loginExitoso,"ERROR: no se pudo hacer login");

    }

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioConProductosEnCarrito(){
        homePage.clickProduct("Laptop HP Pavilion");
        productDetailPage.ClickAddToCart();
        productDetailPage.ClickReturnToCatalog();
        homePage.clickCartTab();

        Assertions.assertTrue(cartPage.isProductInCart("Laptop HP Pavilion"),
                "ERROR: El producto no está en el carrito");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void usuarioCarritoVacio(){

        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartEmpty(),
                "ERROR: El carrito no está vacío");
    }

    @When("procede al checkout")
    public void procedeAlCheckout(){
        checkoutPage.clickProceedCheckout();
        Assertions.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "ERROR: No se abrió Checkout");
    }

    @When("intenta proceder al checkout")
    public void intentaCheckout(){
        checkoutPage.isErrorMessageDisplayed();
    }

    @When("ingresa los datos de envio")
    public void ingresaDatosEnvio(){
        shippingPage.selectYape();
    }

    @When("no ingresa direccion de envio")
    public void noIngresaDireccion(){
        shippingPage.clearAddressField();
        shippingPage.selectYape();
        shippingPage.confirmPurchase();
    }

    @And("confirma la compra")
    public void confirmaCompra(){
        shippingPage.confirmPurchase();
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void validaCompraExitosa(){
        Assertions.assertTrue(
                shippingPage.isPurchaseSuccessMessageDisplayed(),
                "ERROR: No se mostró mensaje de compra exitosa o no está disponible 'Seguir comprando'"
        );
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void validaCarritoVacio(){
        Assertions.assertTrue(
                checkoutPage.isCartEmptyMessageDisplayed(),
                "ERROR: No se mostró mensaje de carrito vacío"
        );
    }

    @Then("deberia ver mensaje de direccion requerida")
    public void validaDireccionRequerida(){
        shippingPage.confirmPurchase();
        Assertions.assertTrue(
                shippingPage.isAddressRequiredMessageDisplayed(),
                "ERROR: No se mostró mensaje de dirección requerida"
        );
    }
}
