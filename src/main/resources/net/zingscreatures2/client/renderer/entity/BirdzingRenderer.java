package net.zingscreatures2.client.renderer.entity;

import net.minecraft.world.entity.AgeableMob;
import net.zingscreatures2.client.model.creature.birdzing.BirdzingModel;
import net.zingscreatures2.client.model.creature.birdzing.BabyBirdzingModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class BirdzingRenderer extends AgeableMobRenderer<Birdzing, BirdzingRenderState, AbstractBirdzingModel<Birdzing>> {
    public BirdzingRenderer(final EntityRendererProvider.Context context) {
        super(context, new BirdzingModel(context.bakeLayer(ModelLayers.BIRDZING)), new BabyBirdzingModel(context.bakeLayer(ModelLayers.BABY_BIRDZING)));
        this.addLayer(new BirdzingGenderLayer(this));
        this.addLayer(new BirdzingWingVariantLayer(this, context.getModelSet()));
        this.addLayer(new BirdzingArmorLayer(this, context.getEquipmentRenderer(), LayerType.BIRDZING_BODY, (state) -> state.bodyArmorItem, new BirdzingModel(context.bakeLayer(ModelLayers.BIRDZING_ARMOR)), (EntityModel)null, 2));
    }

    public Identifier getTextureLocation(final BirdzingRenderState state) {
        return new Identifier("zingscreatures2:textures/entity/creatures/class_common/birdzing/birdzing.png");
        GenderDifference gender = state.gender;
        if (gender == GenderDifference.MALE) {
            return new Identifier("zingscreatures2:textures/entity/creatures/class_common/birdzing/genders/male/birdzing_tail_m.png");
        } else if (gender == GenderDifference.FEMALE) {
            return new Identifier("zingscreatures2:textures/entity/creatures/class_common/birdzing/genders/female/birdzing_tail_f.png");
        } else {
            return new Identifier("zingscreatures2:textures/entity/creatures/class_common/birdzing/birdzing.png");
        }
    }

    public BirdzingRenderState getRenderState(final Birdzing entity) {
        return new BirdzingRenderState(entity.getWingVariant(), entity.getGender());
    }

    public void extractRenderState(final Birdzing entity, final BirdzingRenderState state) {
        state.isSitting = entity.isSitting();
        state.wingVariant = entity.getWingVariant();
        state.gender = entity.getGender();
    }

    static {
        BASE_LAYER = new ModelLayerLocation(new Identifier("zingscreatures2", "birdzing"), "main");
    }

    private static record ModelLayers(ModelLayerLocation BIRDZING, ModelLayerLocation BABY_BIRDZING, ModelLayerLocation BIRDZING_ARMOR) {
        public static final ModelLayerLocation BIRDZING = new ModelLayerLocation(new Identifier("zingscreatures2", "birdzing"), "main");
        public static final ModelLayerLocation BABY_BIRDZING = new ModelLayerLocation(new Identifier("zingscreatures2", "baby_birdzing"), "main");
        public static final ModelLayerLocation BIRDZING_ARMOR = new ModelLayerLocation(new Identifier("zingscreatures2", "birdzing_armor"), "main");
    }
}
