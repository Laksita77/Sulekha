////package pages;
////
////import org.openqa.selenium.*;
////import org.openqa.selenium.interactions.Actions;
////import org.openqa.selenium.support.FindBy;
////import org.openqa.selenium.support.PageFactory;
////import org.openqa.selenium.support.ui.ExpectedConditions;
////import org.openqa.selenium.support.ui.WebDriverWait;
////
////import java.time.Duration;
////import java.util.ArrayList;
////import java.util.List;
////
////public class HomePage {
////    WebDriver driver;
////    Actions action;
////    WebDriverWait wait;
////
////    @FindBy(xpath = "//input[@placeholder='Search for a city...']")
////    private WebElement locInput;
////
////    @FindBy(xpath = "//input[@placeholder='Find your service']")
////    private WebElement searchBar;
////
////    By suggestionBox = By.xpath("//li[contains(., 'Chennai')]");
////    private final By items = By.xpath("//li[contains(., 'Car Transport')] | //div[contains(@class, 'results')]//div[contains(text(), 'Car Transport')]");
////    private final By ser = By.xpath("//div[@class='flex flex-col space-y-1.5 md:space-y-2 w-2/3']");
////    private JavascriptExecutor js;
////    By genericGym = By.xpath("//*[self::li or self::div][contains(text(), 'Gyms for Men')]");
////    By enBtnPath = By.xpath("(//div[@class='button primary medium'])[1]");
////
//////    @FindBy(id = "sortByBtn")
//////    private WebElement sortBtn;
////
////    @FindBy(xpath = "//li[contains(text(),'Reviews')]")
////    private WebElement reviews;
////
////
////
////    public HomePage(WebDriver driver){
////        this.driver = driver;
////        PageFactory.initElements(driver, this);
////        this.action = new Actions(driver);
////        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////        this.js = (JavascriptExecutor) driver;
////    }
////
////    public String setLocation(String location){
////        if(location.equals("Chen")){
////            By suggestionBox = By.xpath("//li[contains(., 'Chennai')]");
////            locInput.click();
////            locInput.clear();
////            locInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
////
////            locInput.sendKeys(location);
////
////            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
////            WebElement finalChoice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionBox));
////
////            action.moveToElement(finalChoice).click().perform();
////        }
////        else{
////            By suggestionBox = By.xpath("//li[contains(., 'Hyderabad')]");
////            locInput.click();
////            locInput.clear();
////            locInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
////
////            locInput.sendKeys(location);
////
////            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////
////            WebElement finalChoice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionBox));
////
////            action.moveToElement(finalChoice).click().perform();
////        }
//////        System.out.println(locInput.getText());
////        return locInput.getAttribute("value");
////    }
////
////
////    public String search(String input) throws InterruptedException {
////        String ans;
////        if(input.equals("Car Transport")){
////            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
////            searchBar.click();
////            searchBar.clear();
////            searchBar.sendKeys("Car Transport");
////
////            ans = searchBar.getAttribute("value");
////
////            WebElement cws = wait.until(ExpectedConditions.visibilityOfElementLocated(items));
////
////            action.moveToElement(cws).click().perform();
////
////        }
////        else{
////            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
////            searchBar.click();
////            searchBar.clear();
////            searchBar.sendKeys("Gyms");
////
////            ans = searchBar.getAttribute("value");
//////            searchBar.sendKeys("Gyms");
////            Thread.sleep(1500);
////
////            WebElement choice = wait.until(ExpectedConditions.visibilityOfElementLocated(genericGym));
////            action.moveToElement(choice).click().perform();
////
////        }
////        Thread.sleep(300);
////        return ans;
////    }
////
////    public void sort(String metric) throws InterruptedException {
////
////
////        if(metric.equals("Reviews")){
////            By sort = By.id("sortByBtn");
////            WebElement sortBtn = driver.findElement(sort);
////            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", sortBtn);
////            js.executeScript("arguments[0].click();", sortBtn);
////
////            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", reviews);
////
////            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'Reviews')]")));
////            js.executeScript("arguments[0].click();", reviews);
////
////            Thread.sleep(2000);
////        }
////        else{
////            By sort = By.id("sort-btn");
////            WebElement sortBtn = wait.until(ExpectedConditions.elementToBeClickable(sort));
////
////            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", sortBtn);
////
////            Thread.sleep(500);
////            sortBtn.click();
////
////            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////            WebElement sortByScore = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='sort1']")));
////            js.executeScript("arguments[0].click()",sortByScore);
////
////
////            WebElement enBtn = wait.until(ExpectedConditions.presenceOfElementLocated(enBtnPath));
////            js.executeScript("arguments[0].scrollIntoView({block : 'center'});", enBtn);
////
////            wait.until(ExpectedConditions.elementToBeClickable(enBtnPath));
////
////            js.executeScript("arguments[0].click()", enBtn);
////            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[@class='sk-flex']")));
////
////            Thread.sleep(2000);
////        }
////
////    }
////
////    public boolean print_results(){
//////        By phPath = By.xpath("//div[contains(@class, 'items-center') and contains(@class, 'space-x-1')]");
////
////        wait.until(ExpectedConditions.presenceOfElementLocated(ser));
////        List<WebElement> services = driver.findElements(ser);
////
////        List<String> trasp_ser = new ArrayList<>();
////        List<String> adds = new ArrayList<>();
////
////        for(WebElement service : services){
////            String name = service.findElement(By.tagName("h3")).getText();
////            String address = service.findElement(By.tagName("address")).getText();
////
////            String rating = service.findElement(By.xpath(".//span[@class='font-bold h-5 leading-5 text-gray-800 text-lg']")).getText();
////            String nor = service.findElement(By.xpath(".//a[contains(text(), 'Reviews')]")).getText();
////
////            String temp = "";
////
////            for(int i=1;i<nor.length();i++){
////                char c = nor.charAt(i);
////                if(trasp_ser.size()==5 || !Character.isDigit(c)){
////                    break;
////                }
////                temp += c;
////            }
////
////            if(Double.parseDouble(rating)>4 && Integer.parseInt(temp)>20){
////                trasp_ser.add(name);
////                adds.add(address);
////            }
////        }
////
////        for(int i=0;i<5;i++){
////            System.out.print("Name: "+trasp_ser.get(i)+", ");
////            System.out.println("Address: "+adds.get(i));
////        }
////
//////        driver.navigate().to("https://www.sulekha.com/");
////
////        if(trasp_ser.size()==5 && adds.size()==5){
////            return true;
////        }
////
////        return false;
////    }
////
////
////}
////
////
////
//
//
//package pages;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import utils.Log;                                      // <-- add
//import org.apache.logging.log4j.Logger;
//
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class HomePage {
//    private static final Logger logger = Log.get(HomePage.class);  // <-- add
//
//    WebDriver driver;
//    Actions action;
//    WebDriverWait wait;
//
//    @FindBy(xpath = "//input[@placeholder='Search for a city...']")
//    private WebElement locInput;
//
//    @FindBy(xpath = "//input[@placeholder='Find your service']")
//    private WebElement searchBar;
//
//    By suggestionBox = By.xpath("//li[contains(., 'Chennai')]");
//    private final By items = By.xpath("//li[contains(., 'Car Transport')] | //div[contains(@class, 'results')]//div[contains(text(), 'Car Transport')]");
//    private final By ser = By.xpath("//div[@class='flex flex-col space-y-1.5 md:space-y-2 w-2/3']");
//    private JavascriptExecutor js;
//    By genericGym = By.xpath("//*[self::li or self::div][contains(text(), 'Gyms for Men')]");
//    By enBtnPath = By.xpath("(//div[@class='button primary medium'])[1]");
//
//    @FindBy(xpath = "//li[contains(text(),'Reviews')]")
//    private WebElement reviews;
//
//    public HomePage(WebDriver driver){
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//        this.action = new Actions(driver);
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        this.js = (JavascriptExecutor) driver;
//        logger.info("HomePage initialized");
//    }
//
//    public String setLocation(String location){
//        logger.info("Setting location: {}", location);
//        if(location.equals("Chen")){
//            By suggestionBox = By.xpath("//li[contains(., 'Chennai')]");
//            locInput.click();
//            locInput.clear();
//            locInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
//            locInput.sendKeys(location);
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//            WebElement finalChoice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionBox));
//            action.moveToElement(finalChoice).click().perform();
//        } else {
//            By suggestionBox = By.xpath("//li[contains(., 'Hyderabad')]");
//            locInput.click();
//            locInput.clear();
//            locInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
//            locInput.sendKeys(location);
//            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//            WebElement finalChoice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionBox));
//            action.moveToElement(finalChoice).click().perform();
//        }
//        String val = locInput.getAttribute("value");
//        logger.info("Location set to (input value): {}", val);
//        return val;
//    }
//
//    public String search(String input) throws InterruptedException {
//        logger.info("Searching service: {}", input);
//        String ans;
//        if(input.equals("Car Transport")){
//            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
//            searchBar.click();
//            searchBar.clear();
//            searchBar.sendKeys("Car Transport");
//            ans = searchBar.getAttribute("value");
//            WebElement cws = wait.until(ExpectedConditions.visibilityOfElementLocated(items));
//            action.moveToElement(cws).click().perform();
//        } else {
//            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
//            searchBar.click();
//            searchBar.clear();
//            searchBar.sendKeys("Gyms");
//            ans = searchBar.getAttribute("value");
//            Thread.sleep(1500);
//            WebElement choice = wait.until(ExpectedConditions.visibilityOfElementLocated(genericGym));
//            action.moveToElement(choice).click().perform();
//        }
//        logger.info("Search box value: {}", ans);
//        Thread.sleep(300);
//        return ans;
//    }
//
//    public void sort(String metric) throws InterruptedException {
//        logger.info("Sorting results by: {}", metric);
//
//        if(metric.equals("Reviews")){
//            By sort = By.id("sortByBtn");
//            WebElement sortBtn = driver.findElement(sort);
//            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", sortBtn);
//            js.executeScript("arguments[0].click();", sortBtn);
//
//            js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", reviews);
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(text(),'Reviews')]")));
//            js.executeScript("arguments[0].click();", reviews);
//            Thread.sleep(2000);
//        } else {
//            By sort = By.id("sort-btn");
//            WebElement sortBtn = wait.until(ExpectedConditions.elementToBeClickable(sort));
//            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", sortBtn);
//            Thread.sleep(500);
//            sortBtn.click();
//
//            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//            WebElement sortByScore = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='sort1']")));
//            js.executeScript("arguments[0].click()",sortByScore);
//
//            WebElement enBtn = wait.until(ExpectedConditions.presenceOfElementLocated(enBtnPath));
//            js.executeScript("arguments[0].scrollIntoView({block : 'center'});", enBtn);
//            wait.until(ExpectedConditions.elementToBeClickable(enBtnPath));
//            js.executeScript("arguments[0].click()", enBtn);
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[@class='sk-flex']")));
//            Thread.sleep(2000);
//        }
//
//        logger.info("Sort applied: {}", metric);
//    }
//
//    public boolean print_results(){
//        wait.until(ExpectedConditions.presenceOfElementLocated(ser));
//        List<WebElement> services = driver.findElements(ser);
//
//        List<String> trasp_ser = new ArrayList<>();
//        List<String> adds = new ArrayList<>();
//
//        for(WebElement service : services){
//            String name = service.findElement(By.tagName("h3")).getText();
//            String address = service.findElement(By.tagName("address")).getText();
//            String rating = service.findElement(By.xpath(".//span[@class='font-bold h-5 leading-5 text-gray-800 text-lg']")).getText();
//            String nor = service.findElement(By.xpath(".//a[contains(text(), 'Reviews')]")).getText();
//
//            String temp = "";
//            for(int i=1;i<nor.length();i++){
//                char c = nor.charAt(i);
//                if(trasp_ser.size()==5 || !Character.isDigit(c)){
//                    break;
//                }
//                temp += c;
//            }
//
//            try {
//                if(Double.parseDouble(rating)>4 && Integer.parseInt(temp)>20){
//                    trasp_ser.add(name);
//                    adds.add(address);
//                }
//            } catch (NumberFormatException ignored) {}
//        }
//
//        for(int i=0;i<Math.min(5, Math.min(trasp_ser.size(), adds.size()));i++){
//            logger.info("Result {} -> Name: {}, Address: {}", i+1, trasp_ser.get(i), adds.get(i));
//            System.out.print("Name: "+trasp_ser.get(i)+", ");
//            System.out.println("Address: "+adds.get(i));
//        }
//
//        boolean ok = trasp_ser.size()>=5 && adds.size()>=5;
//        logger.info("Results captured OK (>=5): {}", ok);
//        return ok;
//    }
//}


