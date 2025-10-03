package com.wadehelquist.nownify;

public class DifficultyCalculator {

    /**
     * Calculate difficulty level with emoji based on 0-11 scale
     * @param difficultyLevel The difficulty level (0.0 to 11.0+)
     * @return DifficultyLevel object with emoji and description
     */
    public DifficultyLevel calculateDifficulty(double difficultyLevel) {
        // Level 11.0 or higher uses Wizard emoji (including 11.2, 15.1, etc.)
        if (difficultyLevel >= 11.0) {
            return new DifficultyLevel(
                String.format("%.1f", difficultyLevel),
                "🧙",
                "Wizard",
                "Transcendent mastery - effortless, magical-seeming fluency"
            );
        }
        
        // Clamp the level to 0-10 range for emoji selection
        int levelInt = (int) Math.floor(Math.max(0, Math.min(10, difficultyLevel)));
        
        // Map levels 0-10 to emojis (11.0+ handled above)
        switch (levelInt) {
            case 0:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "😴",
                    "Sleeping",
                    "You're \"asleep\" to Spanish - haven't started yet"
                );
            case 1:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🚶",
                    "Walking",
                    "Taking first deliberate steps with basic phrases"
                );
            case 2:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🏃",
                    "Running",
                    "Moving faster, forming complete sentences with effort"
                );
            case 3:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🚲",
                    "Bike",
                    "Using grammar as a \"tool\" to communicate more efficiently"
                );
            case 4:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🛵",
                    "Moped",
                    "First taste of conversational \"power\" with less mental strain"
                );
            case 5:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🚗",
                    "Car",
                    "Independence! You can navigate everyday conversations freely"
                );
            case 6:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🚁",
                    "Helicopter",
                    "New dimension - hovering between past, present, future easily"
                );
            case 7:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "✈️",
                    "Airplane",
                    "Major leap - telling long stories, \"traveling\" far in conversation"
                );
            case 8:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🚀",
                    "Rocket",
                    "Breakthrough! Expressing complex opinions and abstract ideas"
                );
            case 9:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🛰️",
                    "Satellite",
                    "Orbital view - seeing the whole language landscape with precision"
                );
            case 10:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "🧙",
                    "Wizard",
                    "Transcendent mastery - effortless, magical-seeming fluency"
                );
            default:
                return new DifficultyLevel(
                    String.format("%.1f", difficultyLevel),
                    "❓",
                    "Unknown",
                    "Unknown difficulty level"
                );
        }
    }
    
    /**
     * Get the display string in format "number.number emoji"
     * @param difficultyLevel The difficulty level (0.0 to 11.0+)
     * @return Formatted string like "4.2🚗"
     */
    public String getDisplayString(double difficultyLevel) {
        DifficultyLevel level = calculateDifficulty(difficultyLevel);
        return level.getLevel() + level.getEmoji();
    }
}