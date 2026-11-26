package p124p5;

import java.io.Serializable;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p5.j */
/* loaded from: classes.dex */
public final class C1640j implements InterfaceC1639i, Serializable {

    /* renamed from: c */
    public static final C1640j f7131c = new C1640j();

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        return this;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        return null;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        AbstractC2326h.m5099e("context", interfaceC1639i);
        return interfaceC1639i;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return obj;
    }
}