package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.Log;
import org.apache.logging.log4j.Logger;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HomePage {

    private static final Logger logger = Log.get(HomePage.class);

    WebDriver driver;
    Actions action;
    WebDriverWait wait;
    private JavascriptExecutor js;

    @FindBy(xpath = "//input[@placeholder='Search for a city...']")
    private WebElement locInput;

    @FindBy(xpath = "//input[@placeholder='Find your service']")
    private WebElement searchBar;

    private final By items = By.xpath("//li[contains(., 'Car Transport')] | //div[contains(@class, 'results')]//div[contains(text(), 'Car Transport')]");
    private final By ser = By.xpath("//div[@class='flex flex-col space-y-1.5 md:space-y-2 w-2/3']");

    @FindBy(xpath = "//li[contains(text(),'Reviews')]")
    private WebElement reviews;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.action = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds", 10)));
        this.js = (JavascriptExecutor) driver;
        logger.info("HomePage initialized (explicitWait={}s)",ConfigReader.getInt("explicit.wait.seconds", 10));
    }

    // ✅ Generic setLocation
    public String setLocation(String location){
        logger.info("Setting location to: {}", location);
        By suggestionBox = By.xpath("//li[contains(., '" + location + "')]");
        locInput.click();
        locInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        locInput.sendKeys(location);

        WebElement finalChoice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionBox));
        action.moveToElement(finalChoice).click().perform();

        String value=locInput.getAttribute("value");
        logger.info("Location selected → input value now: {}", value);
        return value;
    }

    // ✅ Use input directly (no hardcode)
    public String search(String input) throws InterruptedException {
        logger.info("Searching for service: {}", input);

        wait.until(ExpectedConditions.elementToBeClickable(searchBar));
        searchBar.click();
        searchBar.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        searchBar.sendKeys(input);

        String ans = searchBar.getAttribute("value");
        logger.info("Service typed in search box: {}", ans);

        Thread.sleep(1200);

        // Try to click first relevant suggestion
        By suggestion = By.xpath("//*[self::li or self::div][contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), '" +
                input.toLowerCase() + "')]");
        WebElement choice = wait.until(ExpectedConditions.visibilityOfElementLocated(suggestion));
        action.moveToElement(choice).click().perform();
        logger.info("Clicked on a relevant suggestion for: {}", input);

        Thread.sleep(300);
        return ans;
    }

    public void sort(String metric) throws InterruptedException {
        logger.info("Sorting results by: {}", metric);

        if(metric.equalsIgnoreCase("Reviews")){
            By sort = By.id("sortByBtn");
            WebElement sortBtn = driver.findElement(sort);

            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", sortBtn);
            js.executeScript("arguments[0].click();", sortBtn);

            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", reviews);
            wait.until(ExpectedConditions.visibilityOf(reviews));
            js.executeScript("arguments[0].click();", reviews);

            Thread.sleep(1500);
            logger.info("Applied 'Reviews' sort successfully.");
        } else {
            By sort = By.id("sort-btn");
            WebElement sortBtn = wait.until(ExpectedConditions.elementToBeClickable(sort));

            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", sortBtn);
            sortBtn.click();

            WebElement sortByScore = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='sort1']")));
            js.executeScript("arguments[0].click()", sortByScore);

            By enBtnPath = By.xpath("(//div[@class='button primary medium'])[1]");
            WebElement enBtn = wait.until(ExpectedConditions.presenceOfElementLocated(enBtnPath));
            js.executeScript("arguments[0].click()", enBtn);

            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[@class='sk-flex']")));
            Thread.sleep(1500);
            logger.info("Applied 'Sulekha Score' sort successfully.");
        }
    }

    // ✅ Accept thresholds from Excel/steps
    public boolean print_results(double minRating, int minReviews){
        logger.info("Capturing results with rating > {} and reviews > {}", minRating, minReviews);

        wait.until(ExpectedConditions.presenceOfElementLocated(ser));
        List<WebElement> services = driver.findElements(ser);

        List<String> names = new ArrayList<>();
        List<String> adds = new ArrayList<>();

        for(WebElement service : services){
            String name = service.findElement(By.tagName("h3")).getText();
            String address = service.findElement(By.tagName("address")).getText();

            String ratingStr = service.findElement(By.xpath(".//span[@class='font-bold h-5 leading-5 text-gray-800 text-lg']")).getText();
            double rating = Double.parseDouble(ratingStr);

            String reviewsText = service.findElement(By.xpath(".//a[contains(text(), 'Reviews')]")).getText();
            String digits = reviewsText.replaceAll("[^0-9]", "");
            int reviewCount = digits.isEmpty() ? 0 : Integer.parseInt(digits);

            if(rating > minRating && reviewCount > minReviews){
                if(names.size() < 5){
                    names.add(name);
                    adds.add(address);
                }
            }
        }

        for(int i=0; i<names.size(); i++){
            logger.info("Result {} → Name: {}, Address: {}", i + 1, names.get(i), adds.get(i));

            System.out.print("Name: " + names.get(i) + ", ");
            System.out.println("Address: " + adds.get(i));
        }

        driver.navigate().to(ConfigReader.get("base.url"));
        logger.info("Navigated back to base url");

        return names.size() == 5 && adds.size() == 5;
    }
}