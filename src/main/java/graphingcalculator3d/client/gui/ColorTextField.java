package graphingcalculator3d.client.gui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.Random;

public class ColorTextField extends EditBox
{
    private final GuiGC gui;
    private final Random random = new Random();

    public ColorTextField(GuiGC gui, Font fontRenderer, int x, int y, int width, int height)
    {
        super(fontRenderer, x, y, width, height, Component.empty());
        this.gui = gui;
    }

    public ColorSettings parseColor(int[] previousRgba) throws GuiParseException
    {
        String[] array = getValue().split(",|\s+");
        int[] parsedRgba = Arrays.copyOf(previousRgba, Math.max(previousRgba.length, 5));

        try
        {
            setColor(parsedRgba, array, 0);
            setColor(parsedRgba, array, 1);
            setColor(parsedRgba, array, 2);
            setColor(parsedRgba, array, 3);
            parsedRgba[4] = Integer.parseInt(array[5]);
            return new ColorSettings(parsedRgba, Boolean.parseBoolean(array[4]));
        }
        catch (Exception e)
        {
            gui.setErrored("Invalid RGBA Array. Please enter four (4) integers, a boolean, and one (1) more integer.");
            throw new GuiParseException("Invalid RGBA array.");
        }
    }

    private void setColor(int[] rgba, String[] array, int index)
    {
        String string = array[index];
        rgba[index] = string.startsWith("r")
                ? (index == 3 ? random.nextInt(125) + 130 : random.nextInt(255))
                : Integer.parseInt(string);
    }

    public record ColorSettings(int[] rgba, boolean colorSlope) {
    }
}
