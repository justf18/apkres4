package p096m0;

import androidx.compose.p008ui.platform.C0172p0;
import p001a0.C0001a;
import p011b1.AbstractC0459v;
import p011b1.InterfaceC0421c;
import p081k0.AbstractC1173c;
import p193z5.C2329k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m0.d */
/* loaded from: classes.dex */
public final class C1424d extends AbstractC1173c implements InterfaceC0421c {

    /* renamed from: o */
    public C1424d f6705o;

    @Override // p081k0.AbstractC1173c
    /* renamed from: g */
    public final void mo1451g() {
        this.f6705o = null;
    }

    /* renamed from: k */
    public final boolean m3405k(C0001a c0001a) {
        if (!this.f6090n) {
            return false;
        }
        C2329k c2329k = new C2329k();
        AbstractC0459v.m1609r(this, new C1423c(c2329k, c0001a, this));
        return c2329k.f9481c;
    }

    /* renamed from: l */
    public final boolean m3406l(C0001a c0001a) {
        C1424d c1424d = this.f6705o;
        if (c1424d == null) {
            return false;
        }
        return c1424d.m3406l(c0001a);
    }

    /* renamed from: m */
    public final void m3407m(C0001a c0001a) {
        if (this.f6079c.f6090n) {
            AbstractC0459v.m1609r(this, new C0172p0(13, c0001a));
            this.f6705o = null;
        }
    }

    /* renamed from: n */
    public final void m3408n(C0001a c0001a) {
        C1424d c1424d = this.f6705o;
        if (c1424d != null) {
            c1424d.m3408n(c0001a);
        }
    }

    /* renamed from: o */
    public final void m3409o(C0001a c0001a) {
        C1424d c1424d = this.f6705o;
        if (c1424d != null) {
            c1424d.m3409o(c0001a);
        }
        this.f6705o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3410p(p001a0.C0001a r12) {
        /*
            r11 = this;
            m0.d r0 = r11.f6705o
            r1 = 1
            if (r0 == 0) goto L1e
            java.lang.Object r2 = r12.f9d
            android.view.DragEvent r2 = (android.view.DragEvent) r2
            float r3 = r2.getX()
            float r2 = r2.getY()
            long r2 = p101m5.AbstractC1445k.m3508g(r3, r2)
            boolean r2 = p048g.AbstractC0836a.m2480b(r0, r2)
            if (r2 != r1) goto L1e
            r4 = r0
            goto L96
        L1e:
            k0.c r2 = r11.f6079c
            boolean r3 = r2.f6090n
            r4 = 0
            if (r3 != 0) goto L27
            goto L96
        L27:
            z5.m r5 = new z5.m
            r5.<init>()
            m0.c r6 = new m0.c
            r6.<init>(r5, r11, r12)
            if (r3 == 0) goto Lc5
            b0.h r3 = new b0.h
            r7 = 16
            k0.c[] r7 = new p081k0.AbstractC1173c[r7]
            r3.<init>(r7)
            k0.c r7 = r2.f6083g
            if (r7 != 0) goto L44
            p011b1.AbstractC0459v.m1594b(r3, r2)
            goto L47
        L44:
            r3.m1427b(r7)
        L47:
            boolean r2 = r3.m1434i()
            if (r2 == 0) goto L91
            int r2 = r3.f2331e
            int r2 = r2 - r1
            java.lang.Object r2 = r3.m1435j(r2)
            k0.c r2 = (p081k0.AbstractC1173c) r2
            int r7 = r2.f6081e
            r8 = 262144(0x40000, float:3.67342E-40)
            r7 = r7 & r8
            if (r7 == 0) goto L8d
            r7 = r2
        L5e:
            if (r7 == 0) goto L8d
            int r9 = r7.f6080d
            r9 = r9 & r8
            if (r9 == 0) goto L8a
            r9 = r7
        L66:
            if (r9 == 0) goto L8a
            boolean r10 = r9 instanceof p096m0.C1424d
            if (r10 == 0) goto L88
            m0.d r9 = (p096m0.C1424d) r9
            m0.b r10 = p096m0.C1422b.f6700a
            boolean r10 = r10.equals(r10)
            if (r10 == 0) goto L7d
            java.lang.Object r9 = r6.invoke(r9)
            b1.y0 r9 = (p011b1.EnumC0466y0) r9
            goto L7f
        L7d:
            b1.y0 r9 = p011b1.EnumC0466y0.f2559c
        L7f:
            b1.y0 r10 = p011b1.EnumC0466y0.f2561e
            if (r9 != r10) goto L84
            goto L91
        L84:
            b1.y0 r10 = p011b1.EnumC0466y0.f2560d
            if (r9 == r10) goto L47
        L88:
            r9 = r4
            goto L66
        L8a:
            k0.c r7 = r7.f6083g
            goto L5e
        L8d:
            p011b1.AbstractC0459v.m1594b(r3, r2)
            goto L47
        L91:
            java.lang.Object r1 = r5.f9483c
            r4 = r1
            m0.d r4 = (p096m0.C1424d) r4
        L96:
            if (r4 == 0) goto La1
            if (r0 != 0) goto La1
            r4.m3408n(r12)
            r4.m3410p(r12)
            goto Lc2
        La1:
            if (r4 != 0) goto La9
            if (r0 == 0) goto La9
            r0.m3409o(r12)
            goto Lc2
        La9:
            boolean r1 = p193z5.AbstractC2326h.m5095a(r4, r0)
            if (r1 != 0) goto Lbd
            if (r0 == 0) goto Lb4
            r0.m3409o(r12)
        Lb4:
            if (r4 == 0) goto Lc2
            r4.m3408n(r12)
            r4.m3410p(r12)
            goto Lc2
        Lbd:
            if (r4 == 0) goto Lc2
            r4.m3410p(r12)
        Lc2:
            r11.f6705o = r4
            return
        Lc5:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p096m0.C1424d.m3410p(a0.a):void");
    }

    /* renamed from: q */
    public final void m3411q(C0001a c0001a) {
        C1424d c1424d = this.f6705o;
        if (c1424d != null) {
            c1424d.m3411q(c0001a);
        }
    }
}
