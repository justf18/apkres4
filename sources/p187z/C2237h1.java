package p187z;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p010b0.C0412d;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.h1 */
/* loaded from: classes.dex */
public final class C2237h1 extends AbstractC1801g implements InterfaceC2213f {

    /* renamed from: g */
    public List f9150g;

    /* renamed from: h */
    public List f9151h;

    /* renamed from: i */
    public List f9152i;

    /* renamed from: j */
    public Set f9153j;

    /* renamed from: k */
    public Set f9154k;

    /* renamed from: l */
    public C0412d f9155l;

    /* renamed from: m */
    public C0412d f9156m;

    /* renamed from: n */
    public int f9157n;

    /* renamed from: o */
    public /* synthetic */ InterfaceC2254n0 f9158o;

    /* renamed from: p */
    public final /* synthetic */ C2240i1 f9159p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2237h1(C2240i1 c2240i1, InterfaceC1634d interfaceC1634d) {
        super(3, interfaceC1634d);
        this.f9159p = c2240i1;
    }

    /* renamed from: j */
    public static final void m4900j(List list, List list2, List list3, Set set, Set set2, C0412d c0412d, C0412d c0412d2) {
        list.clear();
        list2.clear();
        list3.clear();
        set.clear();
        set2.clear();
        c0412d.clear();
        c0412d2.clear();
    }

    /* renamed from: k */
    public static final void m4901k(List list, C2240i1 c2240i1) {
        list.clear();
        synchronized (c2240i1.f9167b) {
            try {
                ArrayList arrayList = c2240i1.f9175j;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    list.add((AbstractC2260p0) arrayList.get(i7));
                }
                c2240i1.f9175j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p186y5.InterfaceC2213f
    /* renamed from: c */
    public final Object mo2521c(Object obj, Object obj2, Serializable serializable) {
        C2237h1 c2237h1 = new C2237h1(this.f9159p, (InterfaceC1634d) serializable);
        c2237h1.f9158o = (InterfaceC2254n0) obj2;
        c2237h1.mo381h(C1386i.f6605a);
        return EnumC1729a.f7419c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0092 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x011e -> B:44:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01cb -> B:12:0x008d). Please report as a decompilation issue!!! */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2237h1.mo381h(java.lang.Object):java.lang.Object");
    }
}
