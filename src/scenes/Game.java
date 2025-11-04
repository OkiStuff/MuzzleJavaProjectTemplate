package scenes;

import assets.Fonts;
import dev.pikostudios.muzzle.bridge.*;
import engine.*;
import utils.muzzle.Scene;
import utils.muzzle.SceneManager;

import java.util.Arrays;

public class Game extends Scene
{
	private static final int FPS_FRAMES = 512;
	private double[] deltaTimes;
	private double deltaTimeAverage;
	private int frames;
	
	public Game(int id)
	{
		super(id);
	}

	@Override
	public void init(Applet applet, SceneManager manager)
	{
		this.deltaTimes = new double[FPS_FRAMES];
	}
	
	@Override
	public void update(Applet applet, SceneManager manager)
	{
		Engine.update(applet, manager);

		this.deltaTimes[this.frames++] = applet.getDeltaTime();
		if (this.frames == FPS_FRAMES)
		{
			this.frames = 0;
		}
		
		this.deltaTimeAverage = Arrays.stream(this.deltaTimes).sum();
	}

	@Override
	public void render(Applet applet, SceneManager manager)
	{
		Drawing.clearScreen(Tint.BLACK);
		
		Text.draw(applet, "FPS: " + (int)(1 / (this.deltaTimeAverage / FPS_FRAMES)), 5, 20, 24.f, Fonts.jersey10, Tint.WHITE);
        Engine.render(applet);
	}
}