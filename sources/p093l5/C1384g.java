package p093l5;

import java.io.Serializable;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l5.g */
/* loaded from: classes.dex */
public final class C1384g implements InterfaceC1379b, Serializable {

    /* renamed from: c */
    public InterfaceC2208a f6601c;

    /* renamed from: d */
    public volatile Object f6602d;

    /* renamed from: e */
    public final Object f6603e;

    public C1384g(InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("initializer", interfaceC2208a);
        this.f6601c = interfaceC2208a;
        this.f6602d = C1385h.f6604a;
        this.f6603e = this;
    }

    @Override // p093l5.InterfaceC1379b
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f6602d;
        C1385h c1385h = C1385h.f6604a;
        if (obj != c1385h) {
            return obj;
        }
        synchronized (this.f6603e) {
            objInvoke = this.f6602d;
            if (objInvoke == c1385h) {
                InterfaceC2208a interfaceC2208a = this.f6601c;
                AbstractC2326h.m5096b(interfaceC2208a);
                objInvoke = interfaceC2208a.invoke();
                this.f6602d = objInvoke;
                this.f6601c = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f6602d != C1385h.f6604a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
