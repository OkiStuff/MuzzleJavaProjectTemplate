package assets;

public final class Shaders
{
	private static boolean initialized = false;

	public static void init()
	{
		initialized = true;
	}

	public static void unload()
	{
		initialized = false;
	}
	
	public static boolean isInitialized()
	{
		return initialized;
	}
}
