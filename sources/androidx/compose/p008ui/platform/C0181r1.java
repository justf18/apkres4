package androidx.compose.p008ui.platform;

import android.view.MotionEvent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.r1 */
/* loaded from: classes.dex */
public final class C0181r1 {

    /* renamed from: a */
    public static final C0181r1 f889a = new C0181r1();

    /* renamed from: a */
    public final boolean m619a(MotionEvent motionEvent, int i7) {
        float rawX = motionEvent.getRawX(i7);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        float rawY = motionEvent.getRawY(i7);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
