package com.zing.zinglib.genre;

import java.util.Arrays;
import java.util.Optional;

public enum GameGenre {
    RPG("rpg"),
    SCI_FI("sci_fi"),
    STEAMPUNK("steampunk"),
    HORROR("horror"),
    ACTION("action"),
    PLATFORM("platform"),
    SHOOTER("shooter"),
    FIGHTING("fighting"),
    BEAT_EM_UP("beat_em_up"),
    STEALTH("stealth"),
    SURVIVAL("survival"),
    RHYTHM("rhythm"),
    BATTLE_ROYALE("battle_royale"),
    SIMULATION("simulation"),
    ACTION_ADVENTURE("action_adventure"),
    STRATEGY("strategy"),
    PUZZLE("puzzle"),
    ADVENTURE("adventure"),
    SURVIVAL_HORROR("survival_horror"),
    METROIDVANIA("metroidvania"),
    TEXT_ADVENTURE("text_adventure"),
    GRAPHIC_ADVENTURE("graphic_adventure"),
    VISUAL_NOVEL("visual_novel"),
    INTERACTIVE_MOVIE("interactive_movie"),
    BREAKOUT_CLONE_GAME("breakout_clone_game"),
    TOWER_DEFENSE("tower_defense"),
    LOGICAL_GAME("logical_game"),
    PHYSICS_BASED_GAME("physics_based_game"),
    PROGRAMMING_GAME("programming_game"),
    PUZZLE_PLATFORMER("puzzle_platformer"),
    HIDDEN_OBJECT_GAME("hidden_object_game"),
    REVEAL_THE_PICTURE_GAME("reveal_the_picture_game"),
    TILE_MATCHING_GAME("tile_matching_game"),
    TRADITIONAL_CARD_GAME("traditional_card_game"),
    COLLECTIBLE_CARD_GAME("collectible_card_game"),
    MMORPG("mmorpg"),
    STRATEGY_RPG("strategy_rpg"),
    TACTICAL_RPG("tactical_rpg"),
    SPORTS("sports"),
    RACING("racing"),
    VANILLA_PLUS("vanilla_plus");

    private final String id;

    GameGenre(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public static Optional<GameGenre> byId(String id) {
        return Arrays.stream(values())
                .filter(genre -> genre.id.equalsIgnoreCase(id))
                .findFirst();
    }
}
