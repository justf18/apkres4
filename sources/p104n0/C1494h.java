package p104n0;

import java.util.LinkedHashMap;
import p010b0.C0416h;
import p011b1.AbstractC0459v;
import p087l.C1318u;
import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n0.h */
/* loaded from: classes.dex */
public final class C1494h {

    /* renamed from: a */
    public final LinkedHashMap f6812a = new LinkedHashMap();

    /* renamed from: b */
    public final C0416h f6813b = new C0416h(new InterfaceC2208a[16]);

    /* renamed from: c */
    public boolean f6814c;

    /* renamed from: a */
    public static final void m3591a(C1494h c1494h) {
        C0416h c0416h = c1494h.f6813b;
        int i7 = c0416h.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                ((InterfaceC2208a) objArr[i8]).invoke();
                i8++;
            } while (i8 < i7);
        }
        c0416h.m1431f();
        c1494h.f6812a.clear();
        c1494h.f6814c = false;
    }

    /* renamed from: b */
    public static final void m3592b(C1494h c1494h) {
        LinkedHashMap linkedHashMap = c1494h.f6812a;
        for (C1493g c1493g : linkedHashMap.keySet()) {
            c1493g.getClass();
            EnumC1492f enumC1492f = (EnumC1492f) ((C1494h) ((C1318u) AbstractC0459v.m1607p(c1493g).getFocusOwner()).f6440c).f6812a.get(c1493g);
            if (enumC1492f == null) {
                throw new IllegalStateException("committing a node that was not updated in the current transaction");
            }
            c1493g.f6811q = enumC1492f;
        }
        linkedHashMap.clear();
        c1494h.f6814c = false;
    }
}
