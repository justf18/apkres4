package p182y1;

import java.util.ArrayList;
import p176x1.C2121a;
import p176x1.C2125e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.j */
/* loaded from: classes.dex */
public final class C2188j extends AbstractC2193o {
    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    public final void mo4832a(InterfaceC2182d interfaceC2182d) {
        C2121a c2121a = (C2121a) this.f9031b;
        int i7 = c2121a.f8502w0;
        C2184f c2184f = this.f9037h;
        ArrayList arrayList = c2184f.f9016l;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = -1;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            int i11 = ((C2184f) obj).f9011g;
            if (i9 == -1 || i11 < i9) {
                i9 = i11;
            }
            if (i8 < i11) {
                i8 = i11;
            }
        }
        if (i7 == 0 || i7 == 2) {
            c2184f.mo4849d(i9 + c2121a.f8504y0);
        } else {
            c2184f.mo4849d(i8 + c2121a.f8504y0);
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: d */
    public final void mo4833d() {
        C2125e c2125e = this.f9031b;
        if (c2125e instanceof C2121a) {
            C2184f c2184f = this.f9037h;
            c2184f.f9006b = true;
            ArrayList arrayList = c2184f.f9016l;
            C2121a c2121a = (C2121a) c2125e;
            int i7 = c2121a.f8502w0;
            boolean z6 = c2121a.f8503x0;
            int i8 = 0;
            if (i7 == 0) {
                c2184f.f9009e = 4;
                while (i8 < c2121a.f8681v0) {
                    C2125e c2125e2 = c2121a.f8680u0[i8];
                    if (z6 || c2125e2.f8580i0 != 8) {
                        C2184f c2184f2 = c2125e2.f8569d.f9037h;
                        c2184f2.f9015k.add(c2184f);
                        arrayList.add(c2184f2);
                    }
                    i8++;
                }
                m4860m(this.f9031b.f8569d.f9037h);
                m4860m(this.f9031b.f8569d.f9038i);
                return;
            }
            if (i7 == 1) {
                c2184f.f9009e = 5;
                while (i8 < c2121a.f8681v0) {
                    C2125e c2125e3 = c2121a.f8680u0[i8];
                    if (z6 || c2125e3.f8580i0 != 8) {
                        C2184f c2184f3 = c2125e3.f8569d.f9038i;
                        c2184f3.f9015k.add(c2184f);
                        arrayList.add(c2184f3);
                    }
                    i8++;
                }
                m4860m(this.f9031b.f8569d.f9037h);
                m4860m(this.f9031b.f8569d.f9038i);
                return;
            }
            if (i7 == 2) {
                c2184f.f9009e = 6;
                while (i8 < c2121a.f8681v0) {
                    C2125e c2125e4 = c2121a.f8680u0[i8];
                    if (z6 || c2125e4.f8580i0 != 8) {
                        C2184f c2184f4 = c2125e4.f8571e.f9037h;
                        c2184f4.f9015k.add(c2184f);
                        arrayList.add(c2184f4);
                    }
                    i8++;
                }
                m4860m(this.f9031b.f8571e.f9037h);
                m4860m(this.f9031b.f8571e.f9038i);
                return;
            }
            if (i7 != 3) {
                return;
            }
            c2184f.f9009e = 7;
            while (i8 < c2121a.f8681v0) {
                C2125e c2125e5 = c2121a.f8680u0[i8];
                if (z6 || c2125e5.f8580i0 != 8) {
                    C2184f c2184f5 = c2125e5.f8571e.f9038i;
                    c2184f5.f9015k.add(c2184f);
                    arrayList.add(c2184f5);
                }
                i8++;
            }
            m4860m(this.f9031b.f8571e.f9037h);
            m4860m(this.f9031b.f8571e.f9038i);
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: e */
    public final void mo4834e() {
        C2125e c2125e = this.f9031b;
        if (c2125e instanceof C2121a) {
            int i7 = ((C2121a) c2125e).f8502w0;
            C2184f c2184f = this.f9037h;
            if (i7 == 0 || i7 == 1) {
                c2125e.f8564a0 = c2184f.f9011g;
            } else {
                c2125e.f8566b0 = c2184f.f9011g;
            }
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: f */
    public final void mo4835f() {
        this.f9032c = null;
        this.f9037h.m4848c();
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: k */
    public final boolean mo4837k() {
        return false;
    }

    /* renamed from: m */
    public final void m4860m(C2184f c2184f) {
        C2184f c2184f2 = this.f9037h;
        c2184f2.f9015k.add(c2184f);
        c2184f.f9016l.add(c2184f2);
    }
}
