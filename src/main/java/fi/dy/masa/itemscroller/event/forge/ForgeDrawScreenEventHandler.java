package fi.dy.masa.itemscroller.event.forge;

import fi.dy.masa.itemscroller.Reference;
import fi.dy.masa.itemscroller.event.RenderEventHandler;
import fi.dy.masa.itemscroller.util.InputUtils;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Reference.MOD_ID, value = Side.CLIENT)
public class ForgeDrawScreenEventHandler
{
    @SubscribeEvent
    public static void onPotionShift(GuiScreenEvent.PotionShiftEvent event)
    {
        if (InputUtils.isRecipeViewOpen())
        {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onDrawBackgroundPost(GuiScreenEvent.BackgroundDrawnEvent event)
    {
        RenderEventHandler.instance().onDrawBackgroundPost();
    }

    @SubscribeEvent
    public static void onDrawScreenPost(GuiScreenEvent.DrawScreenEvent.Post event)
    {
        RenderEventHandler.instance().onDrawScreenPost();
    }
}
