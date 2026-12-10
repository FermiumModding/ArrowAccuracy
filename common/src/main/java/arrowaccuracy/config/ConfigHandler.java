package arrowaccuracy.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public abstract class ConfigHandler {

	public static ArrowAccuracyConfig CONFIG;

	private static Set<ResourceLocation> entityIds = null;
	private static Set<ResourceLocation> arrowIds = null;

	public static void init() {
		ConfigHolder<ArrowAccuracyConfig> holder = AutoConfig.register(ArrowAccuracyConfig.class, Toml4jConfigSerializer::new);
		CONFIG = holder.getConfig();
		holder.registerSaveListener((configHolder, config) -> {
			config.validatePostLoad();
			CONFIG = config;
			clearCaches();
			return InteractionResult.SUCCESS;
		});
		holder.registerLoadListener((configHolder, config) -> {
			CONFIG = config;
			clearCaches();
			return InteractionResult.SUCCESS;
		});
	}

	public static boolean canStickIn(Entity entity) {
		if(entityIds == null) entityIds = parseIds(CONFIG.entityBlacklist);
		ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
		return entityIds.contains(id) == CONFIG.entityBlacklistIsWhitelist;
	}

	public static boolean canArrowStick(ItemStack arrowStack) {
		if(arrowIds == null) arrowIds = parseIds(CONFIG.arrowBlacklist);
		ResourceLocation id = arrowStack.isEmpty() ? null : BuiltInRegistries.ITEM.getKey(arrowStack.getItem());
		boolean listed = id != null && arrowIds.contains(id);
		return listed == CONFIG.arrowBlacklistIsWhitelist;
	}

	private static void clearCaches() {
		entityIds = null;
		arrowIds = null;
	}

	private static Set<ResourceLocation> parseIds(List<String> entries) {
		Set<ResourceLocation> ids = new HashSet<>();
		if(entries == null) return ids;
		for(String entry : entries) {
			if(entry == null) continue;
			String trimmed = entry.trim().toLowerCase(Locale.ROOT);
			if(trimmed.isEmpty()) continue;
			ResourceLocation id = ResourceLocation.tryParse(trimmed);
			if(id != null) ids.add(id);
		}
		return ids;
	}
}
