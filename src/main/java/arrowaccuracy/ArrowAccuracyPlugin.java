package arrowaccuracy;

import fermiumbooter.FermiumRegistryAPI;
import net.minecraftforge.fml.relauncher.CoreModManager;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.MixinEnvironment;

import java.util.Map;

@IFMLLoadingPlugin.MCVersion("1.12.2")
public class ArrowAccuracyPlugin implements IFMLLoadingPlugin {

	public ArrowAccuracyPlugin() {
		FermiumRegistryAPI.enqueueMixin(false, "mixins.arrowaccuracy.vanilla.json");
		FermiumRegistryAPI.enqueueMixin(false, "mixins.arrowaccuracy.vanilla.fer.json", () -> !FermiumRegistryAPI.isModPresent("fastentityrender"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.llibrary.json", () -> FermiumRegistryAPI.isModPresent("llibrary"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.mobends.json", () -> FermiumRegistryAPI.isModPresent("mobends") && !FermiumRegistryAPI.isModPresent("fastentityrender"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.azurelib.json", () -> FermiumRegistryAPI.isModPresent("azurelib"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.geckolib.json", () -> FermiumRegistryAPI.isModPresent("geckolib3"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.fastentityrender.json", () -> FermiumRegistryAPI.isModPresent("fastentityrender"));
		FermiumRegistryAPI.enqueueMixin(true, "mixins.arrowaccuracy.spartanweaponry.json", () -> FermiumRegistryAPI.isModPresent("spartanweaponry"));
	}

	@Override
	public String[] getASMTransformerClass() {
		return new String[0];
	}

	@Override
	public String getModContainerClass() {
		return null;
	}

	@Override
	public String getSetupClass() {
		return null;
	}

	@Override
	public void injectData(Map<String, Object> data) {
		if(Boolean.FALSE.equals(data.get("runtimeDeobfuscationEnabled"))) {
			MixinEnvironment.getDefaultEnvironment().setObfuscationContext("searge");
			CoreModManager.getReparseableCoremods().removeIf(s -> StringUtils.containsIgnoreCase(s, "fermiumbooter"));
		}
	}

	@Override
	public String getAccessTransformerClass() {
		return null;
	}
}
