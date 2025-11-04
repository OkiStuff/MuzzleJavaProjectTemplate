package core;

import assets.*;
import dev.pikostudios.muzzle.bridge.Applet;
import dev.pikostudios.muzzle.bridge.Drawing;
import dev.pikostudios.muzzle.bridge.Text;
import dev.pikostudios.muzzle.bridge.Tint;
import engine.Engine;
import scenes.*;
import utils.muzzle.Application;
import utils.helpers.Debugger;

import java.awt.*;

public class Main extends Application
{
	private static final String APPLICATION_NAME = "Muzzle Project Template";
	private static final boolean ATTACH_RENDERDOC_ON_DEBUG = true;
	private static final boolean FORCE_WINDOWED = true;
	private static final boolean RELEASE_BUILD = false;
	
	static
	{
		if (Debugger.isDebuggerAttached() && ATTACH_RENDERDOC_ON_DEBUG)
		{
			try
			{
				System.loadLibrary("renderdoc");
				System.out.println("Renderdoc successfully hooked");
			}

			catch (UnsatisfiedLinkError _)
			{
				System.out.println("Could not find renderdoc library.");
			}
		}
	}

	public static final int GAME_ID = 0;
	
	public Main(String title, int width, int height, int flags)
	{
		super(title, width, height, flags);
	}
	
	private static void drawLoadingStage(Applet applet, String text)
	{
		Drawing.clearScreen(Tint.BLACK);

		Drawing.beginDrawing(applet);
			Text.draw(applet, text, applet.getWidth() * 0.421875f, applet.getHeight() * 0.5f, 42.f, Fonts.jersey10, Tint.WHITE);
		Drawing.endDrawing(applet);
	}
	
	private static void drawPostLoadingSplash(Applet applet)
	{
		// If you want a logo splash or something like that, can put in here.
	}
	
	public static void init(Applet applet)
	{
		Fonts.init(applet);
		
		drawLoadingStage(applet, "Loading Images");
		Images.init();
		
		drawLoadingStage(applet, "Compiling Shaders");
		Shaders.init();

		drawLoadingStage(applet, "Loading SFX");
		Sounds.init();

		drawLoadingStage(applet, "Loading Music");
		Musics.init();

		drawLoadingStage(applet, "Initializing Engine");
		Engine.init(applet);
		
		drawPostLoadingSplash(applet);
	}
	
	public static void cleanup()
	{
		Shaders.unload();
		Images.unload();
		Fonts.unload();
	}
	
	@Override
	protected void initScenes()
	{
		this.manager.addScene(new Game(GAME_ID));
	}

	public static void main(String[] args)
	{
		boolean isWindows = System.getProperty("os.name").startsWith("Windows");
		
		if (isWindows)
		{
			// Muzzle depends on a pthread and seh implementation and windows doesn't supply them :))) #posix
			System.loadLibrary("libwinpthread-1");
			System.loadLibrary("libgcc_s_seh-1");
		}

		Application application = initApplication();
		init(application.getApplet());
		application.start();
		cleanup();
	}

	private static Application initApplication()
	{
		DisplayMode primaryMonitorDisplayInfo = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode();

		int width = primaryMonitorDisplayInfo.getWidth() / 2;
		int height = primaryMonitorDisplayInfo.getHeight() / 2;
		
		int flags = Applet.APPLET_FLAG_RESIZABLE | Applet.APPLET_FLAG_TRACK_DELTA_TIME | Applet.APPLET_FLAG_VSYNC;

		if (RELEASE_BUILD || !FORCE_WINDOWED)
		{
			width = 0;
			height = 0;
			flags |= Applet.APPLET_FLAG_FULLSCREEN;
		}

		return new Main(APPLICATION_NAME + " (" + width + "x" + height + ")", width, height, flags);
	}
}