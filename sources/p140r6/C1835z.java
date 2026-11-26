package p140r6;

import p101m5.AbstractC1444j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.z */
/* loaded from: classes.dex */
public final class C1835z {

    /* renamed from: a */
    public final byte[] f7756a;

    /* renamed from: b */
    public int f7757b;

    /* renamed from: c */
    public int f7758c;

    /* renamed from: d */
    public boolean f7759d;

    /* renamed from: e */
    public final boolean f7760e;

    /* renamed from: f */
    public C1835z f7761f;

    /* renamed from: g */
    public C1835z f7762g;

    public C1835z() {
        this.f7756a = new byte[8192];
        this.f7760e = true;
        this.f7759d = false;
    }

    /* renamed from: a */
    public final C1835z m4186a() {
        C1835z c1835z = this.f7761f;
        if (c1835z == this) {
            c1835z = null;
        }
        C1835z c1835z2 = this.f7762g;
        AbstractC2326h.m5096b(c1835z2);
        c1835z2.f7761f = this.f7761f;
        C1835z c1835z3 = this.f7761f;
        AbstractC2326h.m5096b(c1835z3);
        c1835z3.f7762g = this.f7762g;
        this.f7761f = null;
        this.f7762g = null;
        return c1835z;
    }

    /* renamed from: b */
    public final void m4187b(C1835z c1835z) {
        AbstractC2326h.m5099e("segment", c1835z);
        c1835z.f7762g = this;
        c1835z.f7761f = this.f7761f;
        C1835z c1835z2 = this.f7761f;
        AbstractC2326h.m5096b(c1835z2);
        c1835z2.f7762g = c1835z;
        this.f7761f = c1835z;
    }

    /* renamed from: c */
    public final C1835z m4188c() {
        this.f7759d = true;
        return new C1835z(this.f7756a, this.f7757b, this.f7758c, true, false);
    }

    /* renamed from: d */
    public final void m4189d(C1835z c1835z, int i7) {
        AbstractC2326h.m5099e("sink", c1835z);
        byte[] bArr = c1835z.f7756a;
        if (!c1835z.f7760e) {
            throw new IllegalStateException("only owner can write");
        }
        int i8 = c1835z.f7758c;
        int i9 = i8 + i7;
        if (i9 > 8192) {
            if (c1835z.f7759d) {
                throw new IllegalArgumentException();
            }
            int i10 = c1835z.f7757b;
            if (i9 - i10 > 8192) {
                throw new IllegalArgumentException();
            }
            AbstractC1444j.m3471W(0, i10, i8, bArr, bArr);
            c1835z.f7758c -= c1835z.f7757b;
            c1835z.f7757b = 0;
        }
        int i11 = c1835z.f7758c;
        int i12 = this.f7757b;
        AbstractC1444j.m3471W(i11, i12, i12 + i7, this.f7756a, bArr);
        c1835z.f7758c += i7;
        this.f7757b += i7;
    }

    public C1835z(byte[] bArr, int i7, int i8, boolean z6, boolean z7) {
        AbstractC2326h.m5099e("data", bArr);
        this.f7756a = bArr;
        this.f7757b = i7;
        this.f7758c = i8;
        this.f7759d = z6;
        this.f7760e = z7;
    }
}
