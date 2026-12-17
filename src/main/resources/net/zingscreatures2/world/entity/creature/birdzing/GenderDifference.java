package net.zingscreatures2.world.entity.creature.birdzing;

import java.util.function.IntFunction;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.ByIdMap.OutOfBoundsStrategy;

public enum GenderDifference {
    MALE(0),
    FEMALE(1);

    private static final IntFunction<GenderDifference> BY_ID = ByIdMap.continuous(GenderDifference::getId, values(), OutOfBoundsStrategy.WRAP);
    private final int id;

    private GenderDifference(final int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public static GenderDifference byId(final int id) {
        return BY_ID.apply(id);
    }
}
