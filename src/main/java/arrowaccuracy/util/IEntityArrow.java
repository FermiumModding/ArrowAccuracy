package arrowaccuracy.util;

import arrowaccuracy.client.StuckArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;

public interface IEntityArrow {
	boolean arrowaccuracy$onHit(RayTraceResult result);
	ItemStack arrowaccuracy$getArrowStack();
	StuckArrow arrowaccuracy$getPending();
	void arrowaccuracy$setPending(StuckArrow pending);
	boolean arrowaccuracy$hasHitSomething();
	boolean arrowaccuracy$isInGround();
}