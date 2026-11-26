package p120p0;

import okhttp3.internal.p118ws.WebSocketProtocol;
import p048g.AbstractC0836a;
import p127q0.C1678d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.f */
/* loaded from: classes.dex */
public final class C1573f {

    /* renamed from: b */
    public static final long f6958b = AbstractC1579l.m3738b(4278190080L);

    /* renamed from: c */
    public static final long f6959c;

    /* renamed from: d */
    public static final long f6960d;

    /* renamed from: e */
    public static final long f6961e;

    /* renamed from: f */
    public static final /* synthetic */ int f6962f = 0;

    /* renamed from: a */
    public final long f6963a;

    static {
        AbstractC1579l.m3738b(4282664004L);
        AbstractC1579l.m3738b(4287137928L);
        AbstractC1579l.m3738b(4291611852L);
        AbstractC1579l.m3738b(4294967295L);
        f6959c = AbstractC1579l.m3738b(4294901760L);
        AbstractC1579l.m3738b(4278255360L);
        f6960d = AbstractC1579l.m3738b(4278190335L);
        AbstractC1579l.m3738b(4294967040L);
        AbstractC1579l.m3738b(4278255615L);
        AbstractC1579l.m3738b(4294902015L);
        f6961e = AbstractC1579l.m3737a(0.0f, 0.0f, 0.0f, 0.0f, C1678d.f7252e);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long m3727a(long r5, p127q0.AbstractC1677c r7) {
        /*
            r0 = 63
            long r0 = r0 & r5
            int r0 = (int) r0
            q0.c[] r1 = p127q0.C1678d.f7254g
            r0 = r1[r0]
            boolean r1 = p193z5.AbstractC2326h.m5095a(r7, r0)
            if (r1 == 0) goto Lf
            return r5
        Lf:
            q0.o r1 = p127q0.C1678d.f7250c
            if (r0 != r1) goto L1f
            if (r7 != r1) goto L18
            q0.e r7 = p127q0.C1681g.f7258e
            goto L57
        L18:
            q0.k r1 = p127q0.C1678d.f7253f
            if (r7 != r1) goto L28
            q0.g r7 = p127q0.C1681g.f7259f
            goto L57
        L1f:
            q0.k r2 = p127q0.C1678d.f7253f
            if (r0 != r2) goto L28
            if (r7 != r1) goto L28
            q0.g r7 = p127q0.C1681g.f7260g
            goto L57
        L28:
            if (r0 != r7) goto L33
            q0.e r7 = p127q0.C1681g.f7258e
            q0.e r7 = new q0.e
            r1 = 1
            r7.<init>(r0, r0, r1)
            goto L57
        L33:
            long r1 = r0.f7246b
            long r3 = p127q0.AbstractC1676b.f7240a
            boolean r1 = p127q0.AbstractC1676b.m3945a(r1, r3)
            if (r1 == 0) goto L50
            long r1 = r7.f7246b
            boolean r1 = p127q0.AbstractC1676b.m3945a(r1, r3)
            if (r1 == 0) goto L50
            q0.f r1 = new q0.f
            q0.o r0 = (p127q0.C1689o) r0
            q0.o r7 = (p127q0.C1689o) r7
            r1.<init>(r0, r7)
        L4e:
            r7 = r1
            goto L57
        L50:
            q0.g r1 = new q0.g
            r2 = 0
            r1.<init>(r0, r7, r2)
            goto L4e
        L57:
            float r0 = m3733g(r5)
            float r1 = m3732f(r5)
            float r2 = m3731e(r5)
            float r5 = m3730d(r5)
            long r5 = r7.mo3952a(r0, r1, r2, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p120p0.C1573f.m3727a(long, q0.c):long");
    }

    /* renamed from: b */
    public static long m3728b(long j7, float f7) {
        return AbstractC1579l.m3737a(m3733g(j7), m3732f(j7), m3731e(j7), f7, C1678d.f7254g[(int) (j7 & 63)]);
    }

    /* renamed from: c */
    public static final boolean m3729c(long j7, long j8) {
        return j7 == j8;
    }

    /* renamed from: d */
    public static final float m3730d(long j7) {
        float fM2489f0;
        float f7;
        if ((63 & j7) == 0) {
            fM2489f0 = (float) AbstractC0836a.m2489f0((j7 >>> 56) & 255);
            f7 = 255.0f;
        } else {
            fM2489f0 = (float) AbstractC0836a.m2489f0((j7 >>> 6) & 1023);
            f7 = 1023.0f;
        }
        return fM2489f0 / f7;
    }

    /* renamed from: e */
    public static final float m3731e(long j7) {
        return (63 & j7) == 0 ? ((float) AbstractC0836a.m2489f0((j7 >>> 32) & 255)) / 255.0f : AbstractC1574g.m3736b((short) ((j7 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* renamed from: f */
    public static final float m3732f(long j7) {
        return (63 & j7) == 0 ? ((float) AbstractC0836a.m2489f0((j7 >>> 40) & 255)) / 255.0f : AbstractC1574g.m3736b((short) ((j7 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* renamed from: g */
    public static final float m3733g(long j7) {
        return (63 & j7) == 0 ? ((float) AbstractC0836a.m2489f0((j7 >>> 48) & 255)) / 255.0f : AbstractC1574g.m3736b((short) ((j7 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* renamed from: h */
    public static String m3734h(long j7) {
        return "Color(" + m3733g(j7) + ", " + m3732f(j7) + ", " + m3731e(j7) + ", " + m3730d(j7) + ", " + C1678d.f7254g[(int) (j7 & 63)].f7245a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1573f) {
            return this.f6963a == ((C1573f) obj).f6963a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6963a);
    }

    public final String toString() {
        return m3734h(this.f6963a);
    }
}
