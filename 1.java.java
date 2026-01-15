package mtest;
import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Java1test {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\mvm20\\OneDrive\\Desktop\\chromedriver.exe");
		WebDriver jtest=new ChromeDriver();
		try {
			WebDriverWait wait=new WebDriverWait(jtest, Duration.ofSeconds(15));
		jtest.get("https://ms.sosial.gov.az/");
		jtest.manage().window().maximize();
		jtest.findElement(By.id("navbarDropdownMenuLink2")).click();
		Thread.sleep(Duration.ofSeconds(5));
		WebElement regionInput= jtest.findElement(By.name("region"));
		Select regionOptions= new Select(regionInput);
		regionOptions.selectByValue("Abşeron rayonu");
		WebElement project= wait.until(ExpectedConditions.elementToBeClickable(By.name("project")));
		Select se = new Select(project);
		se.selectByValue("Abşeron rayonu - Yeni yaşayış kompleksi");
		Thread.sleep(Duration.ofSeconds(15));
		Select se1 = new Select(jtest.findElement(By.name("apartment")));
		se1.selectByValue("Bina-25");
		Select se2 = new Select(jtest.findElement(By.name("apartment")));
		se2.selectByValue("Bina-25");
		Select se3 = new Select(jtest.findElement(By.name("floorcount")));
		se3.selectByValue("1");
		Select se4 = new Select(jtest.findElement(By.name("roomcount")));
		se4.selectByValue("3");
		Select se5 = new Select(jtest.findElement(By.name("area")));
		se5.selectByValue("68.1");
		Select se6 = new Select(jtest.findElement(By.name("flatstatus")));
		se6.selectByValue("booked");
		WebElement se7= jtest.findElement(By.name("min_price"));
		se7.sendKeys("10000");
		WebElement se8= jtest.findElement(By.name("max_price"));
		se8.sendKeys("100000");
		WebElement se9= jtest.findElement(By.xpath("//button[@class, 'search-button btn-3']"));
		se9.click();
		}
		catch(NoSuchElementException e){
			System.out.println(e);	
		}	
	}
}