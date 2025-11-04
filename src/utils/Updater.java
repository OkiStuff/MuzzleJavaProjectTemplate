package utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;

@Deprecated
public class Updater<T>
{
	private final ArrayList<T> elements;
	private final Consumer<T> updateConsumer;
	
	public Updater(Consumer<T> updateConsumer, ArrayList<T> elements)
	{
		this.elements = new ArrayList<>(elements);
		this.updateConsumer = updateConsumer;
	}
	
	public Updater(Consumer<T> updateConsumer)
	{
		this.elements = new ArrayList<>();
		this.updateConsumer = updateConsumer;
	}
	
	@SafeVarargs
	public Updater(Consumer<T> updateConsumer, T... elements)
	{
		this.elements = new ArrayList<>(Arrays.asList(elements));
		this.updateConsumer = updateConsumer;
	}
	
	public void add(T element)
	{
		this.elements.add(Objects.requireNonNull(element));
	}
	
	public void remove(T element)
	{
		this.elements.remove(Objects.requireNonNull(element));
	}
	
	public void update()
	{
		this.elements.forEach(this.updateConsumer);
	}
}