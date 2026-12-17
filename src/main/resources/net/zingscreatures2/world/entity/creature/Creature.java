package net.zingscreatures2.world.entity.creature;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
// GUIDE: 
    // This is based on real-world animal behavior and can be adjusted for gameplay balance. I wanted creatures to have a more realistic behavior and interaction with the world, so I added these properties to the Creature class. This allows for more complex AI and interactions between creatures, as well as with the player and the environment.
    // For example, creatures can have specific breeding grounds, and different groups of the same species can fight for territory. This adds depth to the ecosystem and makes the world feel more alive and dynamic.
    // The properties can also be used to influence the creature's AI behavior, such as how they interact with other creatures, how they respond to threats, and how they find food and mates. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    // All creatures in this group will have the following properties:
    // - Can breed naturally
    // - Cannot despawn naturally
    // - Can be upgraded with armor and equipment
    // - Can have special abilities and attacks
    // - Can have nests, burrows, or dens
    // - Can have seasonal behavior and migration patterns
    // - Can have different social structures and hierarchies
    // - Can have different diets and food preferences
    // - Can have different habitats and environmental preferences
    // - Can have different properties such as texture (leather, fur, scales, feathers), color (camouflage, warning colors), size (small, medium, large), shape (quadrupedal, bipedal, serpentine, etc.), movement (walking, flying, swimmming), weaponry (claws, teeth, horns, stingers), reproduction (egg-laying, live birth), temperature regulation (cold-blooded, warm-blooded), and other factors that can influence their behavior and interactions with the world.
// Notes:
    // The Elemental Classes & Categories that cannot be in this group are the following; Classic Class (due to being based on Classic Minecraft Mob behavior similar to early Minecraft versions & legacy console edition), Humanoids (due to being based on humanoid behavior and interactions), and Player-based Humanoids (due to being based on player-like behavior and interactions). These classes have their own unique behaviors and interactions that are not compatible with the Creature class.
    // This class will not be used for the vanilla mobs in Minecraft, as there are plans for a separate mod that will add more realistic animal behavior and interactions to the vanilla mobs. This mod will focus on enhancing the existing mobs in Minecraft, rather than adding new creatures. The Creature class is intended for use with the Zings Creatures 2 mod, which adds a variety of new creatures with unique behaviors and interactions.
    // NOT FINAL: The Creature class is still a work in progress and may be subject to change as the mod development progresses. Additional properties and behaviors may be added in the future to enhance the realism and complexity of the creatures in the mod. Feedback from players and testers will be taken into consideration when making changes to the Creature class and its associated behaviors.
public abstract class Creature extends AgeableMob {
    protected static final int OFFSPRING_GROWTH_TIME = 24000; // 20 minutes in ticks
    private static final boolean CAN_BREED_NATURALLY = true;
    // Breed naturally means a creature can breed with another creature of the same species without player intervention. This is based on real-world animal behavior, where creatures will seek out mates and reproduce naturally. This property can be used to influence the creature's AI behavior, such as how they find mates and how they interact with other creatures during the breeding process.
    private static final boolean WILD_LOVE_MODE_PAUSED = false;
    // Wild love mode paused means that the creature's breeding behavior is temporarily disabled, and they will not seek out mates or reproduce. This can be used to simulate seasonal breeding patterns, where creatures only breed during certain times of the year. This property can also be used to influence the creature's AI behavior, such as how they interact with other creatures during the breeding season. Also used to add parenting and nurturing behaviors, where creatures will care for their offspring and protect them from predators, until they are old enough to fend for themselves. This can be used to create more complex and dynamic interactions between creatures and their environment, as well as with the player.
    // If the parents or parent had failed to protect their offspring, it can either reactivate the wild love mode paused property, or it can be used to influence the creature's AI behavior, such as how they interact with other creatures and how they respond to threats. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    private static final boolean HAS_GENDER_DIFFERENCE = true;
    // Gender difference means that the creature has distinct male and female forms, which can influence their behavior and interactions with other creatures. This property can be used to influence the creature's AI behavior, such as how they find mates and how they interact with other creatures during the breeding process. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    // It is also used to allow the player to identify the gender of the creature, which can influence their interactions with the creature and their ability to breed them. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    private static final boolean CAN_BE_TAMED = true;
    // Can be tamed means that the creature can be domesticated and trained by the player, which can influence their behavior and interactions with the player.
    // If the creatures is tamed, the breeding behavior, and other wild behaviors will be disabled, and the creature will only interact with the player and other tamed creatures. It also sets the age growth time and other properties to match vanilla Minecraft mob behavior instead the Creature class behavior. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    private static final boolean IS_TERRITORIAL = true;
    // Is territorial means that the creature will defend its territory from other creatures, which can influence their behavior and interactions with other creatures. This property can be used to influence the creature's AI behavior, such as how they interact with other creatures and how they respond to threats. This can lead to emergent gameplay where players can observe and interact with the creatures in a more meaningful way.
    private static final boolean CAN_FORM_SOCIAL_GROUPS = true;
    private static final boolean HAS_SEASONAL_BEHAVIOR = true;
    private static final boolean CAN_MIGRATE = true;
    private static final boolean HAS_BREEDING_GROUNDS = true;
    private static final boolean DIFFERENT_GROUPS_FIGHT_FOR_TERRITORY = true;
    // Additional creature-specific properties can be added here (e.g., habitat preferences, diet, etc.)
    private static final java.util.List<String> BREEDING_GROUNDS = java.util.List.of("forest", "plains", "mountains");
    private static final java.util.List<String> FOOD_PREFERENCES = java.util.List.of("berries", "seeds", "insects");
    private static final int TERRITORY_SIZE = 100; // in blocks
    private static final int SOCIAL_GROUP_SIZE = 5; // number of creatures in a social group
    private static final int MAX_GROUP_SIZE = 10; // maximum number of creatures in a group
    // Also adds additional properties for AI behavior, such as aggression levels, fear responses, and social hierarchy within groups. These properties can be used to create more complex and dynamic interactions between creatures and their environment.
    // Alongside hunger, thirst, energy, randomized attributes, hierarchy, personality, weight, size, sleep, and other factors that can influence the creature's behavior and interactions with the world. These properties can be used to create a more immersive and realistic ecosystem, where creatures have their own unique behaviors and interactions with each other and the environment.
    // Cooldowns for breeding, hunting, foraging, sleeping, and other behaviors can also be added to create a more dynamic and realistic ecosystem. These cooldowns can be influenced by various factors, such as the creature's age, health, hunger, thirst, energy, and environmental conditions. This allows for more complex and emergent gameplay, where players can observe and interact with the creatures in a more meaningful way.
    public Creature(EntityType<? extends AgeableMob> type, Level level) {
        super(type, level);
    }

}
