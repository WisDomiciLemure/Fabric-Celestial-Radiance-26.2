package net.wisdomicilemure.celestialradiance.entity.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import net.wisdomicilemure.celestialradiance.entity.custom.SpiritWarriorEntity;


//Do this After modjam; no time to figure out

@Environment(EnvType.CLIENT)
public class SpiritWarriorRenderer//<T extends SipritWarriorEntity, S extends SipritWarriorRenderState, M extends SipritWarriorModel> extends HumanoidMobRenderer<T, S, M>
{

/*
    public SpiritWarriorRenderer(EntityRendererProvider.Context context, SipritWarriorModel model, float shadow) {
        super(context, model, shadow);
    }

    @Override
    public Identifier getTextureLocation(SipritWarriorRenderState state) {
        return null;
    }

    @Override
    public SipritWarriorRenderState createRenderState() {
        return null;
    }

 */
}
