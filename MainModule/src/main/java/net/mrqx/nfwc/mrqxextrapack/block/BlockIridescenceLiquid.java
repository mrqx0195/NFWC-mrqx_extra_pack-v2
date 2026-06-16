/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import net.mrqx.nfwc.mrqxextrapack.recipe.CollisionCraftingRecipe;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxRecipes;

import java.util.Optional;
import java.util.function.Supplier;

public class BlockIridescenceLiquid extends LiquidBlock {
    public BlockIridescenceLiquid(Supplier<? extends FlowingFluid> fluid, Properties properties) {
        super(fluid, properties);
    }
    
    @SuppressWarnings("deprecation")
    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        super.entityInside(state, level, pos, entity);
        if (level.getFluidState(pos).getAmount() > 3 && level instanceof ServerLevel serverLevel) {
            if (entity instanceof Player player) {
                Iridescence.tryBeginJourney(player, 0, false);
            } else if (entity instanceof Mob mob) {
                mob.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    MrqxMobEffects.IRIDESCENT_EFFECT.get(),
                    Iridescence.TICKS_IN_HOUR, 0, true, false
                ));
            } else if (entity instanceof ItemEntity item) {
                if (!Iridescence.isIridescentItem(item.getItem()) && item.getOwner() instanceof net.minecraft.world.entity.LivingEntity le
                    && Iridescence.getPhase(le) != Iridescence.Phase.INITIAL) {
                    checkCollisionRecipes(serverLevel, item);
                }
            }
        }
    }
    
    private static void checkCollisionRecipes(ServerLevel level, ItemEntity itemEntity) {
        if (itemEntity.isRemoved()) {
            return;
        }
        var itemStack = itemEntity.getItem();
        Optional<CollisionCraftingRecipe> match = level.getRecipeManager()
            .getRecipeFor(MrqxRecipes.IRIDESCENCE_CRAFTING_TYPE.get(),
                new net.minecraft.world.SimpleContainer(itemStack), level);
        if (match.isEmpty()) {
            return;
        }
        
        var result = match.get().assemble(new net.minecraft.world.SimpleContainer(itemStack), level.registryAccess());
        var v = itemEntity.getDeltaMovement();
        var resultEntity = new ItemEntity(level, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(),
            result.copyWithCount(itemEntity.getItem().getCount()),
            -v.x, -v.y, -v.z);
        level.addFreshEntity(resultEntity);
        itemEntity.discard();
    }
}
