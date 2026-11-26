package p170w0;

import androidx.compose.p008ui.platform.C0170o2;
import p010b0.C0416h;
import p011b1.C0429g;
import p011b1.C0453s;
import p126q.C1663j;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w0.m */
/* loaded from: classes.dex */
public final class C2063m {

    /* renamed from: a */
    public final C0453s f8149a;

    /* renamed from: b */
    public final C0170o2 f8150b;

    /* renamed from: c */
    public final C1732b f8151c = new C1732b(15);

    /* renamed from: d */
    public final C0429g f8152d = new C0429g();

    /* renamed from: e */
    public boolean f8153e;

    public C2063m(C0453s c0453s) {
        this.f8149a = c0453s;
        this.f8150b = new C0170o2(c0453s.f2497w.f2397b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:6:0x000b, B:8:0x0022, B:10:0x002c, B:13:0x0031, B:18:0x003a, B:22:0x0043, B:24:0x004b, B:26:0x004f, B:38:0x007a, B:31:0x0058, B:35:0x0061, B:37:0x0072, B:39:0x007d, B:41:0x0091, B:43:0x00b9), top: B:49:0x000b }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m4613a(p170w0.C2061k r19, androidx.compose.p008ui.platform.AndroidComposeView r20, boolean r21) {
        /*
            r18 = this;
            r1 = r18
            b1.g r0 = r1.f8152d
            boolean r2 = r1.f8153e
            r3 = 0
            if (r2 == 0) goto La
            return r3
        La:
            r2 = 1
            r1.f8153e = r2     // Catch: java.lang.Throwable -> L34
            r.b r4 = r1.f8151c     // Catch: java.lang.Throwable -> L34
            r5 = r19
            r6 = r20
            androidx.compose.ui.platform.o2 r4 = r4.m4035x(r5, r6)     // Catch: java.lang.Throwable -> L34
            java.lang.Object r5 = r4.f862d     // Catch: java.lang.Throwable -> L34
            q.j r5 = (p126q.C1663j) r5     // Catch: java.lang.Throwable -> L34
            int r6 = r5.m3891f()     // Catch: java.lang.Throwable -> L34
            r7 = r3
        L20:
            if (r7 >= r6) goto L39
            java.lang.Object r8 = r5.m3892g(r7)     // Catch: java.lang.Throwable -> L34
            w0.i r8 = (p170w0.C2059i) r8     // Catch: java.lang.Throwable -> L34
            boolean r9 = r8.f8123d     // Catch: java.lang.Throwable -> L34
            if (r9 != 0) goto L37
            boolean r8 = r8.f8127h     // Catch: java.lang.Throwable -> L34
            if (r8 == 0) goto L31
            goto L37
        L31:
            int r7 = r7 + 1
            goto L20
        L34:
            r0 = move-exception
            goto Lc4
        L37:
            r6 = r3
            goto L3a
        L39:
            r6 = r2
        L3a:
            int r7 = r5.m3891f()     // Catch: java.lang.Throwable -> L34
            r8 = r3
        L3f:
            androidx.compose.ui.platform.o2 r9 = r1.f8150b
            if (r8 >= r7) goto L7d
            java.lang.Object r10 = r5.m3892g(r8)     // Catch: java.lang.Throwable -> L34
            w0.i r10 = (p170w0.C2059i) r10     // Catch: java.lang.Throwable -> L34
            if (r6 != 0) goto L58
            boolean r11 = r10.f8127h     // Catch: java.lang.Throwable -> L34
            if (r11 != 0) goto L55
            boolean r11 = r10.f8123d     // Catch: java.lang.Throwable -> L34
            if (r11 == 0) goto L55
            r11 = r2
            goto L56
        L55:
            r11 = r3
        L56:
            if (r11 == 0) goto L7a
        L58:
            int r11 = r10.f8128i     // Catch: java.lang.Throwable -> L34
            if (r11 != r2) goto L5f
            r16 = r2
            goto L61
        L5f:
            r16 = r3
        L61:
            b1.s r12 = r1.f8149a     // Catch: java.lang.Throwable -> L34
            long r13 = r10.f8122c     // Catch: java.lang.Throwable -> L34
            b1.g r15 = r1.f8152d     // Catch: java.lang.Throwable -> L34
            r17 = 1
            r12.m1571r(r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L34
            boolean r11 = r0.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r11 != 0) goto L7a
            long r10 = r10.f8120a     // Catch: java.lang.Throwable -> L34
            r9.m605q(r10, r0)     // Catch: java.lang.Throwable -> L34
            r0.clear()     // Catch: java.lang.Throwable -> L34
        L7a:
            int r8 = r8 + 1
            goto L3f
        L7d:
            java.lang.Object r0 = r9.f863e     // Catch: java.lang.Throwable -> L34
            r.b r0 = (p134r.C1732b) r0     // Catch: java.lang.Throwable -> L34
            r0.m4036y()     // Catch: java.lang.Throwable -> L34
            r0 = r21
            boolean r0 = r9.m607s(r4, r0)     // Catch: java.lang.Throwable -> L34
            int r2 = r5.m3891f()     // Catch: java.lang.Throwable -> L34
            r4 = r3
        L8f:
            if (r4 >= r2) goto Lc1
            java.lang.Object r6 = r5.m3892g(r4)     // Catch: java.lang.Throwable -> L34
            w0.i r6 = (p170w0.C2059i) r6     // Catch: java.lang.Throwable -> L34
            long r7 = r6.f8126g     // Catch: java.lang.Throwable -> L34
            long r9 = r6.f8122c     // Catch: java.lang.Throwable -> L34
            float r11 = p112o0.C1535c.m3660b(r9)     // Catch: java.lang.Throwable -> L34
            float r12 = p112o0.C1535c.m3660b(r7)     // Catch: java.lang.Throwable -> L34
            float r11 = r11 - r12
            float r9 = p112o0.C1535c.m3661c(r9)     // Catch: java.lang.Throwable -> L34
            float r7 = p112o0.C1535c.m3661c(r7)     // Catch: java.lang.Throwable -> L34
            float r9 = r9 - r7
            long r7 = p101m5.AbstractC1445k.m3508g(r11, r9)     // Catch: java.lang.Throwable -> L34
            long r9 = p112o0.C1535c.f6902b     // Catch: java.lang.Throwable -> L34
            boolean r7 = p112o0.C1535c.m3659a(r7, r9)     // Catch: java.lang.Throwable -> L34
            if (r7 != 0) goto Lbe
            w0.f r6 = r6.f8132m     // Catch: java.lang.Throwable -> L34
            r6.getClass()     // Catch: java.lang.Throwable -> L34
        Lbe:
            int r4 = r4 + 1
            goto L8f
        Lc1:
            r1.f8153e = r3
            return r0
        Lc4:
            r1.f8153e = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p170w0.C2063m.m4613a(w0.k, androidx.compose.ui.platform.AndroidComposeView, boolean):int");
    }

    /* renamed from: b */
    public final void m4614b() {
        if (this.f8153e) {
            return;
        }
        ((C1663j) this.f8151c.f7427d).m3886a();
        C1732b c1732b = (C1732b) this.f8150b.f863e;
        C0416h c0416h = (C0416h) c1732b.f7427d;
        int i7 = c0416h.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                ((C2055e) objArr[i8]).m4610A();
                i8++;
            } while (i8 < i7);
        }
        ((C0416h) c1732b.f7427d).m1431f();
    }
}
