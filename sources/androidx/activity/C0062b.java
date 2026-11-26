package androidx.activity;

import android.window.BackEvent;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.b */
/* loaded from: classes.dex */
public final class C0062b {

    /* renamed from: a */
    public final float f129a;

    /* renamed from: b */
    public final float f130b;

    /* renamed from: c */
    public final float f131c;

    /* renamed from: d */
    public final int f132d;

    public C0062b(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        C0060a c0060a = C0060a.f121a;
        float fM133d = c0060a.m133d(backEvent);
        float fM134e = c0060a.m134e(backEvent);
        float fM131b = c0060a.m131b(backEvent);
        int iM132c = c0060a.m132c(backEvent);
        this.f129a = fM133d;
        this.f130b = fM134e;
        this.f131c = fM131b;
        this.f132d = iM132c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f129a + ", touchY=" + this.f130b + ", progress=" + this.f131c + ", swipeEdge=" + this.f132d + '}';
    }
}
