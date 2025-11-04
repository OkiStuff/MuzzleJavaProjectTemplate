package utils.math;

import utils.Dimensions;

import java.util.Objects;

public class AABB
{
	private final Vector2 min;
	private final Vector2 max;
	
	public AABB(Vector2 min, Vector2 max)
	{
		this.min = min.clone();
		this.max = max.clone();
	}
	
	public static AABB fromDimensions(Vector2 min, Dimensions dimensions)
	{
		return new AABB(min, new Vector2(min.getX() + dimensions.getWidth(),  min.getY() + dimensions.getHeight()));
	}
	
	public Vector2.View getMin()
	{
		return this.min.view();
	}
	
	public Vector2.View getMax()
	{
		return this.max.view();
	}

	public boolean intersectsWith(Vector2 point)
	{
		return this.intersectsWith(point.view());
	}
	
	public boolean intersectsWith(Vector2.View point)
	{
		return point.getX() > this.min.getX() && point.getX() < this.max.getX() &&
			point.getY() > this.min.getY() && point.getY() < this.max.getY();
	}
	
	public boolean intersectsWith(AABB aabb)
	{
		return this.max.getX() > aabb.min.getX() && this.max.getY() > aabb.min.getY() &&
				this.min.getX() < aabb.max.getX() && this.min.getY() < aabb.max.getY();
	}

	public boolean intersectsWithOrTouches(Vector2 point)
	{
		return this.intersectsWith(point.view());
	}

	public boolean intersectsWithOrTouches(Vector2.View point)
	{
		return point.getX() >= this.min.getX() && point.getX() <= this.max.getX() &&
				point.getY() >= this.min.getY() && point.getY() <= this.max.getY();
	}

	public boolean intersectsWithOrTouches(AABB aabb)
	{
		return this.max.getX() >= aabb.min.getX() && this.max.getY() >= aabb.min.getY() &&
				this.min.getX() <= aabb.max.getX() && this.min.getY() <= aabb.max.getY();
	}

	@SuppressWarnings("MethodDoesntCallSuperMethod")
	@Override
	public AABB clone()
	{
		return new AABB(this.min, this.max);
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(min, max);
	}

	@Override
	public boolean equals(Object obj)
	{
		return (this == obj) || (obj instanceof AABB o && o.min.equals(this.min) && o.max.equals(this.max));
	}
}