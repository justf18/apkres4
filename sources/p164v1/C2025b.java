package p164v1;

import androidx.emoji2.text.C0241u;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v1.b */
/* loaded from: classes.dex */
public class C2025b {

    /* renamed from: d */
    public final C2024a f8031d;

    /* renamed from: a */
    public C2028e f8028a = null;

    /* renamed from: b */
    public float f8029b = 0.0f;

    /* renamed from: c */
    public final ArrayList f8030c = new ArrayList();

    /* renamed from: e */
    public boolean f8032e = false;

    public C2025b(C0241u c0241u) {
        this.f8031d = new C2024a(this, c0241u);
    }

    /* renamed from: a */
    public final void m4560a(C2026c c2026c, int i7) {
        this.f8031d.m4558g(c2026c.m4579j(i7), 1.0f);
        this.f8031d.m4558g(c2026c.m4579j(i7), -1.0f);
    }

    /* renamed from: b */
    public final void m4561b(C2028e c2028e, C2028e c2028e2, C2028e c2028e3, int i7) {
        boolean z6 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z6 = true;
            }
            this.f8029b = i7;
        }
        if (z6) {
            this.f8031d.m4558g(c2028e, 1.0f);
            this.f8031d.m4558g(c2028e2, -1.0f);
            this.f8031d.m4558g(c2028e3, -1.0f);
        } else {
            this.f8031d.m4558g(c2028e, -1.0f);
            this.f8031d.m4558g(c2028e2, 1.0f);
            this.f8031d.m4558g(c2028e3, 1.0f);
        }
    }

    /* renamed from: c */
    public final void m4562c(C2028e c2028e, C2028e c2028e2, C2028e c2028e3, int i7) {
        boolean z6 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z6 = true;
            }
            this.f8029b = i7;
        }
        if (z6) {
            this.f8031d.m4558g(c2028e, 1.0f);
            this.f8031d.m4558g(c2028e2, -1.0f);
            this.f8031d.m4558g(c2028e3, 1.0f);
        } else {
            this.f8031d.m4558g(c2028e, -1.0f);
            this.f8031d.m4558g(c2028e2, 1.0f);
            this.f8031d.m4558g(c2028e3, -1.0f);
        }
    }

    /* renamed from: d */
    public C2028e mo4563d(boolean[] zArr) {
        return m4565f(zArr, null);
    }

    /* renamed from: e */
    public boolean mo4564e() {
        return this.f8028a == null && this.f8029b == 0.0f && this.f8031d.m4555d() == 0;
    }

    /* renamed from: f */
    public final C2028e m4565f(boolean[] zArr, C2028e c2028e) {
        int i7;
        int iM4555d = this.f8031d.m4555d();
        C2028e c2028e2 = null;
        float f7 = 0.0f;
        for (int i8 = 0; i8 < iM4555d; i8++) {
            float fM4557f = this.f8031d.m4557f(i8);
            if (fM4557f < 0.0f) {
                C2028e c2028eM4556e = this.f8031d.m4556e(i8);
                if ((zArr == null || !zArr[c2028eM4556e.f8055d]) && c2028eM4556e != c2028e && (((i7 = c2028eM4556e.f8065n) == 3 || i7 == 4) && fM4557f < f7)) {
                    f7 = fM4557f;
                    c2028e2 = c2028eM4556e;
                }
            }
        }
        return c2028e2;
    }

    /* renamed from: g */
    public final void m4566g(C2028e c2028e) {
        C2028e c2028e2 = this.f8028a;
        if (c2028e2 != null) {
            this.f8031d.m4558g(c2028e2, -1.0f);
            this.f8028a.f8056e = -1;
            this.f8028a = null;
        }
        float fM4559h = this.f8031d.m4559h(c2028e, true) * (-1.0f);
        this.f8028a = c2028e;
        if (fM4559h == 1.0f) {
            return;
        }
        this.f8029b /= fM4559h;
        C2024a c2024a = this.f8031d;
        int i7 = c2024a.f8025h;
        for (int i8 = 0; i7 != -1 && i8 < c2024a.f8018a; i8++) {
            float[] fArr = c2024a.f8024g;
            fArr[i7] = fArr[i7] / fM4559h;
            i7 = c2024a.f8023f[i7];
        }
    }

    /* renamed from: h */
    public final void m4567h(C2026c c2026c, C2028e c2028e, boolean z6) {
        if (c2028e.f8059h) {
            float fM4554c = this.f8031d.m4554c(c2028e);
            this.f8029b = (c2028e.f8058g * fM4554c) + this.f8029b;
            this.f8031d.m4559h(c2028e, z6);
            if (z6) {
                c2028e.m4592b(this);
            }
            if (this.f8031d.m4555d() == 0) {
                this.f8032e = true;
                c2026c.f8035a = true;
            }
        }
    }

    /* renamed from: i */
    public void mo4568i(C2026c c2026c, C2025b c2025b, boolean z6) {
        C2024a c2024a = this.f8031d;
        c2024a.getClass();
        float fM4554c = c2024a.m4554c(c2025b.f8028a);
        c2024a.m4559h(c2025b.f8028a, z6);
        C2024a c2024a2 = c2025b.f8031d;
        int iM4555d = c2024a2.m4555d();
        for (int i7 = 0; i7 < iM4555d; i7++) {
            C2028e c2028eM4556e = c2024a2.m4556e(i7);
            c2024a.m4552a(c2028eM4556e, c2024a2.m4554c(c2028eM4556e) * fM4554c, z6);
        }
        this.f8029b = (c2025b.f8029b * fM4554c) + this.f8029b;
        if (z6) {
            c2025b.f8028a.m4592b(this);
        }
        if (this.f8028a == null || this.f8031d.m4555d() != 0) {
            return;
        }
        this.f8032e = true;
        c2026c.f8035a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            v1.e r0 = r10.f8028a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            v1.e r1 = r10.f8028a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r1)
            float r1 = r10.f8029b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f8029b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r4
            goto L3a
        L39:
            r1 = r3
        L3a:
            v1.a r5 = r10.f8031d
            int r5 = r5.m4555d()
        L40:
            if (r3 >= r5) goto La0
            v1.a r6 = r10.f8031d
            v1.e r6 = r6.m4556e(r3)
            if (r6 != 0) goto L4b
            goto L9d
        L4b:
            v1.a r7 = r10.f8031d
            float r7 = r7.m4557f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L56
            goto L9d
        L56:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L6a
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L7a
            java.lang.String r1 = "- "
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r1)
        L68:
            float r7 = r7 * r9
            goto L7a
        L6a:
            if (r8 <= 0) goto L73
            java.lang.String r1 = " + "
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r1)
            goto L7a
        L73:
            java.lang.String r1 = " - "
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r1)
            goto L68
        L7a:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L85
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r6)
            goto L9c
        L85:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L9c:
            r1 = r4
        L9d:
            int r3 = r3 + 1
            goto L40
        La0:
            if (r1 != 0) goto La8
            java.lang.String r1 = "0.0"
            java.lang.String r0 = androidx.activity.AbstractC0068h.m150j(r0, r1)
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p164v1.C2025b.toString():java.lang.String");
    }
}
