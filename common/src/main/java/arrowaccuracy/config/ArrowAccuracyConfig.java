package arrowaccuracy.config;

import arrowaccuracy.Constants;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

@Config(name = Constants.MOD_ID)
public class ArrowAccuracyConfig implements ConfigData {

	@ConfigEntry.Gui.Tooltip
	public int stuckArrowDuration = 600;

	@ConfigEntry.Gui.Tooltip
	public int fadeOutDuration = 20;

	@ConfigEntry.Gui.Tooltip(count = 2)
	public double arrowRenderDepth = 0.05D;

	@ConfigEntry.Gui.Tooltip
	@ConfigEntry.BoundedDiscrete(min = 1, max = 256)
	public int maxArrowsPerEntity = 16;

	@ConfigEntry.Gui.Tooltip(count = 2)
	@ConfigEntry.BoundedDiscrete(min = 1, max = 200)
	public int hitConfirmationTimeout = 40;

	@ConfigEntry.Gui.Tooltip
	public boolean hideVanillaArrows = true;

	@ConfigEntry.Gui.Tooltip
	public List<String> entityBlacklist = new ArrayList<>();

	@ConfigEntry.Gui.Tooltip
	public boolean entityBlacklistIsWhitelist = false;

	@ConfigEntry.Gui.Tooltip
	public List<String> arrowBlacklist = new ArrayList<>();

	@ConfigEntry.Gui.Tooltip
	public boolean arrowBlacklistIsWhitelist = false;

	@Override
	public void validatePostLoad() {
		this.stuckArrowDuration = Mth.clamp(this.stuckArrowDuration, 1, 72000);
		this.fadeOutDuration = Mth.clamp(this.fadeOutDuration, 0, 72000);
		this.arrowRenderDepth = Mth.clamp(this.arrowRenderDepth, -1.0D, 1.0D);
		this.maxArrowsPerEntity = Mth.clamp(this.maxArrowsPerEntity, 1, 256);
		this.hitConfirmationTimeout = Mth.clamp(this.hitConfirmationTimeout, 1, 200);
		if(this.entityBlacklist == null) this.entityBlacklist = new ArrayList<>();
		if(this.arrowBlacklist == null) this.arrowBlacklist = new ArrayList<>();
	}
}