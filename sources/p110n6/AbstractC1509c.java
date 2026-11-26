package p110n6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p086k6.C1211j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.c */
/* loaded from: classes.dex */
public abstract class AbstractC1509c {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f6851c = AtomicReferenceFieldUpdater.newUpdater(AbstractC1509c.class, Object.class, "_next");

    /* renamed from: d */
    public static final AtomicReferenceFieldUpdater f6852d = AtomicReferenceFieldUpdater.newUpdater(AbstractC1509c.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public AbstractC1509c(C1211j c1211j) {
        this._prev = c1211j;
    }

    /* renamed from: a */
    public final void m3625a() {
        f6852d.lazySet(this, null);
    }

    /* renamed from: b */
    public final AbstractC1509c m3626b() {
        Object obj = f6851c.get(this);
        if (obj == AbstractC1507a.f6845b) {
            return null;
        }
        return (AbstractC1509c) obj;
    }

    /* renamed from: c */
    public abstract boolean mo3627c();

    /* renamed from: d */
    public final void m3628d() {
        AbstractC1509c abstractC1509cM3626b;
        if (m3626b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6852d;
            AbstractC1509c abstractC1509c = (AbstractC1509c) atomicReferenceFieldUpdater.get(this);
            while (abstractC1509c != null && abstractC1509c.mo3627c()) {
                abstractC1509c = (AbstractC1509c) atomicReferenceFieldUpdater.get(abstractC1509c);
            }
            AbstractC1509c abstractC1509cM3626b2 = m3626b();
            AbstractC2326h.m5096b(abstractC1509cM3626b2);
            while (abstractC1509cM3626b2.mo3627c() && (abstractC1509cM3626b = abstractC1509cM3626b2.m3626b()) != null) {
                abstractC1509cM3626b2 = abstractC1509cM3626b;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(abstractC1509cM3626b2);
                AbstractC1509c abstractC1509c2 = ((AbstractC1509c) obj) == null ? null : abstractC1509c;
                while (!atomicReferenceFieldUpdater.compareAndSet(abstractC1509cM3626b2, obj, abstractC1509c2)) {
                    if (atomicReferenceFieldUpdater.get(abstractC1509cM3626b2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC1509c != null) {
                f6851c.set(abstractC1509c, abstractC1509cM3626b2);
            }
            if (!abstractC1509cM3626b2.mo3627c() || abstractC1509cM3626b2.m3626b() == null) {
                if (abstractC1509c == null || !abstractC1509c.mo3627c()) {
                    return;
                }
            }
        }
    }
}
