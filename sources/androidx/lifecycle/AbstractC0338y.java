package androidx.lifecycle;

import androidx.fragment.app.C0253d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public abstract class AbstractC0338y {

    /* renamed from: c */
    public final C0253d f1802c;

    /* renamed from: d */
    public boolean f1803d;

    /* renamed from: e */
    public int f1804e = -1;

    /* renamed from: f */
    public final /* synthetic */ C0339z f1805f;

    public AbstractC0338y(C0339z c0339z, C0253d c0253d) {
        this.f1805f = c0339z;
        this.f1802c = c0253d;
    }

    /* renamed from: a */
    public final void m1051a(boolean z6) {
        if (z6 == this.f1803d) {
            return;
        }
        this.f1803d = z6;
        int i7 = z6 ? 1 : -1;
        C0339z c0339z = this.f1805f;
        int i8 = c0339z.f1809c;
        c0339z.f1809c = i7 + i8;
        if (!c0339z.f1810d) {
            c0339z.f1810d = true;
            while (true) {
                try {
                    int i9 = c0339z.f1809c;
                    if (i8 == i9) {
                        break;
                    } else {
                        i8 = i9;
                    }
                } finally {
                    c0339z.f1810d = false;
                }
            }
        }
        if (this.f1803d) {
            c0339z.m1054c(this);
        }
    }

    /* renamed from: g */
    public abstract boolean mo1016g();

    /* renamed from: f */
    public void mo1015f() {
    }
}
