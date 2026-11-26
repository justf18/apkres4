package p011b1;

import androidx.compose.p008ui.platform.C0175q;
import p065i0.C0996q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.u0 */
/* loaded from: classes.dex */
public final class C0458u0 {

    /* renamed from: a */
    public final C0996q f2510a;

    /* renamed from: b */
    public final C0440l0 f2511b = C0440l0.f2417k;

    /* renamed from: c */
    public final C0440l0 f2512c = C0440l0.f2418l;

    /* renamed from: d */
    public final C0440l0 f2513d = C0440l0.f2419m;

    /* renamed from: e */
    public final C0440l0 f2514e = C0440l0.f2413g;

    /* renamed from: f */
    public final C0440l0 f2515f = C0440l0.f2414h;

    /* renamed from: g */
    public final C0440l0 f2516g = C0440l0.f2415i;

    /* renamed from: h */
    public final C0440l0 f2517h = C0440l0.f2416j;

    public C0458u0(C0175q c0175q) {
        this.f2510a = new C0996q(c0175q);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021 A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000b, B:7:0x000e, B:13:0x001d, B:15:0x0021, B:10:0x0018), top: B:33:0x0005 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1592a(p011b1.InterfaceC0456t0 r9, p186y5.InterfaceC2210c r10, p186y5.InterfaceC2208a r11) {
        /*
            r8 = this;
            i0.q r0 = r8.f2510a
            b0.h r1 = r0.f5594f
            monitor-enter(r1)
            b0.h r2 = r0.f5594f     // Catch: java.lang.Throwable -> La3
            int r3 = r2.f2331e     // Catch: java.lang.Throwable -> La3
            if (r3 <= 0) goto L1c
            java.lang.Object[] r4 = r2.f2329c     // Catch: java.lang.Throwable -> La3
            r5 = 0
        Le:
            r6 = r4[r5]     // Catch: java.lang.Throwable -> La3
            r7 = r6
            i0.p r7 = (p065i0.C0995p) r7     // Catch: java.lang.Throwable -> La3
            y5.c r7 = r7.f5577a     // Catch: java.lang.Throwable -> La3
            if (r7 != r10) goto L18
            goto L1d
        L18:
            int r5 = r5 + 1
            if (r5 < r3) goto Le
        L1c:
            r6 = 0
        L1d:
            i0.p r6 = (p065i0.C0995p) r6     // Catch: java.lang.Throwable -> La3
            if (r6 != 0) goto L32
            i0.p r6 = new i0.p     // Catch: java.lang.Throwable -> La3
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>"
            p193z5.AbstractC2326h.m5097c(r3, r10)     // Catch: java.lang.Throwable -> La3
            r3 = 1
            p193z5.AbstractC2334p.m5110d(r3, r10)     // Catch: java.lang.Throwable -> La3
            r6.<init>(r10)     // Catch: java.lang.Throwable -> La3
            r2.m1427b(r6)     // Catch: java.lang.Throwable -> La3
        L32:
            monitor-exit(r1)
            i0.p r10 = r0.f5596h
            long r1 = r0.f5597i
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L87
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            long r3 = r3.getId()
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L4a
            goto L87
        L4a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Detected multithreaded access to SnapshotStateObserver: previousThreadId="
            r9.<init>(r10)
            r9.append(r1)
            java.lang.String r10 = "), currentThread={id="
            r9.append(r10)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            long r10 = r10.getId()
            r9.append(r10)
            java.lang.String r10 = ", name="
            r9.append(r10)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L87:
            r0.f5596h = r6     // Catch: java.lang.Throwable -> L9d
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L9d
            long r3 = r3.getId()     // Catch: java.lang.Throwable -> L9d
            r0.f5597i = r3     // Catch: java.lang.Throwable -> L9d
            androidx.compose.ui.platform.p0 r3 = r0.f5593e     // Catch: java.lang.Throwable -> L9d
            r6.m2787b(r9, r3, r11)     // Catch: java.lang.Throwable -> L9d
            r0.f5596h = r10
            r0.f5597i = r1
            return
        L9d:
            r9 = move-exception
            r0.f5596h = r10
            r0.f5597i = r1
            throw r9
        La3:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0458u0.m1592a(b1.t0, y5.c, y5.a):void");
    }
}
