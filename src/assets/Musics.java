package assets;

public final class Musics
{
	private static boolean initialized = false;

	public static void init()
	{
		initialized = true;
	}
	
	public static boolean isInitialized()
	{
		return initialized;
	}
}
