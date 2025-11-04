package utils.math.matrices;

public class Matrix3 extends Matrix<Matrix3>
{
	public Matrix3()
	{
		super(3, 3);
	}

	public Matrix3(double[] values)
	{
		super(3, 3, values, true);
	}

	private Matrix3(double[] values, boolean cloneValues)
	{
		super(3, 3, values, cloneValues);
	}

	@Override
	protected Matrix3 create(double[] values)
	{
		return new Matrix3(values, false);
	}
}
