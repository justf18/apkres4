package p182y1;

import p176x1.C2125e;
import p176x1.C2129i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.i */
/* loaded from: classes.dex */
public final class C2187i extends AbstractC2193o {
    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    public final void mo4832a(InterfaceC2182d interfaceC2182d) {
        C2184f c2184f = this.f9037h;
        if (c2184f.f9007c && !c2184f.f9014j) {
            c2184f.mo4849d((int) ((((C2184f) c2184f.f9016l.get(0)).f9011g * ((C2129i) this.f9031b).f8674u0) + 0.5f));
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: d */
    public final void mo4833d() {
        C2125e c2125e = this.f9031b;
        C2129i c2129i = (C2129i) c2125e;
        int i7 = c2129i.f8675v0;
        int i8 = c2129i.f8676w0;
        int i9 = c2129i.f8678y0;
        C2184f c2184f = this.f9037h;
        if (i9 == 1) {
            if (i7 != -1) {
                c2184f.f9016l.add(c2125e.f8558V.f8569d.f9037h);
                this.f9031b.f8558V.f8569d.f9037h.f9015k.add(c2184f);
                c2184f.f9010f = i7;
            } else if (i8 != -1) {
                c2184f.f9016l.add(c2125e.f8558V.f8569d.f9038i);
                this.f9031b.f8558V.f8569d.f9038i.f9015k.add(c2184f);
                c2184f.f9010f = -i8;
            } else {
                c2184f.f9006b = true;
                c2184f.f9016l.add(c2125e.f8558V.f8569d.f9038i);
                this.f9031b.f8558V.f8569d.f9038i.f9015k.add(c2184f);
            }
            m4859m(this.f9031b.f8569d.f9037h);
            m4859m(this.f9031b.f8569d.f9038i);
            return;
        }
        if (i7 != -1) {
            c2184f.f9016l.add(c2125e.f8558V.f8571e.f9037h);
            this.f9031b.f8558V.f8571e.f9037h.f9015k.add(c2184f);
            c2184f.f9010f = i7;
        } else if (i8 != -1) {
            c2184f.f9016l.add(c2125e.f8558V.f8571e.f9038i);
            this.f9031b.f8558V.f8571e.f9038i.f9015k.add(c2184f);
            c2184f.f9010f = -i8;
        } else {
            c2184f.f9006b = true;
            c2184f.f9016l.add(c2125e.f8558V.f8571e.f9038i);
            this.f9031b.f8558V.f8571e.f9038i.f9015k.add(c2184f);
        }
        m4859m(this.f9031b.f8571e.f9037h);
        m4859m(this.f9031b.f8571e.f9038i);
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: e */
    public final void mo4834e() {
        C2125e c2125e = this.f9031b;
        int i7 = ((C2129i) c2125e).f8678y0;
        C2184f c2184f = this.f9037h;
        if (i7 == 1) {
            c2125e.f8564a0 = c2184f.f9011g;
        } else {
            c2125e.f8566b0 = c2184f.f9011g;
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: f */
    public final void mo4835f() {
        this.f9037h.m4848c();
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: k */
    public final boolean mo4837k() {
        return false;
    }

    /* renamed from: m */
    public final void m4859m(C2184f c2184f) {
        C2184f c2184f2 = this.f9037h;
        c2184f2.f9015k.add(c2184f);
        c2184f.f9016l.add(c2184f2);
    }
}
