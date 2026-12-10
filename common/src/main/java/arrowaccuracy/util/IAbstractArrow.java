package arrowaccuracy.util;

import arrowaccuracy.client.StuckArrow;
import net.minecraft.world.item.ItemStack;

public interface IAbstractArrow {
	ItemStack arrowaccuracy$getArrowStack();
	StuckArrow arrowaccuracy$getPending();
	void arrowaccuracy$setPending(StuckArrow pending);
	boolean arrowaccuracy$hasHitSomething();
	boolean arrowaccuracy$isInGround();
}