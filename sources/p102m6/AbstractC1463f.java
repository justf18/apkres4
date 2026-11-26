package p102m6;

import java.util.ArrayList;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p101m5.AbstractC1446l;
import p124p5.C1640j;
import p124p5.InterfaceC1639i;
import p139r5.AbstractC1797c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.f */
/* loaded from: classes.dex */
public abstract class AbstractC1463f implements InterfaceC1471n {

    /* renamed from: c */
    public final InterfaceC1639i f6733c;

    /* renamed from: d */
    public final int f6734d;

    /* renamed from: e */
    public final int f6735e;

    /* renamed from: f */
    public final InterfaceC1396e f6736f;

    public AbstractC1463f(InterfaceC1396e interfaceC1396e, InterfaceC1639i interfaceC1639i, int i7, int i8) {
        this.f6733c = interfaceC1639i;
        this.f6734d = i7;
        this.f6735e = i8;
        this.f6736f = interfaceC1396e;
    }

    /* renamed from: a */
    public abstract AbstractC1463f mo3558a(InterfaceC1639i interfaceC1639i, int i7, int i8);

    /* renamed from: b */
    public InterfaceC1396e mo3559b() {
        return null;
    }

    /* renamed from: c */
    public abstract Object mo3560c(InterfaceC1398f interfaceC1398f, AbstractC1797c abstractC1797c);

    /* renamed from: d */
    public final String m3561d() {
        ArrayList arrayList = new ArrayList(4);
        C1640j c1640j = C1640j.f7131c;
        InterfaceC1639i interfaceC1639i = this.f6733c;
        if (interfaceC1639i != c1640j) {
            arrayList.add("context=" + interfaceC1639i);
        }
        int i7 = this.f6734d;
        if (i7 != -3) {
            arrayList.add("capacity=" + i7);
        }
        int i8 = this.f6735e;
        if (i8 != 1) {
            arrayList.add("onBufferOverflow=".concat(i8 != 1 ? i8 != 2 ? i8 != 3 ? "null" : "DROP_LATEST" : "DROP_OLDEST" : "SUSPEND"));
        }
        return getClass().getSimpleName() + '[' + AbstractC1446l.m3535i0(arrayList, null, null, null, 62) + ']';
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // p102m6.InterfaceC1471n
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p094l6.InterfaceC1396e mo3395g(p124p5.InterfaceC1639i r5, int r6, int r7) {
        /*
            r4 = this;
            p5.i r0 = r4.f6733c
            p5.i r5 = r5.mo360q(r0)
            r1 = 1
            int r2 = r4.f6735e
            int r3 = r4.f6734d
            if (r7 == r1) goto Le
            goto L25
        Le:
            r7 = -3
            if (r3 != r7) goto L12
            goto L24
        L12:
            if (r6 != r7) goto L16
        L14:
            r6 = r3
            goto L24
        L16:
            r7 = -2
            if (r3 != r7) goto L1a
            goto L24
        L1a:
            if (r6 != r7) goto L1d
            goto L14
        L1d:
            int r6 = r6 + r3
            if (r6 < 0) goto L21
            goto L24
        L21:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L24:
            r7 = r2
        L25:
            boolean r0 = p193z5.AbstractC2326h.m5095a(r5, r0)
            if (r0 == 0) goto L30
            if (r6 != r3) goto L30
            if (r7 != r2) goto L30
            return r4
        L30:
            m6.f r5 = r4.mo3558a(r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p102m6.AbstractC1463f.mo3395g(p5.i, int, int):l6.e");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo81i(p094l6.InterfaceC1398f r7, p124p5.InterfaceC1634d r8) {
        /*
            r6 = this;
            int r0 = r6.f6734d
            r1 = -3
            r2 = 0
            l5.i r3 = p093l5.C1386i.f6605a
            if (r0 != r1) goto L5f
            p5.i r0 = r8.mo2561d()
            p5.i r1 = r6.f6733c
            p5.i r1 = r0.mo360q(r1)
            boolean r4 = p193z5.AbstractC2326h.m5095a(r1, r0)
            if (r4 == 0) goto L23
            r5.c r8 = (p139r5.AbstractC1797c) r8
            java.lang.Object r7 = r6.mo3560c(r7, r8)
            q5.a r8 = p132q5.EnumC1729a.f7419c
            if (r7 != r8) goto L74
            return r7
        L23:
            p5.e r4 = p124p5.C1635e.f7130c
            p5.g r5 = r1.mo358l(r4)
            p5.g r0 = r0.mo358l(r4)
            boolean r0 = p193z5.AbstractC2326h.m5095a(r5, r0)
            if (r0 == 0) goto L5f
            p5.i r0 = r8.mo2561d()
            boolean r4 = r7 instanceof p102m6.C1478u
            if (r4 == 0) goto L3d
            r4 = 1
            goto L3f
        L3d:
            boolean r4 = r7 instanceof p102m6.C1473p
        L3f:
            if (r4 == 0) goto L42
            goto L48
        L42:
            l6.i r4 = new l6.i
            r4.<init>(r7, r0)
            r7 = r4
        L48:
            m6.e r0 = new m6.e
            r4 = 1
            r0.<init>(r6, r2, r4)
            java.lang.Object r2 = p110n6.AbstractC1507a.m3622k(r1)
            java.lang.Object r7 = p102m6.AbstractC1460c.m3557a(r1, r7, r2, r0, r8)
            q5.a r8 = p132q5.EnumC1729a.f7419c
            if (r7 != r8) goto L5b
            goto L5c
        L5b:
            r7 = r3
        L5c:
            if (r7 != r8) goto L74
            return r7
        L5f:
            androidx.compose.ui.platform.n1 r0 = new androidx.compose.ui.platform.n1
            r1 = 1
            r0.<init>(r7, r6, r2, r1)
            r5.c r8 = (p139r5.AbstractC1797c) r8
            java.lang.Object r7 = p071i6.AbstractC1074v.m2909b(r0, r8)
            q5.a r8 = p132q5.EnumC1729a.f7419c
            if (r7 != r8) goto L70
            goto L71
        L70:
            r7 = r3
        L71:
            if (r7 != r8) goto L74
            return r7
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p102m6.AbstractC1463f.mo81i(l6.f, p5.d):java.lang.Object");
    }

    public final String toString() {
        return this.f6736f + " -> " + m3561d();
    }
}
