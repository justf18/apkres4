package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public final class C0346c {

    /* renamed from: a */
    public long f1964a = 0;

    /* renamed from: b */
    public C0346c f1965b;

    /* renamed from: a */
    public final void m1261a(int i7) {
        if (i7 < 64) {
            this.f1964a &= ~(1 << i7);
            return;
        }
        C0346c c0346c = this.f1965b;
        if (c0346c != null) {
            c0346c.m1261a(i7 - 64);
        }
    }

    /* renamed from: b */
    public final int m1262b(int i7) {
        C0346c c0346c = this.f1965b;
        if (c0346c == null) {
            return i7 >= 64 ? Long.bitCount(this.f1964a) : Long.bitCount(this.f1964a & ((1 << i7) - 1));
        }
        if (i7 < 64) {
            return Long.bitCount(this.f1964a & ((1 << i7) - 1));
        }
        return Long.bitCount(this.f1964a) + c0346c.m1262b(i7 - 64);
    }

    /* renamed from: c */
    public final void m1263c() {
        if (this.f1965b == null) {
            this.f1965b = new C0346c();
        }
    }

    /* renamed from: d */
    public final boolean m1264d(int i7) {
        if (i7 < 64) {
            return (this.f1964a & (1 << i7)) != 0;
        }
        m1263c();
        return this.f1965b.m1264d(i7 - 64);
    }

    /* renamed from: e */
    public final void m1265e(int i7, boolean z6) {
        if (i7 >= 64) {
            m1263c();
            this.f1965b.m1265e(i7 - 64, z6);
            return;
        }
        long j7 = this.f1964a;
        boolean z7 = (Long.MIN_VALUE & j7) != 0;
        long j8 = (1 << i7) - 1;
        this.f1964a = ((j7 & (~j8)) << 1) | (j7 & j8);
        if (z6) {
            m1268h(i7);
        } else {
            m1261a(i7);
        }
        if (z7 || this.f1965b != null) {
            m1263c();
            this.f1965b.m1265e(0, z7);
        }
    }

    /* renamed from: f */
    public final boolean m1266f(int i7) {
        if (i7 >= 64) {
            m1263c();
            return this.f1965b.m1266f(i7 - 64);
        }
        long j7 = 1 << i7;
        long j8 = this.f1964a;
        boolean z6 = (j8 & j7) != 0;
        long j9 = j8 & (~j7);
        this.f1964a = j9;
        long j10 = j7 - 1;
        this.f1964a = (j9 & j10) | Long.rotateRight((~j10) & j9, 1);
        C0346c c0346c = this.f1965b;
        if (c0346c != null) {
            if (c0346c.m1264d(0)) {
                m1268h(63);
            }
            this.f1965b.m1266f(0);
        }
        return z6;
    }

    /* renamed from: g */
    public final void m1267g() {
        this.f1964a = 0L;
        C0346c c0346c = this.f1965b;
        if (c0346c != null) {
            c0346c.m1267g();
        }
    }

    /* renamed from: h */
    public final void m1268h(int i7) {
        if (i7 < 64) {
            this.f1964a |= 1 << i7;
        } else {
            m1263c();
            this.f1965b.m1268h(i7 - 64);
        }
    }

    public final String toString() {
        if (this.f1965b == null) {
            return Long.toBinaryString(this.f1964a);
        }
        return this.f1965b.toString() + "xx" + Long.toBinaryString(this.f1964a);
    }
}
