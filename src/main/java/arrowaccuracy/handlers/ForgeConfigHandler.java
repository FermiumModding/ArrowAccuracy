package arrowaccuracy.handlers;

import arrowaccuracy.ArrowAccuracy;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@Config(modid = ArrowAccuracy.MODID)
public class ForgeConfigHandler {

	@Config.Comment("Client-Side Options")
	@Config.Name("Client Options")
	public static final ClientConfig CLIENT = new ClientConfig();

	public static class ClientConfig {

		@Config.Comment("Ticks an arrow stays stuck in an entity.")
		@Config.Name("Stuck Arrow Duration")
		@Config.RangeInt(min = 1, max = 72000)
		public int stuckArrowDuration = 600;

		@Config.Comment("Ticks at the end of the stuck duration the arrow spends fading out. 0 disables fading.")
		@Config.Name("Fade Out Duration")
		@Config.RangeInt(min = 0, max = 72000)
		public int fadeOutDuration = 20;

		@Config.Comment("Distance in blocks stuck arrows are rendered past the impact point, pushing them deeper into the model. Negative values pull them outward.")
		@Config.Name("Arrow Render Depth")
		@Config.RangeDouble(min = -1.0D, max = 1.0D)
		public double arrowRenderDepth = 0.05D;

		@Config.Comment("Maximum amount of arrows rendered in a single entity. Oldest arrows are removed first.")
		@Config.Name("Max Arrows Per Entity")
		@Config.RangeInt(min = 1, max = 256)
		public int maxArrowsPerEntity = 16;

		@Config.Comment("Ticks a stuck arrow waits for the server to confirm the hit by removing the arrow entity. Raise if high ping causes stuck arrows to vanish.")
		@Config.Name("Hit Confirmation Timeout")
		@Config.RangeInt(min = 1, max = 200)
		public int hitConfirmationTimeout = 40;

		@Config.Comment("Hides the vanilla randomly placed arrows rendered in players.")
		@Config.Name("Hide Vanilla Player Arrows")
		public boolean hideVanillaArrows = true;

		@Config.Comment("Entity ids that arrows do not stick in.")
		@Config.Name("Entity Blacklist")
		public String[] entityBlacklist = { };

		@Config.Comment("If true, Entity Blacklist is a whitelist.")
		@Config.Name("Entity Blacklist Is Whitelist")
		public boolean entityBlacklistIsWhitelist = false;

		@Config.Comment("Arrow item ids that do not stick in entities.")
		@Config.Name("Arrow Blacklist")
		public String[] arrowBlacklist = { };

		@Config.Comment("If true, Arrow Blacklist is a whitelist.")
		@Config.Name("Arrow Blacklist Is Whitelist")
		public boolean arrowBlacklistIsWhitelist = false;
	}

	private static Set<String> entityIds = null;
	private static Set<String> arrowIds = null;

	public static boolean canArrowStick(ItemStack arrowStack) {
		if(arrowIds == null) arrowIds = parseIds(CLIENT.arrowBlacklist);
		ResourceLocation id = arrowStack.isEmpty() ? null : arrowStack.getItem().getRegistryName();
		boolean listed = id != null && arrowIds.contains(id.toString());
		return listed == CLIENT.arrowBlacklistIsWhitelist;
	}

	public static boolean canStickIn(Entity entity) {
		if(entityIds == null) entityIds = parseIds(CLIENT.entityBlacklist);
		ResourceLocation id = entity instanceof EntityPlayer ? PLAYER_ID : EntityList.getKey(entity);
		boolean listed = id != null && entityIds.contains(id.toString());
		return listed == CLIENT.entityBlacklistIsWhitelist;
	}

	private static final ResourceLocation PLAYER_ID = new ResourceLocation("minecraft", "player");

	private static Set<String> parseIds(String[] entries) {
		Set<String> ids = new HashSet<>();
		for(String entry : entries) {
			String trimmed = entry.trim().toLowerCase(Locale.ROOT);
			if(!trimmed.isEmpty()) ids.add(new ResourceLocation(trimmed).toString());
		}
		return ids;
	}

	@Mod.EventBusSubscriber(modid = ArrowAccuracy.MODID)
	private static class EventHandler {
		@SubscribeEvent
		public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
			if(event.getModID().equals(ArrowAccuracy.MODID)) {
				ConfigManager.sync(ArrowAccuracy.MODID, Config.Type.INSTANCE);
				entityIds = null;
				arrowIds = null;
			}
		}
	}
}