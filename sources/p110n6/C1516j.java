package p110n6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p071i6.AbstractC1074v;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.j */
/* loaded from: classes.dex */
public class C1516j {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f6868c = AtomicReferenceFieldUpdater.newUpdater(C1516j.class, Object.class, "_next");

    /* renamed from: d */
    public static final AtomicReferenceFieldUpdater f6869d = AtomicReferenceFieldUpdater.newUpdater(C1516j.class, Object.class, "_prev");

    /* renamed from: e */
    public static final AtomicReferenceFieldUpdater f6870e = AtomicReferenceFieldUpdater.newUpdater(C1516j.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        r6 = ((p110n6.C1523q) r6).f6881a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p110n6.C1516j m3632f() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p110n6.C1516j.f6869d
            java.lang.Object r1 = r0.get(r9)
            n6.j r1 = (p110n6.C1516j) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p110n6.C1516j.f6868c
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            goto L2d
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            goto L2d
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.mo2855j()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            if (r6 != 0) goto L2e
        L2d:
            return r3
        L2e:
            boolean r7 = r6 instanceof p110n6.AbstractC1522p
            if (r7 == 0) goto L38
            n6.p r6 = (p110n6.AbstractC1522p) r6
            r6.mo3624a(r3)
            goto L0
        L38:
            boolean r7 = r6 instanceof p110n6.C1523q
            if (r7 == 0) goto L58
            if (r4 == 0) goto L51
            n6.q r6 = (p110n6.C1523q) r6
            n6.j r6 = r6.f6881a
        L42:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L4a
            r3 = r4
            goto La
        L4a:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L42
            goto L0
        L51:
            java.lang.Object r3 = r0.get(r3)
            n6.j r3 = (p110n6.C1516j) r3
            goto Lb
        L58:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            p193z5.AbstractC2326h.m5097c(r4, r6)
            r4 = r6
            n6.j r4 = (p110n6.C1516j) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: p110n6.C1516j.m3632f():n6.j");
    }

    /* renamed from: g */
    public final void m3633g(C1516j c1516j) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6869d;
            C1516j c1516j2 = (C1516j) atomicReferenceFieldUpdater.get(c1516j);
            if (m3634h() != c1516j) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c1516j, c1516j2, this)) {
                if (atomicReferenceFieldUpdater.get(c1516j) != c1516j2) {
                    break;
                }
            }
            if (mo2855j()) {
                c1516j.m3632f();
                return;
            }
            return;
        }
    }

    /* renamed from: h */
    public final Object m3634h() {
        while (true) {
            Object obj = f6868c.get(this);
            if (!(obj instanceof AbstractC1522p)) {
                return obj;
            }
            ((AbstractC1522p) obj).mo3624a(this);
        }
    }

    /* renamed from: i */
    public final C1516j m3635i() {
        C1516j c1516j;
        Object objM3634h = m3634h();
        C1523q c1523q = objM3634h instanceof C1523q ? (C1523q) objM3634h : null;
        if (c1523q != null && (c1516j = c1523q.f6881a) != null) {
            return c1516j;
        }
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", objM3634h);
        return (C1516j) objM3634h;
    }

    /* renamed from: j */
    public boolean mo2855j() {
        return m3634h() instanceof C1523q;
    }

    public String toString() {
        return new C1515i(this, AbstractC1074v.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + AbstractC1074v.m2913f(this);
    }
}
