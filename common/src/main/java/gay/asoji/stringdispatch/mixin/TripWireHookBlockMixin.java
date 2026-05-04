package gay.asoji.stringdispatch.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.TripWireHookBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(TripWireHookBlock.class)
public abstract class TripWireHookBlockMixin {
    //? if <=1.21.1 {
    /*@ModifyExpressionValue(method = "calculateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"), require = 0)
    private static boolean forceAllowMC129055_1_21_1(boolean original) {
        return false; // the code inverts it
    }
    *///? }

    //? if >=1.21.2 && <26.1 {
    @ModifyExpressionValue(
            method = "calculateState",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/world/level/block/Block;)Z"), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/TripWireHookBlock;emitState(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;ZZZZ)V")), require = 0)
    private static boolean forceAllowMC129055_1_21_2(boolean original) {
        return true;
    }
    //? }

    //? if >=26.1 {
    @ModifyExpressionValue(
            method = "calculateState",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/TripWireHookBlock;emitState(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;ZZZZ)V")))
    private static boolean forceAllowMC129055_26_1(boolean original) {
        return true;
    }
    //? }
}
