package com.spiceJet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.Locale;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpiceJetCalendarAutomation {

	public static void main(String[] args) {

		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--disable-notifications");
		chromeoptions.addArguments("--start-maximized");

		// Create a HashMap to manage content settings
		HashMap<String, Object> contentSettings = new HashMap<String, Object>();
		contentSettings.put("geolocation", 2); // '2' blocks the geolocation pop-up

		// Create another HashMap to define the "prefs" experimental option
		HashMap<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.default_content_setting_values", contentSettings);

		// Add the preferences to ChromeOptions
		chromeoptions.setExperimentalOption("prefs", prefs);

		WebDriver wd = new ChromeDriver(chromeoptions);

		wd.get("https://www.spicejet.com/");
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

		By FromLocator = By.xpath("//div[text()=\"From\"]/following-sibling::div/input");
		// The div which has text "From", has a sibling with input. Hence we are using
		// following sibling.
		WebElement FromCity = wait.until(ExpectedConditions.visibilityOfElementLocated(FromLocator));
		FromCity.sendKeys("Ahm");

		By ToLocator = By.xpath("//div[text()=\"To\"]/following-sibling::div/input");
		WebElement ToCity = wait.until(ExpectedConditions.visibilityOfElementLocated(ToLocator));
		ToCity.sendKeys("Chan");

		By calendarPickerLocator = By.xpath("//div[@data-testid=\"undefined-calendar-picker\"]");
		WebElement Calendar = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));

		By nexMonthLocator = By.xpath(".//*[local-name()=\"svg\" and @data-testid=\"svg-img\"]");// We are adding '.' in
																									// front of xpath,
																									// because we need
																									// to chaining of
																									// element.
		// svg tag cannot be searched in a regular way. Hence we will use local-name()
		// method. *[local-name()=\"svg\" will give us all the svg elements on the page.

		WebElement NextButton = Calendar.findElement(nexMonthLocator);// We will find the svg element in the calendar
																		// webelement.
		NextButton.click();

		LocalDate localdate = LocalDate.now();// This gives the current system date. We want to select a date which is x
												// months from now, so we will use this as we cant hardcode this.
		
		localdate=localdate.plusMonths(2);//We want a date 2 month from now. So if we are in august we will get October.
		String month=localdate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year=localdate.getYear();
		
		By monthCalendarLocator=By.xpath("//div[@data-testid=\"undefined-month-"+month+"-"+year+"\"]");//In our attribute Month and year is mentioned, we are getting the same from a 
		WebElement monthCalendar=wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));
		
		By DepartureDateLocator = By.xpath(".//div[text()=\"19\"]");/* Adding '.' in fron as we will do chaining. */
		WebElement departureDate=monthCalendar.findElement(DepartureDateLocator);
		departureDate.click();
	}
}
