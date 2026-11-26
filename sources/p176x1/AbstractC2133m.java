package p176x1;

import p027d2.C0700d;
import p182y1.C2180b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.m */
/* loaded from: classes.dex */
public abstract class AbstractC2133m extends C2130j {

    /* renamed from: w0 */
    public int f8690w0 = 0;

    /* renamed from: x0 */
    public int f8691x0 = 0;

    /* renamed from: y0 */
    public int f8692y0 = 0;

    /* renamed from: z0 */
    public int f8693z0 = 0;

    /* renamed from: A0 */
    public int f8683A0 = 0;

    /* renamed from: B0 */
    public int f8684B0 = 0;

    /* renamed from: C0 */
    public boolean f8685C0 = false;

    /* renamed from: D0 */
    public int f8686D0 = 0;

    /* renamed from: E0 */
    public int f8687E0 = 0;

    /* renamed from: F0 */
    public final C2180b f8688F0 = new C2180b();

    /* renamed from: G0 */
    public C0700d f8689G0 = null;

    @Override // p176x1.C2130j
    /* renamed from: U */
    public final void mo4746U() {
        for (int i7 = 0; i7 < this.f8681v0; i7++) {
            C2125e c2125e = this.f8680u0[i7];
            if (c2125e != null) {
                c2125e.f8543G = true;
            }
        }
    }

    /* renamed from: V */
    public abstract void mo4739V(int i7, int i8, int i9, int i10);

    /* renamed from: W */
    public final void m4750W(C2125e c2125e, EnumC2124d enumC2124d, int i7, EnumC2124d enumC2124d2, int i8) {
        C0700d c0700d;
        C2125e c2125e2;
        while (true) {
            c0700d = this.f8689G0;
            if (c0700d != null || (c2125e2 = this.f8558V) == null) {
                break;
            } else {
                this.f8689G0 = ((C2126f) c2125e2).f8629y0;
            }
        }
        C2180b c2180b = this.f8688F0;
        c2180b.f8985a = enumC2124d;
        c2180b.f8986b = enumC2124d2;
        c2180b.f8987c = i7;
        c2180b.f8988d = i8;
        c0700d.m2245b(c2125e, c2180b);
        c2125e.m4703P(c2180b.f8989e);
        c2125e.m4700M(c2180b.f8990f);
        c2125e.f8541E = c2180b.f8992h;
        c2125e.m4697J(c2180b.f8991g);
    }
}
