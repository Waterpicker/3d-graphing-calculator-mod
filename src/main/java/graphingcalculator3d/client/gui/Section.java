package graphingcalculator3d.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class Section
{
    public final int x, y, width, height, right, down;

    public Section(int xIn, int yIn, int widthIn, int heightIn)
    {
        x = xIn;
        y = yIn;
        width = widthIn;
        height = heightIn;
        right = x + width;
        down = y + height;
    }

    public boolean isPointWithinIncl(double pointX, double pointY)
    {
        return pointX >= x && pointX <= right && pointY >= y && pointY <= down;
    }

    public boolean isPointWithinExcl(int pointX, int pointY)
    {
        return pointX > x && pointX < right && pointY > y && pointY < down;
    }

    public void drawSection(GuiGraphics guiGraphics, float r, float g, float b)
    {
        drawSection(guiGraphics, r, g, b, 255);
    }

    public void drawSection(GuiGraphics guiGraphics, float r, float g, float b, float a)
    {
        int ri = Mth.clamp(Math.round(r), 0, 255);
        int gi = Mth.clamp(Math.round(g), 0, 255);
        int bi = Mth.clamp(Math.round(b), 0, 255);
        int ai = Mth.clamp(Math.round(a), 0, 255);
        int color = (ai << 24) | (ri << 16) | (gi << 8) | bi;
        guiGraphics.fill(x, y, right, down, color);
    }

    public Section resize(int newWidth, int newHeight)
    {
        return new Section(x, y, newWidth, newHeight);
    }
}
