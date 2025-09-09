package IframeHandle;

import java.util.List;
import java.util.regex.Pattern;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleNestedFrame {
	public static void main(String [] args) {
		
		
		Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));
		
		Page page=browser.newPage();
		
		page.navigate("https://the-internet.herokuapp.com/nested_frames");
		
		List<Frame>totalFrame=page.frames();
		System.out.println("Total No of Frames: "+ totalFrame.size());
		
		String text=page.frame("frame-middle").locator("//div[@id='content']").textContent();
		System.out.println(text);
		
		
		//Switching from one frame to another 
		//page.frame("frame-bottom");
		
		page.frameByUrl("/frame_bottom");
		System.out.println("Switch to Frame bottom");
		
		page.frameByUrl(Pattern.compile(".*right.*"));
		System.out.println("Switch to Frame right");

		
		page.close();
		
		browser.close();
	}

}
