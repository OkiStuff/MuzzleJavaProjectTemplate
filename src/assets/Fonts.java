package assets;

import dev.pikostudios.muzzle.bridge.Applet;
import dev.pikostudios.muzzle.bridge.Font;

public final class Fonts
{
	private static boolean initialized = false;
	
    public static Font jersey10;
	
	public static void init(Applet applet)
	{
		jersey10 = Font.load(applet, "assets/fonts/jersey10.ttf");
		initialized = true;
	}
	
	public static void unload()
	{
        jersey10.unload();
		initialized = false;
	}
	
	public static boolean isInitialized()
	{
		return initialized;
	}
}