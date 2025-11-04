package engine;

import assets.Fonts;
import assets.Images;
import dev.pikostudios.muzzle.bridge.*;
import utils.Dimensions;
import utils.TaskQueue;
import utils.muzzle.SceneManager;

public class Engine
{
	public static TaskQueue taskQueue;
	
	private static double elapsedTime;
	
	private Engine()
	{
	}
		
	public static void init(Applet applet)
	{
		taskQueue = new TaskQueue();
	}
	
	public static void update(Applet applet, SceneManager manager)
	{
		taskQueue.runTasks();
		elapsedTime += applet.getDeltaTime();
	}
	
	public static void render(Applet applet)
	{
		Images.muzzleLogo.drawScaled(applet, applet.getWidth() * 0.35f, applet.getHeight() * 0.3f, (float)Math.abs(Math.sin(elapsedTime)*5), Tint.GRAY);
		Images.muzzleLogo.drawRotated(applet, applet.getWidth() * 0.35f, applet.getHeight() * 0.3f, (float)elapsedTime * 130, Tint.WHITE);
		
		Text.draw(applet, "Hello, World from Muzzle Project Template!", applet.getWidth() * 0.4f, applet.getHeight() * 0.5f, 24.f, Fonts.jersey10, Tint.WHITE);
	}
}