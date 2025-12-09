package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverFactory;

import java.time.Duration;
import java.util.List;

import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertTrue;

public class ServineoTests {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.crearDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://front-fixer-stories.onrender.com/login");
    }

    @Test
    public void verificarEdicion() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement btnSaltar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Saltar Tutorial']"))
        );

        btnSaltar.click();

        // Campo email
        WebElement inputEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("email"))
        );
        inputEmail.sendKeys("carlitos.aurelio.la.ca@gmail.com");

// Campo password
        WebElement inputPassword = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        inputPassword.sendKeys("Abc123$$");

// Botón "Iniciar sesión"
        WebElement btnLogin = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Iniciar sesión']"))
        );
        btnLogin.click();


        WebElement avatar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div.menu-container")
                )
        );

        WebElement btnOfertas = driver.findElement(By.xpath("//button[text()='Ofertas de Trabajo']"));
        btnOfertas.click();

        WebElement btnMisOfertas = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Mis ofertas']")
                )
        );

        btnMisOfertas.click();

        WebElement btnVerOfertaPrimera = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[normalize-space(text())='Ver oferta']")
                )
        );
        btnVerOfertaPrimera.click();

        WebElement btnEditarOferta = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[normalize-space(text())='Editar oferta']")
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btnEditarOferta);


        WebElement inputDescripcion = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[normalize-space()='Descripción']/following::input[1]")
                )
        );
        assertTrue(inputDescripcion.isDisplayed());
        assertTrue(inputDescripcion.isEnabled());

        String readonly = inputDescripcion.getAttribute("readonly");
        assertTrue(readonly == null || readonly.isEmpty());

        // Categoría editable
        WebElement selectCategoria = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[normalize-space()='Categoria']/following::select[1]")
                )
        );
        assertTrue(selectCategoria.isDisplayed());
        assertTrue(selectCategoria.isEnabled());

        // Botones "Quitar" en imágenes
        List<WebElement> botonesQuitar = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//ul//li//button[normalize-space()='Quitar']")
                )
        );
        assertFalse(botonesQuitar.isEmpty());
        botonesQuitar.forEach(btn -> {
            assertTrue(btn.isDisplayed());
            assertTrue(btn.isEnabled());
        });

        // Botón "Cancelar"
        WebElement btnCancelar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[normalize-space()='Cancelar']")
                )
        );
        assertTrue(btnCancelar.isDisplayed());
        assertTrue(btnCancelar.isEnabled());

        // Botón "Guardar cambios"
        WebElement btnGuardarCambios = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[normalize-space()='Guardar cambios']")
                )
        );
        assertTrue(btnGuardarCambios.isDisplayed());
        assertTrue(btnGuardarCambios.isEnabled());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
