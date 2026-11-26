package p187z;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.o1 */
/* loaded from: classes.dex */
public final class C2258o1 implements Iterable, InterfaceC0051a {

    /* renamed from: d */
    public int f9265d;

    /* renamed from: f */
    public int f9267f;

    /* renamed from: g */
    public int f9268g;

    /* renamed from: h */
    public boolean f9269h;

    /* renamed from: i */
    public int f9270i;

    /* renamed from: k */
    public HashMap f9272k;

    /* renamed from: c */
    public int[] f9264c = new int[0];

    /* renamed from: e */
    public Object[] f9266e = new Object[0];

    /* renamed from: j */
    public ArrayList f9271j = new ArrayList();

    /* renamed from: a */
    public final int m4998a(C2220c c2220c) {
        if (this.f9269h) {
            AbstractC2253n.m4974p("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        int i7 = c2220c.f9092a;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed");
    }

    /* renamed from: b */
    public final C2255n1 m4999b() {
        if (this.f9269h) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f9268g++;
        return new C2255n1(this);
    }

    /* renamed from: c */
    public final C2267r1 m5000c() {
        if (this.f9269h) {
            AbstractC2253n.m4974p("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f9268g > 0) {
            AbstractC2253n.m4974p("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f9269h = true;
        this.f9270i++;
        return new C2267r1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2224d0(this, 0, this.f9265d);
    }
}
