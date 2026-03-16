package com.slelecnium.project;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
public class M1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);


		Point position = driver.manage().window().getPosition();
		System.out.println(position.getX()+" "+position.getY());
		
	
		Dimension size = driver.manage().window().getSize();
		System.out.println(size.height + " " + size.width );
		
		
		driver.manage().window().setSize(new Dimension(50, 70));
		int x = -7;
		int y = -3;
		for(int i =0;i<=50;i++) {
			driver.manage().window().setSize(new Dimension(50, 70));

			driver.manage().window().setPosition(new Point(x,y));
			
			Thread.sleep(300);
			
			
		    System.out.println(driver.manage().window().getSize());

			x += 10;
			y += 10;
		}
		System.out.println(x);
		System.out.println(y);
		
		for(int i = 0; i<=50; i++) {
			driver.manage().window().setSize(new Dimension(50, 70));

			driver.manage().window().setPosition(new Point(x,y));
			Thread.sleep(300);
			
			
		    System.out.println(driver.manage().window().getSize());

			x -= 10;
			y -= 10;
		}
		
		driver.quit();
	}

}
