package org.example;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class TestDemo {
   @Test
   public void test1() {
       //interface to open chrome
       WebDriver driver = new ChromeDriver();
       //navigate to url
       driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");
       //check on equals text
       //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       WebElement webform = driver.findElement(By.xpath("/html/body/main/div/div/div/h1"));
       Assert.assertEquals(webform.getText(), "Web form");
       //class in selenium to hold button
       WebElement input = driver.findElement(By.id("my-text-id"));
       //to enter data
       input.sendKeys("noura");
       WebElement password = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[2]/input"));
       password.sendKeys("123456");
       WebElement area = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea"));
       area.sendKeys("giza");
       WebElement disabled = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[4]/input"));
       Assert.assertFalse(disabled.isEnabled());
       WebElement dropdown = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[1]"));
       dropdown.click();
       WebElement element2 = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[1]/select/option[3]"));
       element2.click();
       WebElement details = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[2]"));
       details.click();
       //WebElement detailelement = driver.findElement(By.xpath("//*[@id=\"my-options\"]/option[5]"));
       details.sendKeys("Chicago");

    WebElement clickdisabled = driver.findElement(By.xpath("//*[@id=\"my-check-1\"]"));
      clickdisabled.click();
      WebElement clickenabled = driver.findElement(By.xpath("//*[@id=\"my-check-2\"]"));
      clickenabled.click();
      WebElement clickcircle = driver.findElement(By.id("my-radio-2"));
      clickcircle.click();

WebElement submit = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/button"));
submit.click();

   }
@Test
public void test2(){
    WebDriver driver =new ChromeDriver();

    driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");
    //impelicit wait is global
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    WebElement box = driver.findElement(By.id("adder"));
    box.click();
    //explicit wait for this button
    WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(15));

    WebElement box1 = wait1.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"box0\"]")));
     Assert.assertTrue(box.isDisplayed());

    WebElement newinput = driver.findElement(By.id("reveal"));
newinput.click();






   WebDriverWait wait2 = new WebDriverWait(driver,Duration.ofSeconds(15));

   WebElement newinput1 = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"revealed\"]")));
    Assert.assertTrue(newinput1.isDisplayed());
newinput1.click();
newinput1.sendKeys("noura");



}

;}
