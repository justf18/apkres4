package p086k6;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p110n6.AbstractC1526t;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.j */
/* loaded from: classes.dex */
public final class C1211j extends AbstractC1526t {

    /* renamed from: g */
    public final C1203b f6196g;

    /* renamed from: h */
    public final AtomicReferenceArray f6197h;

    public C1211j(long j7, C1211j c1211j, C1203b c1203b, int i7) {
        super(j7, c1211j, i7);
        this.f6196g = c1203b;
        this.f6197h = new AtomicReferenceArray(AbstractC1205d.f6173b * 2);
    }

    @Override // p110n6.AbstractC1526t
    /* renamed from: f */
    public final int mo3121f() {
        return AbstractC1205d.f6173b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
    
        m3126m(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        p193z5.AbstractC2326h.m5096b(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // p110n6.AbstractC1526t
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo3122g(int r5, p124p5.InterfaceC1639i r6) {
        /*
            r4 = this;
            int r6 = p086k6.AbstractC1205d.f6173b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.f6197h
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.m3124k(r5)
            boolean r1 = r6 instanceof p071i6.InterfaceC1057m1
            k6.b r2 = r4.f6196g
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof p086k6.C1219r
            if (r1 == 0) goto L21
            goto L62
        L21:
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6181j
            if (r6 == r1) goto L59
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6182k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6178g
            if (r6 == r1) goto L11
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6177f
            if (r6 != r1) goto L33
            goto L11
        L33:
            androidx.emoji2.text.s r5 = p086k6.AbstractC1205d.f6180i
            if (r6 == r5) goto L7c
            androidx.emoji2.text.s r5 = p086k6.AbstractC1205d.f6175d
            if (r6 != r5) goto L3c
            goto L7c
        L3c:
            androidx.emoji2.text.s r5 = p086k6.AbstractC1205d.f6183l
            if (r6 != r5) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L59:
            r4.m3126m(r5, r3)
            if (r0 == 0) goto L7c
            p193z5.AbstractC2326h.m5096b(r2)
            return
        L62:
            if (r0 == 0) goto L67
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6181j
            goto L69
        L67:
            androidx.emoji2.text.s r1 = p086k6.AbstractC1205d.f6182k
        L69:
            boolean r6 = r4.m3123j(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.m3126m(r5, r3)
            r6 = r0 ^ 1
            r4.m3125l(r5, r6)
            if (r0 == 0) goto L7c
            p193z5.AbstractC2326h.m5096b(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1211j.mo3122g(int, p5.i):void");
    }

    /* renamed from: j */
    public final boolean m3123j(int i7, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i8 = (i7 * 2) + 1;
        do {
            atomicReferenceArray = this.f6197h;
            if (atomicReferenceArray.compareAndSet(i8, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i8) == obj);
        return false;
    }

    /* renamed from: k */
    public final Object m3124k(int i7) {
        return this.f6197h.get((i7 * 2) + 1);
    }

    /* renamed from: l */
    public final void m3125l(int i7, boolean z6) {
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j8;
        if (z6) {
            C1203b c1203b = this.f6196g;
            AbstractC2326h.m5096b(c1203b);
            long j9 = (this.f6884e * AbstractC1205d.f6173b) + i7;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = C1203b.f6164g;
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = C1203b.f6163f;
            if (!c1203b.m3113t()) {
                while (atomicLongFieldUpdater3.get(c1203b) <= j9) {
                }
                int i8 = AbstractC1205d.f6174c;
                int i9 = 0;
                while (true) {
                    if (i9 < i8) {
                        long j10 = atomicLongFieldUpdater3.get(c1203b);
                        if (j10 == (4611686018427387903L & atomicLongFieldUpdater2.get(c1203b)) && j10 == atomicLongFieldUpdater3.get(c1203b)) {
                            break;
                        } else {
                            i9++;
                        }
                    } else {
                        do {
                            j7 = atomicLongFieldUpdater2.get(c1203b);
                        } while (!atomicLongFieldUpdater2.compareAndSet(c1203b, j7, (j7 & 4611686018427387903L) + 4611686018427387904L));
                        while (true) {
                            long j11 = atomicLongFieldUpdater3.get(c1203b);
                            atomicLongFieldUpdater = C1203b.f6164g;
                            long j12 = atomicLongFieldUpdater.get(c1203b);
                            long j13 = j12 & 4611686018427387903L;
                            boolean z7 = (j12 & 4611686018427387904L) != 0;
                            if (j11 == j13 && j11 == atomicLongFieldUpdater3.get(c1203b)) {
                                break;
                            } else if (!z7) {
                                atomicLongFieldUpdater.compareAndSet(c1203b, j12, 4611686018427387904L + j13);
                            }
                        }
                        do {
                            j8 = atomicLongFieldUpdater.get(c1203b);
                        } while (!atomicLongFieldUpdater.compareAndSet(c1203b, j8, j8 & 4611686018427387903L));
                    }
                }
            }
        }
        m3648h();
    }

    /* renamed from: m */
    public final void m3126m(int i7, Object obj) {
        this.f6197h.lazySet(i7 * 2, obj);
    }

    /* renamed from: n */
    public final void m3127n(int i7, Object obj) {
        this.f6197h.set((i7 * 2) + 1, obj);
    }
}
