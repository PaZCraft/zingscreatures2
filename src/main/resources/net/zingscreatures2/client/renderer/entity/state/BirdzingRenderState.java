package net.zingscreatures2.client.renderer.entity.state;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import org.jspecify.annotations.Nullable;
import net.zingscreatures2.world.entity.creature.birdzing.GenderDifference;

public class BirdzingRenderState {
    private static final Identifier BASE_LAYER = new Identifier("zingscreatures2:textures/entity/creatures/class_common/birdzing/birdzing.png");
    public @Nullable DyeColor wingVariant;
    public GenderDifference gender;

    public BirdzingRenderState(@Nullable DyeColor wingVariant, GenderDifference gender) {
        this.wingVariant = wingVariant;
        this.gender = gender;
    }

}
