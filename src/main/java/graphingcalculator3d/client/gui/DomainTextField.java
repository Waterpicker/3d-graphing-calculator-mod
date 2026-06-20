package graphingcalculator3d.client.gui;

import graphingcalculator3d.common.util.nbthandler.Domain;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class DomainTextField extends EditBox
{
    private final String name;
    private final GuiGC gui;

    public DomainTextField(String name, GuiGC gui, Font fontRenderer, int x, int y, int width, int height)
    {
        super(fontRenderer, x, y, width, height, Component.empty());
        this.name = name;
        this.gui = gui;
    }

    public Domain parseDomain() throws GuiParseException
    {
        try
        {
            String[] array = getValue().split(",|\s+");
            return new Domain(Double.parseDouble(array[0]), Double.parseDouble(array[1]));
        }
        catch (NumberFormatException e)
        {
            gui.setErrored("Invalid number formatting.");
            e.printStackTrace();
        }
        catch (Exception e)
        {
            gui.setErrored("Invalid " + name + ". Please enter two (2) floats.");
        }

        throw new GuiParseException("Invalid " + name + ".");
    }
}
