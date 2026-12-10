package arrowaccuracy.mixin.spartanweaponry;

import arrowaccuracy.util.IEntityArrow;
import com.oblivioussp.spartanweaponry.entity.projectile.EntityBolt;
import net.minecraft.util.math.RayTraceResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityBolt.class)
public abstract class EntityBoltMixin {

	@Inject(
			method = "onHit",
			at = @At("HEAD"),
			cancellable = true
	)
	private void arrowaccuracy_spartanEntityBolt_onHit(RayTraceResult result, CallbackInfo ci) {
		if(result.entityHit != null && ((IEntityArrow)this).arrowaccuracy$onHit(result)) ci.cancel();
	}
}