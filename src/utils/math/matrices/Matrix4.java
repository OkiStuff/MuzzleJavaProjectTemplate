package utils.math.matrices;

public class Matrix4 extends Matrix<Matrix4>
{
	public Matrix4()
	{
		super(4, 4);
	}

	public Matrix4(double[] values)
	{
		super(4, 4, values, true);
	}
	
	public Matrix4(double e00, double e01, double e02, double e03,
				   double e10, double e11, double e12, double e13,
				   double e20, double e21, double e22, double e23,
				   double e30, double e31, double e32, double e33
					)
	{
		super(4, 4, new double[]
		{
			e00, e01, e02, e03, 
			e10, e11, e12, e13, 
			e20, e21, e22, e23, 
			e30, e31, e32, e33
		}, false);
	}

	private Matrix4(double[] values, boolean cloneValues)
	{
		super(4, 4, values, cloneValues);
	}

	@Override
	protected Matrix4 create(double[] values)
	{
		return new Matrix4(values, false);
	}
}
