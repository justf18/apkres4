package p001a0;

import androidx.emoji2.text.C0241u;
import java.util.Arrays;
import p012b2.C0482g0;
import p101m5.AbstractC1444j;
import p187z.C2267r1;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.x */
/* loaded from: classes.dex */
public final class C0024x {

    /* renamed from: b */
    public int f49b;

    /* renamed from: d */
    public int f51d;

    /* renamed from: f */
    public int f53f;

    /* renamed from: g */
    public int f54g;

    /* renamed from: h */
    public int f55h;

    /* renamed from: a */
    public AbstractC0022v[] f48a = new AbstractC0022v[16];

    /* renamed from: c */
    public int[] f50c = new int[16];

    /* renamed from: e */
    public Object[] f52e = new Object[16];

    /* renamed from: a */
    public static final int m103a(C0024x c0024x, int i7) {
        c0024x.getClass();
        if (i7 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i7);
    }

    /* renamed from: b */
    public final void m104b() {
        this.f49b = 0;
        this.f51d = 0;
        AbstractC1444j.m3476b0(this.f52e, 0, this.f53f);
        this.f53f = 0;
    }

    /* renamed from: c */
    public final void m105c(C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        int i7;
        if (m107e()) {
            C0023w c0023w = new C0023w();
            c0023w.f47d = this;
            C0024x c0024x = (C0024x) c0023w.f47d;
            do {
                AbstractC0022v abstractC0022v = c0024x.f48a[c0023w.f44a];
                AbstractC2326h.m5096b(abstractC0022v);
                abstractC0022v.mo96a(c0023w, c0241u, c2267r1, c0482g0);
                int i8 = c0023w.f44a;
                if (i8 >= c0024x.f49b) {
                    break;
                }
                AbstractC0022v abstractC0022v2 = c0024x.f48a[i8];
                AbstractC2326h.m5096b(abstractC0022v2);
                c0023w.f45b += abstractC0022v2.f42a;
                c0023w.f46c += abstractC0022v2.f43b;
                i7 = c0023w.f44a + 1;
                c0023w.f44a = i7;
            } while (i7 < c0024x.f49b);
        }
        m104b();
    }

    /* renamed from: d */
    public final boolean m106d() {
        return this.f49b == 0;
    }

    /* renamed from: e */
    public final boolean m107e() {
        return this.f49b != 0;
    }

    /* renamed from: f */
    public final AbstractC0022v m108f() {
        AbstractC0022v abstractC0022v = this.f48a[this.f49b - 1];
        AbstractC2326h.m5096b(abstractC0022v);
        return abstractC0022v;
    }

    /* renamed from: g */
    public final void m109g(AbstractC0022v abstractC0022v) {
        int i7 = abstractC0022v.f42a;
        int i8 = abstractC0022v.f43b;
        if (i7 == 0 && i8 == 0) {
            m110h(abstractC0022v);
            return;
        }
        throw new IllegalArgumentException(("Cannot push " + abstractC0022v + " without arguments because it expects " + i7 + " ints and " + i8 + " objects.").toString());
    }

    /* renamed from: h */
    public final void m110h(AbstractC0022v abstractC0022v) {
        this.f54g = 0;
        this.f55h = 0;
        int i7 = this.f49b;
        AbstractC0022v[] abstractC0022vArr = this.f48a;
        if (i7 == abstractC0022vArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractC0022vArr, i7 + (i7 > 1024 ? 1024 : i7));
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f48a = (AbstractC0022v[]) objArrCopyOf;
        }
        int i8 = this.f51d;
        int i9 = abstractC0022v.f42a;
        int i10 = abstractC0022v.f43b;
        int i11 = i8 + i9;
        int[] iArr = this.f50c;
        int length = iArr.length;
        if (i11 > length) {
            int i12 = length + (length > 1024 ? 1024 : length);
            if (i12 >= i11) {
                i11 = i12;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f50c = iArrCopyOf;
        }
        int i13 = this.f53f + i10;
        Object[] objArr = this.f52e;
        int length2 = objArr.length;
        if (i13 > length2) {
            int i14 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i14 >= i13) {
                i13 = i14;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i13);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf2);
            this.f52e = objArrCopyOf2;
        }
        AbstractC0022v[] abstractC0022vArr2 = this.f48a;
        int i15 = this.f49b;
        this.f49b = i15 + 1;
        abstractC0022vArr2[i15] = abstractC0022v;
        this.f51d += abstractC0022v.f42a;
        this.f53f += i10;
    }
}
