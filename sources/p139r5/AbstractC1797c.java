package p139r5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p071i6.C1034f;
import p110n6.AbstractC1507a;
import p110n6.C1513g;
import p124p5.C1635e;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r5.c */
/* loaded from: classes.dex */
public abstract class AbstractC1797c extends AbstractC1795a {

    /* renamed from: d */
    public final InterfaceC1639i f7694d;

    /* renamed from: e */
    public transient InterfaceC1634d f7695e;

    public AbstractC1797c(InterfaceC1634d interfaceC1634d, InterfaceC1639i interfaceC1639i) {
        super(interfaceC1634d);
        this.f7694d = interfaceC1639i;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public InterfaceC1639i mo2561d() {
        InterfaceC1639i interfaceC1639i = this.f7694d;
        AbstractC2326h.m5096b(interfaceC1639i);
        return interfaceC1639i;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: i */
    public void mo4101i() {
        InterfaceC1634d interfaceC1634d = this.f7695e;
        if (interfaceC1634d != null && interfaceC1634d != this) {
            InterfaceC1637g interfaceC1637gMo358l = mo2561d().mo358l(C1635e.f7130c);
            AbstractC2326h.m5096b(interfaceC1637gMo358l);
            C1513g c1513g = (C1513g) interfaceC1634d;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1513g.f6856j;
            while (atomicReferenceFieldUpdater.get(c1513g) == AbstractC1507a.f6847d) {
            }
            Object obj = atomicReferenceFieldUpdater.get(c1513g);
            C1034f c1034f = obj instanceof C1034f ? (C1034f) obj : null;
            if (c1034f != null) {
                c1034f.m2870o();
            }
        }
        this.f7695e = C1796b.f7693c;
    }

    public AbstractC1797c(InterfaceC1634d interfaceC1634d) {
        this(interfaceC1634d, interfaceC1634d != null ? interfaceC1634d.mo2561d() : null);
    }
}
