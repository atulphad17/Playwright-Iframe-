package IframeHandle;



import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Frame;
import java.util.List;

public class HandleIframeElement {
	
	public static void main(String [] args) {
		
		Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));
		
		Page page=browser.newPage();
		
		page.navigate("https://the-internet.herokuapp.com/iframe");
		
		
		//page.locator("//body[@id='tinymce']/p").textContent();
		
//		FrameLocator frame=page.frameLocator("//iframe[@title='Rich Text Area']");
//		String text=frame.locator("//body[@id='tiFrame']/p").textContent();
		
		List<Frame> totalFrames=page.frames();
		System.out.println("total no of frames: "+totalFrames.size());
		
		String text=page.frameLocator("//iframe[@title='Rich Text Area']").locator("//body[@id='tinymce']/p").textContent();
		System.out.println(text);
		
		page.getByText("Elemental Selenium").click();
		System.out.println(page.title()+" "+page.url());
		
		page.close();
		browser.close();
		
	
	}

}
