package com.cennetmod.core.anim;

import java.util.Objects;

public final class FirstIntroLockGuard {
    public record IntroRecord(String animationId, String sha256, double durationSeconds, int frameCount, int playbackOrder) {}

    private final IntroRecord lockedRecord;
    private boolean introCompleted = false;

    public FirstIntroLockGuard(IntroRecord lockedRecord) {
        this.lockedRecord = Objects.requireNonNull(lockedRecord);
    }

    public boolean isIntroLockedActive() {
        return !introCompleted;
    }

    public void markIntroFinished(String finishedAnimId) {
        if (lockedRecord.animationId().equals(finishedAnimId)) {
            this.introCompleted = true;
        }
    }

    public boolean canActivateController(AnimPriority requested) {
        return introCompleted || requested == AnimPriority.FIRST_INTRO_LOCKED;
    }

    public IntroRecord getLockedRecord() {
        return lockedRecord;
    }
}
