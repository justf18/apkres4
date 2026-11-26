package p071i6;

import java.util.concurrent.CancellationException;
import p048g.AbstractC0836a;
import p124p5.InterfaceC1634d;
import p125p6.AbstractC1651k;
import p125p6.AbstractRunnableC1648h;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC1020a0 extends AbstractRunnableC1648h {

    /* renamed from: e */
    public int f5692e;

    public AbstractC1020a0(int i7) {
        super(0L, AbstractC1651k.f7167g);
        this.f5692e = i7;
    }

    /* renamed from: c */
    public abstract void mo2847c(Object obj, CancellationException cancellationException);

    /* renamed from: e */
    public abstract InterfaceC1634d mo2848e();

    /* renamed from: f */
    public Throwable mo2849f(Object obj) {
        C1052l c1052l = obj instanceof C1052l ? (C1052l) obj : null;
        if (c1052l != null) {
            return c1052l.f5732a;
        }
        return null;
    }

    /* renamed from: i */
    public final void m2851i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0836a.m2488f(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC2326h.m5096b(th);
        AbstractC1074v.m2915h(new C1072u("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), mo2848e().mo2561d());
    }

    /* renamed from: j */
    public abstract Object mo2852j();

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r13 = this;
            l5.i r0 = p093l5.C1386i.f6605a
            p6.i r1 = r13.f7158d
            p5.d r2 = r13.mo2848e()     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            p193z5.AbstractC2326h.m5097c(r3, r2)     // Catch: java.lang.Throwable -> L25
            n6.g r2 = (p110n6.C1513g) r2     // Catch: java.lang.Throwable -> L25
            r5.c r3 = r2.f6858g     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = r2.f6860i     // Catch: java.lang.Throwable -> L25
            p5.i r4 = r3.mo2561d()     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = p110n6.AbstractC1507a.m3623l(r4, r2)     // Catch: java.lang.Throwable -> L25
            androidx.emoji2.text.s r5 = p110n6.AbstractC1507a.f6849f     // Catch: java.lang.Throwable -> L25
            r6 = 0
            if (r2 == r5) goto L28
            i6.k1 r5 = p071i6.AbstractC1074v.m2923p(r3, r4, r2)     // Catch: java.lang.Throwable -> L25
            goto L29
        L25:
            r2 = move-exception
            goto La1
        L28:
            r5 = r6
        L29:
            p5.i r7 = r3.mo2561d()     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r8 = r13.mo2852j()     // Catch: java.lang.Throwable -> L4c
            java.lang.Throwable r9 = r13.mo2849f(r8)     // Catch: java.lang.Throwable -> L4c
            if (r9 != 0) goto L4e
            int r10 = r13.f5692e     // Catch: java.lang.Throwable -> L4c
            r11 = 1
            if (r10 == r11) goto L41
            r12 = 2
            if (r10 != r12) goto L40
            goto L41
        L40:
            r11 = 0
        L41:
            if (r11 == 0) goto L4e
            i6.r r10 = p071i6.C1066r.f5748d     // Catch: java.lang.Throwable -> L4c
            p5.g r7 = r7.mo358l(r10)     // Catch: java.lang.Throwable -> L4c
            i6.q0 r7 = (p071i6.InterfaceC1065q0) r7     // Catch: java.lang.Throwable -> L4c
            goto L4f
        L4c:
            r3 = move-exception
            goto L95
        L4e:
            r7 = r6
        L4f:
            if (r7 == 0) goto L68
            boolean r10 = r7.mo2902b()     // Catch: java.lang.Throwable -> L4c
            if (r10 != 0) goto L68
            i6.y0 r7 = (p071i6.C1081y0) r7     // Catch: java.lang.Throwable -> L4c
            java.util.concurrent.CancellationException r7 = r7.m2953x()     // Catch: java.lang.Throwable -> L4c
            r13.mo2847c(r8, r7)     // Catch: java.lang.Throwable -> L4c
            l5.e r7 = p048g.AbstractC0836a.m2506t(r7)     // Catch: java.lang.Throwable -> L4c
            r3.mo2562g(r7)     // Catch: java.lang.Throwable -> L4c
            goto L79
        L68:
            if (r9 == 0) goto L72
            l5.e r7 = p048g.AbstractC0836a.m2506t(r9)     // Catch: java.lang.Throwable -> L4c
            r3.mo2562g(r7)     // Catch: java.lang.Throwable -> L4c
            goto L79
        L72:
            java.lang.Object r7 = r13.mo2850h(r8)     // Catch: java.lang.Throwable -> L4c
            r3.mo2562g(r7)     // Catch: java.lang.Throwable -> L4c
        L79:
            if (r5 == 0) goto L81
            boolean r3 = r5.m2898W()     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L84
        L81:
            p110n6.AbstractC1507a.m3617f(r4, r2)     // Catch: java.lang.Throwable -> L25
        L84:
            r1.getClass()     // Catch: java.lang.Throwable -> L88
            goto L8d
        L88:
            r0 = move-exception
            l5.e r0 = p048g.AbstractC0836a.m2506t(r0)
        L8d:
            java.lang.Throwable r0 = p093l5.AbstractC1383f.m3392a(r0)
            r13.m2851i(r6, r0)
            goto Lb1
        L95:
            if (r5 == 0) goto L9d
            boolean r5 = r5.m2898W()     // Catch: java.lang.Throwable -> L25
            if (r5 == 0) goto La0
        L9d:
            p110n6.AbstractC1507a.m3617f(r4, r2)     // Catch: java.lang.Throwable -> L25
        La0:
            throw r3     // Catch: java.lang.Throwable -> L25
        La1:
            r1.getClass()     // Catch: java.lang.Throwable -> La5
            goto Laa
        La5:
            r0 = move-exception
            l5.e r0 = p048g.AbstractC0836a.m2506t(r0)
        Laa:
            java.lang.Throwable r0 = p093l5.AbstractC1383f.m3392a(r0)
            r13.m2851i(r2, r0)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.AbstractC1020a0.run():void");
    }

    /* renamed from: h */
    public Object mo2850h(Object obj) {
        return obj;
    }
}
