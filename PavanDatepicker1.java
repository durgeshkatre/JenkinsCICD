package Calendar;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PavanDatepicker1 {

	
	public static void main(String[] args) throws InterruptedException {
		
		String month = "July 2026";
	    String day = "27";
	    
	    WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://phptravels.net/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		
		driver.findElement(By.id("acknowledgeDemoWarning")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Stays']")).click();
		
		
				
		driver.findElement(By.xpath("//input[@name='checkin_date']")).click();
		
		
		while(true) 
		{
			
		String textmonth = driver.findElement(By.xpath("//div[@class='datepicker bg-white rounded-lg shadow-2xl border border-gray-200 p-3 transition-opacity duration-200 ease-out']//th[@class='switch text-center py-3 px-3 cursor-pointer hover:bg-blue-100 rounded-full transition-all duration-150 font-bold text-base text-gray-900'][normalize-space()='July 2026']")).getText();
		System.out.println(textmonth);
	
		if(textmonth.equals(month)) {
			break;
		}
		else {
			
			driver.findElement(By.xpath("//body/div[16]/div[2]/table[1]/thead[1]/tr[1]/th[3]//*[name()='svg']")).click();
			
			}
		}
		
		driver.findElement(By.xpath("//body[1]/div[16]/div[2]/table[1]/tbody[1]/tr/td//div[contains(text(),"+day+")]")).click();
		//driver.quit();
	}
}
