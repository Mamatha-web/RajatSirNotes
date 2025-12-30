package Section1;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class OpenNotepad {

	public static void main(String[] args) throws AWTException, InterruptedException {
		
		Robot r = new Robot();
		String notepad = "Notepad";
		r.keyPress(KeyEvent.VK_WINDOWS);
		r.keyRelease(KeyEvent.VK_WINDOWS);
		Thread.sleep(2000);
		char [] ch = notepad.toCharArray();
		
		for (char c : ch)
		{
			int keycode = KeyEvent.getExtendedKeyCodeForChar(c);
			r.keyPress(keycode);
			r.keyRelease(keycode);
			Thread.sleep(2000);
		}
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
        
		r.keyPress(KeyEvent.VK_H);
		r.keyRelease(KeyEvent.VK_H);
		
		r.keyPress(KeyEvent.VK_I);
		r.keyRelease(KeyEvent.VK_I);
	}

}
