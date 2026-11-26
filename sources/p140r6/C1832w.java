package p140r6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.w */
/* loaded from: classes.dex */
public final class C1832w implements InterfaceC1811e0 {

    /* renamed from: c */
    public final InterfaceC1822m f7744c;

    /* renamed from: d */
    public final C1820k f7745d;

    /* renamed from: e */
    public C1835z f7746e;

    /* renamed from: f */
    public int f7747f;

    /* renamed from: g */
    public boolean f7748g;

    /* renamed from: h */
    public long f7749h;

    public C1832w(InterfaceC1822m interfaceC1822m) {
        this.f7744c = interfaceC1822m;
        C1820k c1820kMo4153a = interfaceC1822m.mo4153a();
        this.f7745d = c1820kMo4153a;
        C1835z c1835z = c1820kMo4153a.f7722c;
        this.f7746e = c1835z;
        this.f7747f = c1835z != null ? c1835z.f7757b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7748g = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f7757b) goto L15;
     */
    @Override // p140r6.InterfaceC1811e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(p140r6.C1820k r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            p193z5.AbstractC2326h.m5099e(r0, r9)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6b
            boolean r3 = r8.f7748g
            if (r3 != 0) goto L63
            r6.z r3 = r8.f7746e
            r6.k r4 = r8.f7745d
            if (r3 == 0) goto L2b
            r6.z r5 = r4.f7722c
            if (r3 != r5) goto L23
            int r3 = r8.f7747f
            p193z5.AbstractC2326h.m5096b(r5)
            int r5 = r5.f7757b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f7749h
            r2 = 1
            long r0 = r0 + r2
            r6.m r2 = r8.f7744c
            boolean r0 = r2.mo4163k(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            r6.z r0 = r8.f7746e
            if (r0 != 0) goto L4c
            r6.z r0 = r4.f7722c
            if (r0 == 0) goto L4c
            r8.f7746e = r0
            int r0 = r0.f7757b
            r8.f7747f = r0
        L4c:
            long r0 = r4.f7723d
            long r2 = r8.f7749h
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            r6.k r2 = r8.f7745d
            long r3 = r8.f7749h
            r5 = r9
            r2.m4157e(r3, r5, r6)
            long r9 = r8.f7749h
            long r9 = r9 + r6
            r8.f7749h = r9
            return r6
        L63:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6b:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = androidx.activity.AbstractC0068h.m149i(r9, r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p140r6.C1832w.read(r6.k, long):long");
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        return this.f7744c.timeout();
    }
}
