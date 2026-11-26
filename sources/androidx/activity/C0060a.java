package androidx.activity;

import android.window.BackEvent;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.a */
/* loaded from: classes.dex */
public final class C0060a {

    /* renamed from: a */
    public static final C0060a f121a = new C0060a();

    /* renamed from: a */
    public final BackEvent m130a(float f7, float f8, float f9, int i7) {
        return new BackEvent(f7, f8, f9, i7);
    }

    /* renamed from: b */
    public final float m131b(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        return backEvent.getProgress();
    }

    /* renamed from: c */
    public final int m132c(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        return backEvent.getSwipeEdge();
    }

    /* renamed from: d */
    public final float m133d(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        return backEvent.getTouchX();
    }

    /* renamed from: e */
    public final float m134e(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        return backEvent.getTouchY();
    }
}
