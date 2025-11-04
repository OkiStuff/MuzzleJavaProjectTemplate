package utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.io.FilenameFilter;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.PathMatcher;

public class FilePicker
{
	public static String save(String title, String defaultFilename)
	{
//		JFrame frame = new JFrame();
//		frame.setUndecorated(true);
//		frame.setVisible(true);
		
		FileDialog fileDialog = new FileDialog((JFrame)null, title, FileDialog.SAVE);
		fileDialog.setFile(defaultFilename);
		fileDialog.setVisible(true);
		
		String filepath = fileDialog.getDirectory() + fileDialog.getFile();
		fileDialog.setVisible(false);

//		frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
//		frame.dispose();
		
		return fileDialog.getFile() == null ? null : filepath;
	}
	
	public static String load(String title, String extension)
	{
//		JFrame frame = new JFrame();
//		frame.setUndecorated(false);
//		frame.setVisible(false);
		
		FileDialog fileDialog = new FileDialog((JFrame)null, title, FileDialog.LOAD);
		
		if (extension != null)
		{
			fileDialog.setFilenameFilter((_, name) -> name.endsWith(extension));
		}
		
		fileDialog.setVisible(true);

		String filepath = fileDialog.getDirectory() + fileDialog.getFile();
		fileDialog.setVisible(false);
		
//		frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
//		frame.dispose();
		
		return fileDialog.getFile() == null ? null : filepath;
	}
}