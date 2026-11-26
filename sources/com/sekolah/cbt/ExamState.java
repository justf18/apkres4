package com.sekolah.cbt;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ExamState {
    private static volatile boolean isExamActive;
    private static volatile String lastDetectedOverlayPackage;
    public static final ExamState INSTANCE = new ExamState();
    private static volatile String exitPassword = "adminsman120262027";
    public static final int $stable = 8;

    private ExamState() {
    }

    public final String getExitPassword() {
        return exitPassword;
    }

    public final String getLastDetectedOverlayPackage() {
        return lastDetectedOverlayPackage;
    }

    public final boolean isExamActive() {
        return isExamActive;
    }

    public final void resetAll() {
        isExamActive = false;
        exitPassword = "adminsman120262027";
        lastDetectedOverlayPackage = null;
    }

    public final void setExamActive(boolean z6) {
        isExamActive = z6;
    }

    public final void setExitPassword(String str) {
        AbstractC2326h.m5099e("<set-?>", str);
        exitPassword = str;
    }

    public final void setLastDetectedOverlayPackage(String str) {
        lastDetectedOverlayPackage = str;
    }
}
