package assets;

import org.newdawn.slick.SlickException;
import utils.sound.Sound;

public final class Sounds
{
	// Sound object that can only be played once at a time.
	private static class SinglePlaySound extends Sound
	{
		public SinglePlaySound(String ref) throws SlickException
		{
			super(ref);
		}

		@Override
		public void play(float pitch, float volume)
		{
			if (!this.playing())
			{
				super.play(pitch, volume);
			}
		}
	}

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