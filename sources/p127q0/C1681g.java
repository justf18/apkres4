package p127q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.g */
/* loaded from: classes.dex */
public class C1681g {

    /* renamed from: e */
    public static final C1679e f7258e;

    /* renamed from: f */
    public static final C1681g f7259f;

    /* renamed from: g */
    public static final C1681g f7260g;

    /* renamed from: a */
    public final AbstractC1677c f7261a;

    /* renamed from: b */
    public final AbstractC1677c f7262b;

    /* renamed from: c */
    public final AbstractC1677c f7263c;

    /* renamed from: d */
    public final float[] f7264d;

    static {
        C1689o c1689o = C1678d.f7250c;
        f7258e = new C1679e(c1689o, c1689o, 1);
        C1685k c1685k = C1678d.f7253f;
        f7259f = new C1681g(c1689o, c1685k, 0);
        f7260g = new C1681g(c1685k, c1689o, 0);
    }

    public C1681g(AbstractC1677c abstractC1677c, AbstractC1677c abstractC1677c2, AbstractC1677c abstractC1677c3, float[] fArr) {
        this.f7261a = abstractC1677c;
        this.f7262b = abstractC1677c2;
        this.f7263c = abstractC1677c3;
        this.f7264d = fArr;
    }

    /* renamed from: a */
    public long mo3952a(float f7, float f8, float f9, float f10) {
        AbstractC1677c abstractC1677c = this.f7262b;
        long jMo3949d = abstractC1677c.mo3949d(f7, f8, f9);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo3949d >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo3949d & 4294967295L));
        float fMo3950e = abstractC1677c.mo3950e(f7, f8, f9);
        float[] fArr = this.f7264d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fMo3950e *= fArr[2];
        }
        float f11 = fIntBitsToFloat2;
        float f12 = fIntBitsToFloat;
        return this.f7263c.mo3951f(f12, f11, fMo3950e, f10, this.f7261a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C1681g(p127q0.AbstractC1677c r9, p127q0.AbstractC1677c r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.f7246b
            long r2 = p127q0.AbstractC1676b.f7240a
            boolean r0 = p127q0.AbstractC1676b.m3945a(r0, r2)
            if (r0 == 0) goto Lf
            q0.c r0 = p127q0.AbstractC1683i.m3953a(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.f7246b
            boolean r1 = p127q0.AbstractC1676b.m3945a(r4, r2)
            if (r1 == 0) goto L1d
            q0.c r1 = p127q0.AbstractC1683i.m3953a(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r4 = 3
            if (r11 != r4) goto L69
            long r5 = r9.f7246b
            boolean r11 = p127q0.AbstractC1676b.m3945a(r5, r2)
            long r5 = r10.f7246b
            boolean r2 = p127q0.AbstractC1676b.m3945a(r5, r2)
            if (r11 == 0) goto L32
            if (r2 == 0) goto L32
            goto L69
        L32:
            if (r11 != 0) goto L36
            if (r2 == 0) goto L69
        L36:
            if (r11 == 0) goto L39
            goto L3a
        L39:
            r9 = r10
        L3a:
            q0.o r9 = (p127q0.C1689o) r9
            q0.q r9 = r9.f7282d
            float[] r3 = p127q0.AbstractC1683i.f7269e
            if (r11 == 0) goto L47
            float[] r11 = r9.m3965a()
            goto L48
        L47:
            r11 = r3
        L48:
            if (r2 == 0) goto L4e
            float[] r3 = r9.m3965a()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6a
        L69:
            r3 = 0
        L6a:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p127q0.C1681g.<init>(q0.c, q0.c, int):void");
    }
}
