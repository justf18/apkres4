package p086k6;

import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2332n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.m */
/* loaded from: classes.dex */
public final class C1214m extends C1203b {

    /* renamed from: m */
    public final int f6198m;

    public C1214m(int i7, int i8) {
        super(i7);
        this.f6198m = i8;
        if (i8 != 1) {
            if (i7 < 1) {
                throw new IllegalArgumentException(AbstractC2233g0.m4894a("Buffered channel capacity must be at least 1, but ", i7, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC2332n.m5105a(C1203b.class).m5094b() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b5, code lost:
    
        return r8;
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3128B(java.lang.Object r17, boolean r18) {
        /*
            r16 = this;
            r0 = r16
            l5.i r8 = p093l5.C1386i.f6605a
            int r1 = r0.f6198m
            r9 = 3
            if (r1 != r9) goto L18
            java.lang.Object r1 = super.mo3103i(r17)
            boolean r2 = r1 instanceof p086k6.C1209h
            if (r2 == 0) goto L17
            boolean r2 = r1 instanceof p086k6.C1208g
            if (r2 == 0) goto L16
            goto L17
        L16:
            return r8
        L17:
            return r1
        L18:
            androidx.emoji2.text.s r6 = p086k6.AbstractC1205d.f6175d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p086k6.C1203b.f6165h
            java.lang.Object r1 = r1.get(r0)
            k6.j r1 = (p086k6.C1211j) r1
        L22:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = p086k6.C1203b.f6161d
            long r2 = r2.getAndIncrement(r0)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r0.m3111r(r2, r7)
            int r10 = p086k6.AbstractC1205d.f6173b
            long r11 = (long) r10
            long r2 = r4 / r11
            long r13 = r4 % r11
            int r13 = (int) r13
            long r14 = r1.f6884e
            int r14 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r14 == 0) goto L54
            k6.j r2 = p086k6.C1203b.m3092a(r0, r2, r1)
            if (r2 != 0) goto L53
            if (r7 == 0) goto L22
            java.lang.Throwable r1 = r0.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        L53:
            r1 = r2
        L54:
            r3 = r17
            r2 = r13
            int r13 = p086k6.C1203b.m3094d(r0, r1, r2, r3, r4, r6, r7)
            if (r13 == 0) goto Lb6
            r3 = 1
            if (r13 == r3) goto Lb5
            r3 = 2
            if (r13 == r3) goto L8f
            if (r13 == r9) goto L87
            r2 = 4
            if (r13 == r2) goto L70
            r2 = 5
            if (r13 == r2) goto L6c
            goto L22
        L6c:
            r1.m3625a()
            goto L22
        L70:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = p086k6.C1203b.f6162e
            long r2 = r2.get(r0)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7d
            r1.m3625a()
        L7d:
            java.lang.Throwable r1 = r0.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected"
            r1.<init>(r2)
            throw r1
        L8f:
            if (r7 == 0) goto L9e
            r1.m3648h()
            java.lang.Throwable r1 = r0.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        L9e:
            boolean r3 = r6 instanceof p071i6.InterfaceC1057m1
            if (r3 == 0) goto La5
            i6.m1 r6 = (p071i6.InterfaceC1057m1) r6
            goto La6
        La5:
            r6 = 0
        La6:
            if (r6 == 0) goto Lad
            int r13 = r2 + r10
            r6.mo2865b(r1, r13)
        Lad:
            long r3 = r1.f6884e
            long r3 = r3 * r11
            long r1 = (long) r2
            long r3 = r3 + r1
            r0.m3105k(r3)
        Lb5:
            return r8
        Lb6:
            r1.m3625a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1214m.m3128B(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // p086k6.C1203b, p086k6.InterfaceC1218q
    /* renamed from: h */
    public final Object mo3102h(Object obj, InterfaceC1634d interfaceC1634d) throws Throwable {
        if (m3128B(obj, true) instanceof C1208g) {
            throw m3109o();
        }
        return C1386i.f6605a;
    }

    @Override // p086k6.C1203b, p086k6.InterfaceC1218q
    /* renamed from: i */
    public final Object mo3103i(Object obj) {
        return m3128B(C1386i.f6605a, false);
    }

    @Override // p086k6.C1203b
    /* renamed from: s */
    public final boolean mo3112s() {
        return this.f6198m == 2;
    }
}
