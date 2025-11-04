package utils.math.matrices;

// TODO: SIMD
public abstract class Matrix<T extends Matrix<?>>
{
	protected final double[] values;
	protected final int m; // rows
	protected final int n; // columns
	
	protected Matrix(int m, int n)
	{
		this.m = m;
		this.n = n;
		this.values = new double[m * n];
	}
	
	protected Matrix(int m, int n, double[] values, boolean cloneValues)
	{
		this.m = m;
		this.n = n;
		this.values = cloneValues ? values.clone() : values;
	}

	public int getRows()
	{
		return this.m;
	}
	
	public int getColumns()
	{
		return this.n;
	}
	
	public double[] getValues()
	{
		return this.values;
	}
	
	public double get(int i, int j)
	{
		return this.values[i * this.n + j];
	}
	
	public void set(int i, int j, double value)
	{
		this.values[i * this.n + j] = value;
	}
	
	public T add(T other)
	{
		double[] vals = new double[this.m * this.n];
		this.addScalar(other, 1, vals);
		
		return this.create(vals);
	}

	public T subtract(T other)
	{
		double[] vals = new double[this.m * this.n];
		this.addScalar(other, -1, vals);

		return this.create(vals);
	}
	
	public T scalarMultiply(double scalar)
	{
		double[] vals = new double[this.m * this.n];
		this.scalarMultiplyScalar(scalar, vals);
		
		return this.create(vals);
	}
	
	public T multiply(T other)
	{
		double[] vals = new double[this.m * this.n];
		this.multiplyScalar(other, vals);

		return this.create(vals);
	}

	@Override
	@SuppressWarnings("MethodDoesntCallSuperMethod")
	public T clone()
	{
		return this.create(this.values);
	}

	protected abstract T create(double[] values);
	
	private void addScalar(T other, int scalar, double[] out)
	{
		for (int i = 0; i < this.m; i++)
		{
			for (int j = 0; j < this.n; j++)
			{
				final int index = i * this.n + j;
				out[index] = this.values[index] + (scalar * other.values[index]);
			}
		}
	}
	
	private void scalarMultiplyScalar(double scalar, double[] out)
	{
		for (int i = 0; i < this.m; i++)
		{
			for (int j = 0; j < this.n; j++)
			{
				final int index = i * this.n + j;
				out[index] = this.values[index] * scalar;
			}
		}
	}
	
	private void multiplyScalar(T other, double[] out)
	{
		for (int i = 0; i < this.m; i++)
		{
			for (int j = 0; j < this.n; j++)
			{
				assert out[i * this.n + j] == 0.0d;
				final int index = i * this.n + j;
				
				for (int k = 0; k < this.n; k++)
				{
					out[index] += this.get(i, k) * other.get(k, j);
				}
			}
		}
	}
}