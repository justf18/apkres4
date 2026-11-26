package com.sekolah.cbt;

import android.accessibilityservice.AccessibilityService;
import android.content.SharedPreferences;
import android.view.accessibility.AccessibilityEvent;
import java.util.Locale;
import p063h6.AbstractC0970d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class CbtAccessibilityService extends AccessibilityService {
    @Override // android.accessibilityservice.AccessibilityService
    public final void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String string;
        ExamState examState = ExamState.INSTANCE;
        String lowerCase = null;
        if (examState.isExamActive()) {
            SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
            AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
            if (!sharedPreferences.getBoolean("is_exam_finished", false)) {
                if (accessibilityEvent == null || accessibilityEvent.getEventType() != 32) {
                    return;
                }
                CharSequence packageName = accessibilityEvent.getPackageName();
                if (packageName != null && (string = packageName.toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    AbstractC2326h.m5098d("toLowerCase(...)", lowerCase);
                }
                if (lowerCase == null || lowerCase.length() == 0) {
                    return;
                }
                String packageName2 = getPackageName();
                AbstractC2326h.m5098d("getPackageName(...)", packageName2);
                String lowerCase2 = packageName2.toLowerCase(Locale.ROOT);
                AbstractC2326h.m5098d("toLowerCase(...)", lowerCase2);
                if (lowerCase.equals(lowerCase2) || AbstractC0970d.m2716u0(lowerCase, "launcher", false) || AbstractC0970d.m2716u0(lowerCase, "home", false) || AbstractC0970d.m2716u0(lowerCase, "systemui", false) || AbstractC0970d.m2716u0(lowerCase, "android", false) || AbstractC0970d.m2716u0(lowerCase, "keyguard", false) || AbstractC0970d.m2716u0(lowerCase, "inputmethod", false) || AbstractC0970d.m2716u0(lowerCase, "miui.securitycenter", false) || AbstractC0970d.m2716u0(lowerCase, "samsung.android.game", false)) {
                    return;
                }
                examState.setLastDetectedOverlayPackage(lowerCase);
                return;
            }
        }
        examState.setLastDetectedOverlayPackage(null);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public final void onInterrupt() {
        ExamState.INSTANCE.setLastDetectedOverlayPackage(null);
    }
}
