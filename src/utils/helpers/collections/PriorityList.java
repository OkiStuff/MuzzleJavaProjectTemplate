package utils.helpers.collections;

import java.lang.reflect.Array;
import java.util.*;

public class PriorityList<K, V> implements List<V>
{
	private Map<K, ArrayList<V>> lists;
	private int size;
	
	public PriorityList(K defaultPriorityKey)
	{
		this.lists = new HashMap<>();
		this.size = 0;
	}
	
	public PriorityList(PriorityList<K, V> other)
	{
		this.lists = new HashMap<>(other.lists);
		this.size = other.size;
	}
	
	@Override
	public int size()
	{
		return this.size;
	}

	@Override
	public boolean isEmpty()
	{
		return this.size == 0;
	}

	@Override
	public boolean contains(Object o)
	{
		// TODO: inefficient way to do this, but for now we don't even need contains, so for now its fine.
		Collection<ArrayList<V>> values = this.lists.values();
		
		for (ArrayList<V> list : values)
		{
			if (list.contains(o))
			{
				return true;
			}
		}
		
		return false;
	}

	@Override
	public Iterator<V> iterator()
	{
		return null;
	}

	@Override
	public Object[] toArray()
	{
		return this.toArray(new Object[this.size]);
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T1> T1[] toArray(T1[] a)
	{
		T1[] elements = a.length >= this.size ? a : (T1[])Array.newInstance(a.getClass().getComponentType(), size);

		int i = 0;
		
		for (V element : this)
		{
			elements[i++] = (T1)element;
		}
		
		if (a.length > this.size)
		{
			elements[this.size] = null;
		}

		return elements;
	}

	@Override
	public boolean add(V v)
	{
		
		
		return false;
	}

	@Override
	public boolean remove(Object o)
	{
		return false;
	}

	@Override
	public boolean containsAll(Collection<?> c)
	{
		return false;
	}

	@Override
	public boolean addAll(Collection<? extends V> c)
	{
		return false;
	}

	@Override
	public boolean addAll(int index, Collection<? extends V> c)
	{
		return false;
	}

	@Override
	public boolean removeAll(Collection<?> c)
	{
		return false;
	}

	@Override
	public boolean retainAll(Collection<?> c)
	{
		return false;
	}

	@Override
	public void clear()
	{

	}

	@Override
	public V get(int index)
	{
		return null;
	}

	@Override
	public V set(int index, V element)
	{
		return null;
	}

	@Override
	public void add(int index, V element)
	{

	}

	@Override
	public V remove(int index)
	{
		return null;
	}

	@Override
	public int indexOf(Object o)
	{
		return 0;
	}

	@Override
	public int lastIndexOf(Object o)
	{
		return 0;
	}

	@Override
	public ListIterator<V> listIterator()
	{
		return null;
	}

	@Override
	public ListIterator<V> listIterator(int index)
	{
		return null;
	}

	@Override
	public List<V> subList(int fromIndex, int toIndex)
	{
		return List.of();
	}
}