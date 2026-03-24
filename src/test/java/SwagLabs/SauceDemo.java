package SwagLabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class SauceDemo {
WebDriver driver;
@Test(priority=1)
void OpenBrowser() {
	driver=new EdgeDriver();
}public SauceDemo() {
	// TODO Auto-generated constructor stub
}
@Test(priority=2)
void LaunchApp() {
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
}
@Test(priority=3)
void UserLogin() {
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
    driver.findElement(By.name("password")).sendKeys("secret_sauce");
    driver.findElement(By.name("login-button")).click();   
}
@Test(priority=4)
void AddtoCart() {
	driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
}

}
