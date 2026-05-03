package gay.asoji.stringdispatch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.TripWireHookBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// In my personal opinion, it should *NEVER **EVER*** be up to the fucking Mod Loader to fucking patch the game
// themselves. Your job is to **LOAD MODS, NOT LOAD MODS AND PATCH THE GAME TO YOUR WILL**. MAKE A MOD FOR THAT.
//
// So we're going to fucking fix that and repatch this string dupe glitch back in. Fucking hell.

@Mixin(TripWireHookBlock.class)
public abstract class TripWireHookBlockMixin {
    @ModifyExpressionValue(method = "calculateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private static boolean forceAllowMC129055(boolean original) {
        return false; // the code inverts it
    }
}