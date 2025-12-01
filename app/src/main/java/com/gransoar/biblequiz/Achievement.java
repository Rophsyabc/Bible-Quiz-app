package com.gransoar.biblequiz;

public class Achievement {
    private String id;
    private String title;
    private String description;
    private String icon;
    private int targetValue;
    private boolean isUnlocked;
    private int currentProgress;
    
    public Achievement(String id, String title, String description, String icon, int targetValue) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.icon = icon;
        this.targetValue = targetValue;
        this.isUnlocked = false;
        this.currentProgress = 0;
    }
    
    public String getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public int getTargetValue() {
        return targetValue;
    }
    
    public boolean isUnlocked() {
        return isUnlocked;
    }
    
    public void setUnlocked(boolean unlocked) {
        isUnlocked = unlocked;
    }
    
    public int getCurrentProgress() {
        return currentProgress;
    }
    
    public void setCurrentProgress(int progress) {
        this.currentProgress = progress;
    }
    
    public int getProgressPercentage() {
        if (targetValue == 0) return 0;
        return Math.min(100, (currentProgress * 100) / targetValue);
    }
}
