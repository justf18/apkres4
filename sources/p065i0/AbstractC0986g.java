package p065i0;

import androidx.emoji2.text.C0241u;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.g */
/* loaded from: classes.dex */
public abstract class AbstractC0986g {

    /* renamed from: a */
    public C0990k f5544a;

    /* renamed from: b */
    public int f5545b;

    /* renamed from: c */
    public boolean f5546c;

    /* renamed from: d */
    public int f5547d;

    public AbstractC0986g(int i7, C0990k c0990k) {
        int iM2247a;
        int iM2482c;
        this.f5544a = c0990k;
        this.f5545b = i7;
        if (i7 != 0) {
            C0990k c0990kMo2755e = mo2755e();
            C0241u c0241u = AbstractC0992m.f5564a;
            int i8 = c0990kMo2755e.f5559e;
            int[] iArr = c0990kMo2755e.f5560f;
            if (iArr != null) {
                i7 = iArr[0];
            } else {
                long j7 = c0990kMo2755e.f5558d;
                if (j7 != 0) {
                    iM2482c = AbstractC0836a.m2482c(j7);
                } else {
                    long j8 = c0990kMo2755e.f5557c;
                    if (j8 != 0) {
                        i8 += 64;
                        iM2482c = AbstractC0836a.m2482c(j8);
                    }
                }
                i7 = iM2482c + i8;
            }
            synchronized (AbstractC0992m.f5565b) {
                iM2247a = AbstractC0992m.f5568e.m2247a(i7);
            }
        } else {
            iM2247a = -1;
        }
        this.f5547d = iM2247a;
    }

    /* renamed from: p */
    public static void m2752p(AbstractC0986g abstractC0986g) {
        AbstractC0992m.f5564a.m864T(abstractC0986g);
    }

    /* renamed from: a */
    public final void m2753a() {
        synchronized (AbstractC0992m.f5565b) {
            mo2739b();
            mo2745o();
        }
    }

    /* renamed from: b */
    public void mo2739b() {
        AbstractC0992m.f5566c = AbstractC0992m.f5566c.m2760b(mo2754d());
    }

    /* renamed from: c */
    public abstract void mo2733c();

    /* renamed from: d */
    public int mo2754d() {
        return this.f5545b;
    }

    /* renamed from: e */
    public C0990k mo2755e() {
        return this.f5544a;
    }

    /* renamed from: f */
    public abstract InterfaceC2210c mo2740f();

    /* renamed from: g */
    public abstract boolean mo2741g();

    /* renamed from: h */
    public int mo2742h() {
        return 0;
    }

    /* renamed from: i */
    public abstract InterfaceC2210c mo2743i();

    /* renamed from: j */
    public final AbstractC0986g m2756j() {
        C0241u c0241u = AbstractC0992m.f5564a;
        AbstractC0986g abstractC0986g = (AbstractC0986g) c0241u.m884v();
        c0241u.m864T(this);
        return abstractC0986g;
    }

    /* renamed from: k */
    public abstract void mo2734k();

    /* renamed from: l */
    public abstract void mo2735l();

    /* renamed from: m */
    public abstract void mo2736m();

    /* renamed from: n */
    public abstract void mo2744n(AbstractC0997r abstractC0997r);

    /* renamed from: o */
    public void mo2745o() {
        int i7 = this.f5547d;
        if (i7 >= 0) {
            AbstractC0992m.m2781r(i7);
            this.f5547d = -1;
        }
    }

    /* renamed from: q */
    public void mo2757q(int i7) {
        this.f5545b = i7;
    }

    /* renamed from: r */
    public void mo2758r(C0990k c0990k) {
        this.f5544a = c0990k;
    }

    /* renamed from: s */
    public void mo2746s(int i7) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* renamed from: t */
    public abstract AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c);
}
