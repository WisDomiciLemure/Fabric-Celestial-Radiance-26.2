package net.wisdomicilemure.celestialradiance.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.function.Consumer;

public interface EffectApplier {


    //Trying to make an item that applies an effect on use
    //Maybe look to totem of undying as reference?
    //Just realized that i can make an item that shoots a projectile that applies the effect,
    // like a bow shooting a potion arrow


    //Yep, just reference an arrow


    /*
    public void forEachEffect(final Consumer<MobEffectInstance> consumer, final float durationScale) {
        if (this.potion.isPresent()) {
            for (MobEffectInstance effect : this.potion.get().value().getEffects()) {
                consumer.accept(effect.withScaledDuration(durationScale));
            }
        }

        for (MobEffectInstance effect : this.customEffects) {
            consumer.accept(effect.withScaledDuration(durationScale));
        }
    }


    public void applyToLivingEntity(final LivingEntity entity, final float durationScale) {
        if (entity.level() instanceof ServerLevel serverLevel) {
            Player player = entity instanceof Player playerEntity ? playerEntity : null;
            this.forEachEffect(effect -> {
                if (effect.getEffect().value().isInstantaneous()) {
                    effect.getEffect().value().applyInstantaneousEffect(serverLevel, player, player, entity, effect.getAmplifier(), 1.0);
                } else {
                    entity.addEffect(effect);
                }
            }, durationScale);
        }
    }

     */

}
