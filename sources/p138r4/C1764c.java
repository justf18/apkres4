package p138r4;

import android.graphics.Typeface;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.c */
/* loaded from: classes.dex */
public final class C1764c {

    /* renamed from: a */
    public final /* synthetic */ int f7547a;

    /* renamed from: b */
    public final /* synthetic */ C1766d f7548b;

    public /* synthetic */ C1764c(C1766d c1766d, int i7) {
        this.f7547a = i7;
        this.f7548b = c1766d;
    }

    /* renamed from: a */
    public final void m4059a(Typeface typeface) {
        switch (this.f7547a) {
            case 0:
                C1766d c1766d = this.f7548b;
                if (c1766d.m4072m(typeface)) {
                    c1766d.m4068i(false);
                    break;
                }
                break;
            default:
                C1766d c1766d2 = this.f7548b;
                if (c1766d2.m4074o(typeface)) {
                    c1766d2.m4068i(false);
                    break;
                }
                break;
        }
    }
}
