package net.zingscreatures2.world.entity.creature.birdzing;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.DyeColor;
import net.zingscreatures2.world.entity.creature.Creature;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;

public class Birdzing extends Creature {
    private static final DyeColor DEFAULT_COLOR = DyeColor.RED;

    // Class implementation goes here
    public Birdzing(final EntityType<? extends Birdzing> type, final Level level) {
        super(type, level);
        // Additional initialization code
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.25D, (i) -> i.is(ItemTags.BIRDZING_FOOD), false));
        this.goalSelector.addGoal(3, new LookAtEntityGoal(this, LivingEntity.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }
    
    public boolean isFood(final ItemStack stack) {
        return stack.is(ItemTags.BIRDZING_FOOD);
    }

}
