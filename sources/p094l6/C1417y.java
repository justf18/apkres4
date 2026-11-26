package p094l6;

import java.io.Serializable;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.y */
/* loaded from: classes.dex */
public final class C1417y extends AbstractC1801g implements InterfaceC2213f {

    /* renamed from: g */
    public int f6691g;

    /* renamed from: h */
    public /* synthetic */ InterfaceC1398f f6692h;

    /* renamed from: i */
    public /* synthetic */ int f6693i;

    /* renamed from: j */
    public final /* synthetic */ C1389a0 f6694j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1417y(C1389a0 c1389a0, InterfaceC1634d interfaceC1634d) {
        super(3, interfaceC1634d);
        this.f6694j = c1389a0;
    }

    @Override // p186y5.InterfaceC2213f
    /* renamed from: c */
    public final Object mo2521c(Object obj, Object obj2, Serializable serializable) {
        int iIntValue = ((Number) obj2).intValue();
        C1417y c1417y = new C1417y(this.f6694j, (InterfaceC1634d) serializable);
        c1417y.f6692h = (InterfaceC1398f) obj;
        c1417y.f6693i = iIntValue;
        return c1417y.mo381h(C1386i.f6605a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r1.mo662b(p094l6.EnumC1414v.f6684c, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r1.mo662b(p094l6.EnumC1414v.f6686e, r7) != r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[PHI: r1
  0x0062: PHI (r1v3 l6.f) = (r1v2 l6.f), (r1v6 l6.f) binds: [B:25:0x005f, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[PHI: r1
  0x0072: PHI (r1v4 l6.f) = (r1v3 l6.f), (r1v7 l6.f) binds: [B:28:0x006f, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r8) {
        /*
            r7 = this;
            q5.a r0 = p132q5.EnumC1729a.f7419c
            int r1 = r7.f6691g
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L34
            if (r1 == r6) goto L30
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            goto L30
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            l6.f r1 = r7.f6692h
            p048g.AbstractC0836a.m2485d0(r8)
            goto L72
        L24:
            l6.f r1 = r7.f6692h
            p048g.AbstractC0836a.m2485d0(r8)
            goto L62
        L2a:
            l6.f r1 = r7.f6692h
            p048g.AbstractC0836a.m2485d0(r8)
            goto L55
        L30:
            p048g.AbstractC0836a.m2485d0(r8)
            goto L80
        L34:
            p048g.AbstractC0836a.m2485d0(r8)
            l6.f r1 = r7.f6692h
            int r8 = r7.f6693i
            if (r8 <= 0) goto L48
            r7.f6691g = r6
            l6.v r8 = p094l6.EnumC1414v.f6684c
            java.lang.Object r8 = r1.mo662b(r8, r7)
            if (r8 != r0) goto L80
            goto L7f
        L48:
            r7.f6692h = r1
            r7.f6691g = r5
            r5 = 0
            java.lang.Object r8 = p071i6.AbstractC1074v.m2910c(r5, r7)
            if (r8 != r0) goto L55
            goto L7f
        L55:
            r7.f6692h = r1
            r7.f6691g = r4
            l6.v r8 = p094l6.EnumC1414v.f6685d
            java.lang.Object r8 = r1.mo662b(r8, r7)
            if (r8 != r0) goto L62
            goto L7f
        L62:
            r7.f6692h = r1
            r7.f6691g = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = p071i6.AbstractC1074v.m2910c(r3, r7)
            if (r8 != r0) goto L72
            goto L7f
        L72:
            r8 = 0
            r7.f6692h = r8
            r7.f6691g = r2
            l6.v r8 = p094l6.EnumC1414v.f6686e
            java.lang.Object r8 = r1.mo662b(r8, r7)
            if (r8 != r0) goto L80
        L7f:
            return r0
        L80:
            l5.i r8 = p093l5.C1386i.f6605a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p094l6.C1417y.mo381h(java.lang.Object):java.lang.Object");
    }
}
