package utils.muzzle;

import dev.pikostudios.muzzle.bridge.Applet;
import dev.pikostudios.muzzle.bridge.Input;
import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.flag.ImGuiKey;
import imgui.gl3.ImGuiImplGl3;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

import java.util.HashMap;
import java.util.Map;

public class MuzzleImGuiImpl
{
	private final ImGuiImplGl3 renderer;
	private final Map<Integer, Boolean> inputMap;
	
	public MuzzleImGuiImpl()
	{
		this.renderer = new ImGuiImplGl3();
		this.inputMap = new HashMap<>();
	}
	
	public void init(Applet applet)
	{
		GL.createCapabilities();
		ImGui.createContext();
		
		ImGuiIO io = ImGui.getIO();
		io.setDisplaySize(applet.getWidth(), applet.getHeight());
		
		this.renderer.init("#version 460 core");
	}
	
	public void newFrame()
	{
		this.renderer.newFrame();
		ImGui.newFrame();
	}
	
	public void updateInput(Applet applet)
	{
		ImGuiIO io = ImGui.getIO();
		io.setDisplaySize(applet.getWidth(), applet.getHeight());
		io.setMousePos((float) Input.getMouseX(applet), (float) Input.getMouseY(applet));
		io.setMouseDown(0, Input.mousePressed(applet, Input.MOUSE_BUTTON_LEFT));
		io.setMouseDown(1, Input.mousePressed(applet, Input.MOUSE_BUTTON_RIGHT));
		io.setMouseDown(2, Input.mousePressed(applet, Input.MOUSE_BUTTON_MIDDLE));
		
		if (io.getWantCaptureKeyboard())
		{
			io.addKeyEvent(ImGuiKey.Backspace, Input.keyPressed(applet, Input.KEY_BACKSPACE));
			
			for (int i = Input.KEY_A; i <= Input.KEY_Z; i++)
			{
				boolean down = Input.keyPressed(applet, i);
				
				if (down && !this.inputMap.getOrDefault(i, false))
				{
					io.addKeyEvent(i - Input.KEY_A + ImGuiKey.A, true);
					io.addInputCharacter(i - Input.KEY_A + 'a');
					this.inputMap.put(i, true);
				}
				
				else if (!down && this.inputMap.getOrDefault(i, false))
				{
					io.addKeyEvent(i - Input.KEY_A + ImGuiKey.A, false);
					this.inputMap.put(i, false);
				}
			}
		}
	}
	
	public void render()
	{
//		GL11.glDepthFunc(GL11.GL_ALWAYS);
		ImGui.render();
		this.renderer.renderDrawData(ImGui.getDrawData());
//		GL11.glDepthFunc(GL11.GL_LESS);
	}
	
	public void dispose()
	{
		this.renderer.shutdown();
		ImGui.destroyContext();
	}
}