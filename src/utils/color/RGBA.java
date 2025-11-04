package utils.color;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RGBA
{
	public final double r;
	public final double g;
	public final double b;
	public final double a;
	
	public RGBA(double r, double g, double b, double a)
	{
		this.r = r;
		this.g = g;
		this.b = b;
		this.a = a;
	}
	
	public RGBA(RGBA other)
	{
		this(other.r, other.g, other.b, other.a);
	}
	
	public RGBA(double r, double g, double b)
	{
		this(r,g,b,1.0d);
	}
	
	public RGBA(double color)
	{
		this(color, color, color, 1.0d);
	}
	
	public RGBA(double color, double a)
	{
		this(color, color, color, a);
	}
	
	public RGBA(int r, int g, int b, int a)
	{
		this(r / 255.d, g / 255.d, b / 255.d, a / 255.d);
	}

	public RGBA(int r, int g, int b)
	{
		this(r / 255.d, g / 255.d, b / 255.d, 1.0d);
	}

	public RGBA(int color)
	{
		this(color / 255.d, color / 255.d, color / 255.d, 1.0d);
	}
	
	public RGBA(int color, int a)
	{
		this(color / 255.d, color / 255.d, color / 255.d, a / 255.d);
	}
	
	public static RGBA fromHexRGB(int hex)
	{
		return new RGBA((hex >> 16) & 0xFF, (hex >> 8) & 0xFF, hex & 0xFF);
	}
}