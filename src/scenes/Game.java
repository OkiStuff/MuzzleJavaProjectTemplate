package scenes;

import assets.Fonts;
import dev.pikostudios.muzzle.bridge.*;
import engine.*;
import utils.muzzle.Scene;
import utils.muzzle.SceneManager;

public class Game extends Scene
{
	// Purely for tech demo, please remove and use debug mode and renderdoc for more accurate FPS readings:
	private double totalDeltaTime;
	private long frames;
	
	public Game(int id)
	{
		super(id);
	}

	@Override
	public void init(Applet applet, SceneManager manager)
	{
	}
	
	@Override
	public void update(Applet applet, SceneManager manager)
	{
		Engine.update(applet, manager);

		// Purely for tech demo, please remove and use debug mode and renderdoc for more accurate FPS readings:
		totalDeltaTime += applet.getDeltaTime();
		frames++;

		// Purely for tech demo, please remove and use debug mode and renderdoc for more accurate FPS readings:
		if (Math.abs(Double.MAX_VALUE - totalDeltaTime) <= 1.5f)
		{
			totalDeltaTime = 0d;
		}

		// Purely for tech demo, please remove and use debug mode and renderdoc for more accurate FPS readings:
		if (Math.abs(Integer.MAX_VALUE - frames) <= 1)
		{
			frames = 1;
		}
	}

	@Override
	public void render(Applet applet, SceneManager manager)
	{
		Drawing.clearScreen(Tint.BLACK);
		
		// Purely for tech demo, please remove and use debug mode and renderdoc for more accurate FPS readings:
		Text.draw(applet, "FPS: " + (int)(1 / (totalDeltaTime / frames)), 5, 20, 24.f, Fonts.jersey10, Tint.WHITE);
		
        Engine.render(applet);
	}
}