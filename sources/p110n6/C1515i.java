package p110n6;

import androidx.activity.AbstractC0068h;
import p047f6.InterfaceC0833a;
import p047f6.InterfaceC0835c;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2320b;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2332n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C1515i extends AbstractC2320b implements InterfaceC2208a, InterfaceC0835c {

    /* renamed from: i */
    public final boolean f6867i;

    public C1515i(Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, true);
        this.f6867i = false;
    }

    @Override // p193z5.AbstractC2320b
    /* renamed from: a */
    public final InterfaceC0833a mo3630a() {
        AbstractC2332n.f9484a.getClass();
        return this;
    }

    /* renamed from: d */
    public final InterfaceC0833a m3631d() {
        if (this.f6867i) {
            return this;
        }
        InterfaceC0833a interfaceC0833a = this.f9468c;
        if (interfaceC0833a != null) {
            return interfaceC0833a;
        }
        mo3630a();
        this.f9468c = this;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1515i) {
            C1515i c1515i = (C1515i) obj;
            return m5092b().equals(c1515i.m5092b()) && this.f9471f.equals(c1515i.f9471f) && this.f9472g.equals(c1515i.f9472g) && AbstractC2326h.m5095a(this.f9469d, c1515i.f9469d);
        }
        if (obj instanceof InterfaceC0835c) {
            return obj.equals(m3631d());
        }
        return false;
    }

    public final int hashCode() {
        return this.f9472g.hashCode() + ((this.f9471f.hashCode() + (m5092b().hashCode() * 31)) * 31);
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        return this.f9469d.getClass().getSimpleName();
    }

    public final String toString() {
        InterfaceC0833a interfaceC0833aM3631d = m3631d();
        return interfaceC0833aM3631d != this ? interfaceC0833aM3631d.toString() : AbstractC0068h.m152l(new StringBuilder("property "), this.f9471f, " (Kotlin reflection is not available)");
    }
}
