package p110n6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.b */
/* loaded from: classes.dex */
public abstract class AbstractC1508b extends AbstractC1522p {

    /* renamed from: a */
    public static final AtomicReferenceFieldUpdater f6850a = AtomicReferenceFieldUpdater.newUpdater(AbstractC1508b.class, Object.class, "_consensus");
    private volatile Object _consensus = AbstractC1507a.f6844a;

    @Override // p110n6.AbstractC1522p
    /* renamed from: a */
    public final Object mo3624a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6850a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C0239s c0239s = AbstractC1507a.f6844a;
        if (obj2 == c0239s) {
            C0239s c0239sMo2932c = mo2932c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c0239s) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c0239s, c0239sMo2932c)) {
                        obj2 = c0239sMo2932c;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != c0239s) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        mo2931b(obj, obj2);
        return obj2;
    }

    /* renamed from: b */
    public abstract void mo2931b(Object obj, Object obj2);

    /* renamed from: c */
    public abstract C0239s mo2932c(Object obj);
}
