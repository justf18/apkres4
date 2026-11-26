package p094l6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p102m6.AbstractC1459b;
import p102m6.AbstractC1460c;
import p102m6.AbstractC1461d;
import p124p5.InterfaceC1634d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.e0 */
/* loaded from: classes.dex */
public final class C1397e0 extends AbstractC1461d {

    /* renamed from: a */
    public static final AtomicReferenceFieldUpdater f6629a = AtomicReferenceFieldUpdater.newUpdater(C1397e0.class, Object.class, "_state");
    private volatile Object _state;

    @Override // p102m6.AbstractC1461d
    /* renamed from: a */
    public final boolean mo3397a(AbstractC1459b abstractC1459b) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6629a;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, AbstractC1412t.f6680b);
        return true;
    }

    @Override // p102m6.AbstractC1461d
    /* renamed from: b */
    public final InterfaceC1634d[] mo3398b(AbstractC1459b abstractC1459b) {
        f6629a.set(this, null);
        return AbstractC1460c.f6727a;
    }
}
