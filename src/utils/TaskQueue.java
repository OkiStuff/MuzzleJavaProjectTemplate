package utils;

import utils.helpers.collections.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public class TaskQueue
{
	private final List<Pair<BooleanSupplier, Runnable>> tasks;
	
	public TaskQueue()
	{
		this.tasks = new ArrayList<>();
	}
	
	public void addTask(BooleanSupplier task, Runnable onCompletion)
	{
		this.tasks.add(new Pair<>(Objects.requireNonNull(task), onCompletion));
	}
	
	public void addTask(BooleanSupplier task)
	{
		this.addTask(task, null);
	}
	
	public void runTasks()
	{
		for (int i = 0; i < this.tasks.size(); i++)
		{
			Pair<BooleanSupplier, Runnable> p = this.tasks.get(i);
			
			if (p.getFirst().getAsBoolean())
			{
				Runnable onCompletion = p.getSecond();
				
				if (onCompletion != null)
				{
					onCompletion.run();
				}
				
				this.tasks.remove(i);
				i--;
			}
		}
	}
}