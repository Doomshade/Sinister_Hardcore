package cz.sinister.hardcore;

/**
 * @author Jakub Šmrha
 * @version 0.1
 * @since 26.12.2025
 */
public class Config {
    private DeathMessageSection deathMessageSection = new DeathMessageSection();
    private MaxLevelMessageSection maxLevelMessageSection = new MaxLevelMessageSection();

    public DeathMessageSection getDeathMessageSection() {
        return deathMessageSection;
    }

    public void setDeathMessageSection(DeathMessageSection deathMessageSection) {
        this.deathMessageSection = deathMessageSection;
    }

    public MaxLevelMessageSection getMaxLevelMessageSection() {
        return maxLevelMessageSection;
    }

    public void setMaxLevelMessageSection(MaxLevelMessageSection maxLevelMessageSection) {
        this.maxLevelMessageSection = maxLevelMessageSection;
    }

    public static class DeathMessageSection {
        private boolean enabled = false;
        private String deathByMobMessage = "";
        private String deathByPlayerMessage = "";
        private String deathByFallDamageMessage = "";
        private String deathByEnviornmentMessage = "";

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getDeathByMobMessage() {
            return deathByMobMessage;
        }

        public void setDeathByMobMessage(String deathByMobMessage) {
            this.deathByMobMessage = deathByMobMessage;
        }

        public String getDeathByPlayerMessage() {
            return deathByPlayerMessage;
        }

        public void setDeathByPlayerMessage(String deathByPlayerMessage) {
            this.deathByPlayerMessage = deathByPlayerMessage;
        }

        public String getDeathByFallDamageMessage() {
            return deathByFallDamageMessage;
        }

        public void setDeathByFallDamageMessage(String deathByFallDamageMessage) {
            this.deathByFallDamageMessage = deathByFallDamageMessage;
        }

        public String getDeathByEnviornmentMessage() {
            return deathByEnviornmentMessage;
        }

        public void setDeathByEnviornmentMessage(String deathByEnviornmentMessage) {
            this.deathByEnviornmentMessage = deathByEnviornmentMessage;
        }
    }

    public static class MaxLevelMessageSection {
        private boolean enabled = false;
        private int maxLevel = 0;
        private String message = "";

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public int getMaxLevel() {
            return maxLevel;
        }

        public void setMaxLevel(int maxLevel) {
            this.maxLevel = maxLevel;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
