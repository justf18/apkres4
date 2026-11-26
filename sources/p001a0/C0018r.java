package p001a0;

import androidx.emoji2.text.C0241u;
import p012b2.C0482g0;
import p187z.AbstractC2253n;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.r */
/* loaded from: classes.dex */
public final class C0018r extends AbstractC0022v {

    /* renamed from: c */
    public static final C0018r f38c = new C0018r(0, 0, 3);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        if (c2267r1.f9311m != 0) {
            AbstractC2253n.m4974p("Cannot reset when inserting");
            throw null;
        }
        c2267r1.m5049v();
        c2267r1.f9316r = 0;
        c2267r1.f9317s = c2267r1.m5039l() - c2267r1.f9305g;
        c2267r1.f9306h = 0;
        c2267r1.f9307i = 0;
        c2267r1.f9312n = 0;
    }
}
