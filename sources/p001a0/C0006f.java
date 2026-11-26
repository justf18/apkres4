package p001a0;

import androidx.emoji2.text.C0241u;
import p012b2.C0482g0;
import p186y5.InterfaceC2210c;
import p187z.C2267r1;
import p187z.InterfaceC2256o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.f */
/* loaded from: classes.dex */
public final class C0006f extends AbstractC0022v {

    /* renamed from: c */
    public static final C0006f f26c = new C0006f(0, 2, 1);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        ((InterfaceC2210c) c0023w.m102d(0)).invoke((InterfaceC2256o) c0023w.m102d(1));
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: c */
    public final String mo98c(int i7) {
        return i7 == 0 ? "anchor" : i7 == 1 ? "composition" : super.mo98c(i7);
    }
}
