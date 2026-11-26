package p094l6;

import java.io.Serializable;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.j */
/* loaded from: classes.dex */
public final class C1402j extends AbstractC1801g implements InterfaceC2213f {

    /* renamed from: g */
    public int f6645g;

    /* renamed from: h */
    public /* synthetic */ InterfaceC1398f f6646h;

    /* renamed from: i */
    public /* synthetic */ Object f6647i;

    /* renamed from: j */
    public final /* synthetic */ C1407o f6648j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1402j(C1407o c1407o, InterfaceC1634d interfaceC1634d) {
        super(3, interfaceC1634d);
        this.f6648j = c1407o;
    }

    @Override // p186y5.InterfaceC2213f
    /* renamed from: c */
    public final Object mo2521c(Object obj, Object obj2, Serializable serializable) {
        C1402j c1402j = new C1402j(this.f6648j, (InterfaceC1634d) serializable);
        c1402j.f6646h = (InterfaceC1398f) obj;
        c1402j.f6647i = obj2;
        return c1402j.mo381h(C1386i.f6605a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1.mo662b(r5, r4) == r0) goto L15;
     */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r5) {
        /*
            r4 = this;
            q5.a r0 = p132q5.EnumC1729a.f7419c
            int r1 = r4.f6645g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p048g.AbstractC0836a.m2485d0(r5)
            goto L3e
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            l6.f r1 = r4.f6646h
            p048g.AbstractC0836a.m2485d0(r5)
            goto L32
        L1e:
            p048g.AbstractC0836a.m2485d0(r5)
            l6.f r1 = r4.f6646h
            java.lang.Object r5 = r4.f6647i
            r4.f6646h = r1
            r4.f6645g = r3
            l6.o r3 = r4.f6648j
            java.lang.Object r5 = r3.invoke(r5, r4)
            if (r5 != r0) goto L32
            goto L3d
        L32:
            r3 = 0
            r4.f6646h = r3
            r4.f6645g = r2
            java.lang.Object r5 = r1.mo662b(r5, r4)
            if (r5 != r0) goto L3e
        L3d:
            return r0
        L3e:
            l5.i r5 = p093l5.C1386i.f6605a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p094l6.C1402j.mo381h(java.lang.Object):java.lang.Object");
    }
}
