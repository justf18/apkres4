package p156u0;

import android.view.KeyEvent;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u0.b */
/* loaded from: classes.dex */
public final class C1971b {

    /* renamed from: a */
    public final KeyEvent f7950a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1971b) {
            return AbstractC2326h.m5095a(this.f7950a, ((C1971b) obj).f7950a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7950a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f7950a + ')';
    }
}
