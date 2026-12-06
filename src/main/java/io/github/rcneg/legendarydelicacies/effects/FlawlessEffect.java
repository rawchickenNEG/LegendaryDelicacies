package io.github.rcneg.legendarydelicacies.effects;

import io.github.rcneg.legendarydelicacies.config.Config;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class FlawlessEffect extends LMDMobEffect {
    public FlawlessEffect(MobEffectCategory p_19451_, int p_19452_) {
        super(p_19451_, p_19452_);
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        for(MobEffectInstance removingIns : entity.getActiveEffects()){
            MobEffect removing = removingIns.getEffect();
            if(removing.getCategory() == MobEffectCategory.HARMFUL && !Config.flawlessBlacklistEffects.contains(removing)){
                entity.removeEffect(removing);
                if (entity.hasEffect(removing)) {
                    entity.getActiveEffectsMap().remove(removing);
                }
            }
        }
    }
}
