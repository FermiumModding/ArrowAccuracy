package arrowaccuracy.util;

import arrowaccuracy.client.StuckArrow;
import net.minecraft.util.math.RayTraceResult;

public interface IEntityArrow {
	boolean arrowaccuracy$onHit(RayTraceResult result);
	StuckArrow arrowaccuracy$getPending();
	void arrowaccuracy$setPending(StuckArrow pending);
	boolean arrowaccuracy$hasHitSomething();
	boolean arrowaccuracy$isInGround();
}