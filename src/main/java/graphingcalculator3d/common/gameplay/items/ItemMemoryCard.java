package graphingcalculator3d.common.gameplay.items;

import graphingcalculator3d.common.gameplay.tile.GraphSettings;
import graphingcalculator3d.common.gameplay.tile.TileGCBase;
import graphingcalculator3d.common.util.nbthandler.GCData;
import graphingcalculator3d.common.util.networking.packets.PacketGC;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static graphingcalculator3d.common.util.nbthandler.GCData.MEMORY_TIP;

public class ItemMemoryCard extends net.minecraft.world.item.Item {
	public static final String WRITTEN = "Carrying Block Data.";
	public static final String EMPTY = "Empty";

    public ItemMemoryCard(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        Level worldIn = context.getLevel();
        BlockPos pos = context.getClickedPos();
		InteractionHand hand = context.getPlayer().getUsedItemHand();

		BlockEntity tile = worldIn.getBlockEntity(pos);
		TileGCBase<?> tileGC;
		ItemStack stack = player.getItemInHand(hand);

		if (tile instanceof TileGCBase<?>)
			tileGC = (TileGCBase<?>) tile;
		else
			return InteractionResult.FAIL;

		if (player.isShiftKeyDown()) {
			GraphSettings settings = GraphSettings.from(tileGC);
			stack.set(GCData.GRAPH_SETTINGS, settings);
			stack.set(MEMORY_TIP, WRITTEN);
			String functionText = settings.function() == null ? "" : settings.function().writeToString();
			if (functionText.isEmpty())
				stack.remove(DataComponents.CUSTOM_NAME);
			else
				stack.set(DataComponents.CUSTOM_NAME, Component.literal(functionText));
		} else {
			stack.getOrDefault(GCData.GRAPH_SETTINGS, GraphSettings.DEFAULT).applyTo(tileGC);
			if (worldIn.isClientSide)
				PacketDistributor.sendToServer(new PacketGC(tileGC));
		}
		return InteractionResult.SUCCESS;
	}

    @Override
	@OnlyIn(Dist.CLIENT)
	public void appendHoverText(ItemStack stack, @NotNull TooltipContext context, List<Component> tooltip, @NotNull TooltipFlag flag) {
		tooltip.add(Component.literal(stack.getOrDefault(GCData.MEMORY_TIP, EMPTY)));
	}
}
