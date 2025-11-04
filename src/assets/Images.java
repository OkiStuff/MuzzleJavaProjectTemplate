package assets;

import dev.pikostudios.muzzle.bridge.Sprite;

public final class Images
{
	private static boolean initialized = false;
	
	public static Sprite muzzleLogo;
	
	public static void init()
	{
		muzzleLogo = Sprite.load("assets/images/muzzle_logo.png");
		
		initialized = true;
	}
	
	public static void unload()
	{
		Sprite.unload(muzzleLogo);
		
		initialized = false;
	}
	
	public static boolean isInitialized()
	{
		return initialized;
	}
}