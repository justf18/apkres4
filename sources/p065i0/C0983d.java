package p065i0;

import java.util.Arrays;
import java.util.HashMap;
import p010b0.C0412d;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.d */
/* loaded from: classes.dex */
public final class C0983d extends C0982c {

    /* renamed from: o */
    public final C0982c f5538o;

    /* renamed from: p */
    public boolean f5539p;

    public C0983d(int i7, C0990k c0990k, InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, C0982c c0982c) {
        super(i7, c0990k, interfaceC2210c, interfaceC2210c2);
        this.f5538o = c0982c;
        c0982c.mo2734k();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        if (this.f5546c) {
            return;
        }
        super.mo2733c();
        if (this.f5539p) {
            return;
        }
        this.f5539p = true;
        this.f5538o.mo2735l();
    }

    @Override // p065i0.C0982c
    /* renamed from: v */
    public final AbstractC0836a mo2738v() {
        C0982c c0982c = this.f5538o;
        if (c0982c.f5537m || c0982c.f5546c) {
            return new C0987h();
        }
        C0412d c0412d = this.f5532h;
        int i7 = this.f5545b;
        HashMap mapM2766c = c0412d != null ? AbstractC0992m.m2766c(c0982c, this, c0982c.mo2755e()) : null;
        Object obj = AbstractC0992m.f5565b;
        synchronized (obj) {
            try {
                AbstractC0992m.m2767d(this);
                if (c0412d == null || c0412d.f2321c == 0) {
                    m2753a();
                } else {
                    AbstractC0836a abstractC0836aM2749x = m2749x(this.f5538o.mo2754d(), mapM2766c, this.f5538o.mo2755e());
                    if (!abstractC0836aM2749x.equals(C0988i.f5548a)) {
                        return abstractC0836aM2749x;
                    }
                    C0412d c0412dMo2748w = this.f5538o.mo2748w();
                    if (c0412dMo2748w != null) {
                        c0412dMo2748w.m1423a(c0412d);
                    } else {
                        this.f5538o.mo2751z(c0412d);
                        this.f5532h = null;
                    }
                }
                if (this.f5538o.mo2754d() < i7) {
                    this.f5538o.m2747u();
                }
                C0982c c0982c2 = this.f5538o;
                c0982c2.mo2758r(c0982c2.mo2755e().m2760b(i7).m2759a(this.f5534j));
                this.f5538o.m2750y(i7);
                C0982c c0982c3 = this.f5538o;
                int i8 = this.f5547d;
                this.f5547d = -1;
                if (i8 >= 0) {
                    int[] iArr = c0982c3.f5535k;
                    AbstractC2326h.m5099e("<this>", iArr);
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i8;
                    c0982c3.f5535k = iArrCopyOf;
                } else {
                    c0982c3.getClass();
                }
                C0982c c0982c4 = this.f5538o;
                C0990k c0990k = this.f5534j;
                c0982c4.getClass();
                synchronized (obj) {
                    c0982c4.f5534j = c0982c4.f5534j.m2762d(c0990k);
                    C0982c c0982c5 = this.f5538o;
                    int[] iArr2 = this.f5535k;
                    c0982c5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c0982c5.f5535k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            AbstractC2326h.m5096b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c0982c5.f5535k = iArr2;
                    }
                }
                this.f5537m = true;
                if (!this.f5539p) {
                    this.f5539p = true;
                    this.f5538o.mo2735l();
                }
                return C0988i.f5548a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
