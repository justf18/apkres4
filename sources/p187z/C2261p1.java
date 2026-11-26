package p187z;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.p1 */
/* loaded from: classes.dex */
public final class C2261p1 implements Iterable, InterfaceC0051a {

    /* renamed from: c */
    public final C2258o1 f9273c;

    /* renamed from: d */
    public final int f9274d;

    /* renamed from: e */
    public final int f9275e;

    public C2261p1(C2258o1 c2258o1, int i7, int i8) {
        this.f9273c = c2258o1;
        this.f9274d = i7;
        this.f9275e = i8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i7;
        ArrayList arrayList;
        int iM4982x;
        C2258o1 c2258o1 = this.f9273c;
        if (c2258o1.f9270i != this.f9275e) {
            throw new ConcurrentModificationException();
        }
        HashMap map = c2258o1.f9272k;
        C2220c c2220c = null;
        int i8 = this.f9274d;
        if (map != null) {
            if (c2258o1.f9269h) {
                AbstractC2253n.m4974p("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i8 >= 0 && i8 < (i7 = c2258o1.f9265d) && (iM4982x = AbstractC2253n.m4982x((arrayList = c2258o1.f9271j), i8, i7)) >= 0) {
                c2220c = (C2220c) arrayList.get(iM4982x);
            }
            if (c2220c != null) {
            }
        }
        return new C2224d0(c2258o1, i8 + 1, c2258o1.f9264c[(i8 * 5) + 3] + i8);
    }
}
