package net.zingscreatures2.client.renderer.entity;

import net.minecraft.world.entity.AgeableMob;
import net.zingscreatures2.client.model.creature.birdzing.BirdzingModel;
import net.zingscreatures2.client.renderer.entity.state.BirdzingRenderState;
import net.zingscreatures2.world.entity.creature.birdzing.Birdzing;
import net.zingscreatures2.client.model.creature.birdzing.BabyBirdzingModel;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import org.jspecify.annotations.Nullable;
import net.zingscreatures2.world.entity.creature.birdzing.GenderDifference;

public class BirdzingRenderer<T extends Birdzing> extends MobRenderer<T, BirdzingRenderer.BirdzingRenderState, BirdzingModel> {
    private final Identifier BASE_LAYER = Identifier.parse("zingscreatures2:textures/entity/creatures/class_common/birdzing/birdzing.png");
    }

    public Identifier getTextureLocation(final BirdzingRenderState state) {
        super(context, new AnimatedModel(context.bakeLayer(BirdzingModel)))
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
