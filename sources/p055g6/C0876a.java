package p055g6;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.a */
/* loaded from: classes.dex */
public final class C0876a implements InterfaceC0882g {

    /* renamed from: a */
    public final AtomicReference f5300a;

    public C0876a(C0880e c0880e) {
        this.f5300a = new AtomicReference(c0880e);
    }

    @Override // p055g6.InterfaceC0882g
    public final Iterator iterator() {
        InterfaceC0882g interfaceC0882g = (InterfaceC0882g) this.f5300a.getAndSet(null);
        if (interfaceC0882g != null) {
            return interfaceC0882g.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
