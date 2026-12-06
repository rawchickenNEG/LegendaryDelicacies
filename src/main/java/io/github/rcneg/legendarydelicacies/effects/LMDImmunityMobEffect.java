package io.github.rcneg.legendarydelicacies.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

public class LMDImmunityMobEffect extends LMDMobEffect {
    private final List<MobEffect> immuneEffects;
    public LMDImmunityMobEffect(MobEffectCategory p_19451_, int p_19452_, List<MobEffect> immuneEffects) {
        super(p_19451_, p_19452_);
        this.immuneEffects = immuneEffects;
    }

    public void applyEffectTick(LivingEntity entity, int amplifier) {
        for(MobEffect removing : immuneEffects){
            entity.removeEffect(removing);
            if (entity.hasEffect(removing)) {
                entity.getActiveEffectsMap().remove(removing);
            }
        }
    }

    public List<MobEffect> getImmuneEffects(){
        return immuneEffects;
    }
}
