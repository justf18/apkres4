package p193z5;

import p047f6.InterfaceC0833a;
import p093l5.InterfaceC1378a;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.g */
/* loaded from: classes.dex */
public abstract class AbstractC2325g extends AbstractC2320b implements InterfaceC2324f, InterfaceC0833a, InterfaceC1378a {

    /* renamed from: i */
    public final int f9477i;

    /* renamed from: j */
    public final int f9478j;

    public AbstractC2325g(int i7, Class cls, String str, String str2, int i8) {
        this(i7, C2319a.f9467c, cls, str, str2, i8, 0);
    }

    @Override // p193z5.AbstractC2320b
    /* renamed from: a */
    public final InterfaceC0833a mo3630a() {
        AbstractC2332n.f9484a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2325g) {
            AbstractC2325g abstractC2325g = (AbstractC2325g) obj;
            return this.f9471f.equals(abstractC2325g.f9471f) && this.f9472g.equals(abstractC2325g.f9472g) && this.f9478j == abstractC2325g.f9478j && this.f9477i == abstractC2325g.f9477i && AbstractC2326h.m5095a(this.f9469d, abstractC2325g.f9469d) && m5092b().equals(abstractC2325g.m5092b());
        }
        if (!(obj instanceof AbstractC2325g)) {
            return false;
        }
        InterfaceC0833a interfaceC0833a = this.f9468c;
        if (interfaceC0833a == null) {
            mo3630a();
            this.f9468c = this;
            interfaceC0833a = this;
        }
        return obj.equals(interfaceC0833a);
    }

    @Override // p193z5.InterfaceC2324f
    public final int getArity() {
        return this.f9477i;
    }

    public final int hashCode() {
        m5092b();
        return this.f9472g.hashCode() + ((this.f9471f.hashCode() + (m5092b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC0833a interfaceC0833a = this.f9468c;
        if (interfaceC0833a == null) {
            mo3630a();
            this.f9468c = this;
            interfaceC0833a = this;
        }
        if (interfaceC0833a != this) {
            return interfaceC0833a.toString();
        }
        String str = this.f9471f;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC2233g0.m4895b("function ", str, " (Kotlin reflection is not available)");
    }

    public AbstractC2325g(int i7, Object obj, Class cls, String str, String str2, int i8, int i9) {
        super(obj, cls, str, str2, (i8 & 1) == 1);
        this.f9477i = i7;
        this.f9478j = 0;
    }
}
