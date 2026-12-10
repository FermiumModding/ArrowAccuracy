package arrowaccuracy.mixin.vanilla;

import arrowaccuracy.client.StuckArrow;
import arrowaccuracy.client.StuckArrowHandler;
import arrowaccuracy.util.IEntityArrow;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityArrow.class)
public abstract class EntityArrowMixin extends Entity implements IEntityArrow {

	@Shadow
	protected boolean inGround;
	@Shadow
	private int ticksInAir;
	@Shadow
	public Entity shootingEntity;

	@Shadow
	protected abstract ItemStack getArrowStack();

	@Unique
	private StuckArrow arrowaccuracy$pending = null;
	@Unique
	private boolean arrowaccuracy$hitSomething = false;

	public EntityArrowMixin(World world) {
		super(world);
	}

	@Inject(
			method = "onHit",
			at = @At("HEAD"),
			cancellable = true
	)
	private void arrowaccuracy_vanillaEntityArrow_onHit(RayTraceResult result, CallbackInfo ci) {
		if(this.arrowaccuracy$onHit(result)) ci.cancel();
	}

	@Unique
	@Override
	public boolean arrowaccuracy$onHit(RayTraceResult result) {
		if(!this.world.isRemote) return false;
		if(this.arrowaccuracy$isClientSelfHit(result)) return true;
		this.arrowaccuracy$hitSomething = true;
		EntityLivingBase target = StuckArrowHandler.getTarget(result.entityHit);
		if(target != null) {
			StuckArrowHandler.onClientHit((EntityArrow)(Object)this, target);
		}
		return false;
	}

	//Protective check against detecting hit on self with modded arrows that may function differently
	@Unique
	private boolean arrowaccuracy$isClientSelfHit(RayTraceResult result) {
		return result.entityHit != null
				&& this.shootingEntity == null
				&& this.ticksInAir < 5
				&& result.entityHit == Minecraft.getMinecraft().player;
	}

	@Inject(
			method = "setPositionAndRotationDirect",
			at = @At("HEAD")
	)
	private void arrowaccuracy_vanillaEntityArrow_setPositionAndRotationDirect(double x, double y, double z, float yaw, float pitch, int posRotationIncrements, boolean teleport, CallbackInfo ci) {
		StuckArrowHandler.onServerPositionUpdate((EntityArrow)(Object)this);
	}

	@Override
	public boolean shouldRenderInPass(int pass) {
		if(this.isDead || this.arrowaccuracy$pending != null) return false;
		return super.shouldRenderInPass(pass);
	}

	@Unique
	@Override
	public ItemStack arrowaccuracy$getArrowStack() {
		try {
			ItemStack stack = this.getArrowStack();
			return stack == null ? ItemStack.EMPTY : stack;
		}
		catch(RuntimeException e) {
			return ItemStack.EMPTY;
		}
	}

	@Unique
	@Override
	public StuckArrow arrowaccuracy$getPending() {
		return this.arrowaccuracy$pending;
	}

	@Unique
	@Override
	public void arrowaccuracy$setPending(StuckArrow pending) {
		this.arrowaccuracy$pending = pending;
	}

	@Unique
	@Override
	public boolean arrowaccuracy$hasHitSomething() {
		return this.arrowaccuracy$hitSomething;
	}

	@Unique
	@Override
	public boolean arrowaccuracy$isInGround() {
		return this.inGround;
	}
}