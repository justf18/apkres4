package p001a0;

import androidx.emoji2.text.C0241u;
import p012b2.C0482g0;
import p187z.AbstractC2253n;
import p187z.C2220c;
import p187z.C2258o1;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.l */
/* loaded from: classes.dex */
public final class C0012l extends AbstractC0022v {

    /* renamed from: c */
    public static final C0012l f32c = new C0012l(0, 3, 1);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        C2258o1 c2258o1 = (C2258o1) c0023w.m102d(1);
        C2220c c2220c = (C2220c) c0023w.m102d(0);
        C0003c c0003c = (C0003c) c0023w.m102d(2);
        C2267r1 c2267r1M5000c = c2258o1.m5000c();
        try {
            if (!c0003c.f23b.m106d()) {
                AbstractC2253n.m4974p("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0003c.f22a.m105c(c0241u, c2267r1M5000c, c0482g0);
            c2267r1M5000c.m5032e();
            c2267r1.m5031d();
            c2220c.getClass();
            c2267r1.m5045r(c2258o1, c2258o1.m4998a(c2220c));
            c2267r1.m5036i();
        } catch (Throwable th) {
            c2267r1M5000c.m5032e();
            throw th;
        }
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: c */
    public final String mo98c(int i7) {
        return i7 == 0 ? "anchor" : i7 == 1 ? "from" : i7 == 2 ? "fixups" : super.mo98c(i7);
    }
}
