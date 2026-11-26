package androidx.compose.p008ui.platform;

import android.view.View;
import androidx.lifecycle.InterfaceC0332t;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;
import p187z.C2240i1;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.y2 */
/* loaded from: classes.dex */
public final class C0210y2 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public int f971g;

    /* renamed from: h */
    public /* synthetic */ Object f972h;

    /* renamed from: i */
    public final /* synthetic */ C2331m f973i;

    /* renamed from: j */
    public final /* synthetic */ C2240i1 f974j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC0332t f975k;

    /* renamed from: l */
    public final /* synthetic */ C0103xff837ba9 f976l;

    /* renamed from: m */
    public final /* synthetic */ View f977m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0210y2(C2331m c2331m, C2240i1 c2240i1, InterfaceC0332t interfaceC0332t, C0103xff837ba9 c0103xff837ba9, View view, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f973i = c2331m;
        this.f974j = c2240i1;
        this.f975k = interfaceC0332t;
        this.f976l = c0103xff837ba9;
        this.f977m = view;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        C0210y2 c0210y2 = new C0210y2(this.f973i, this.f974j, this.f975k, this.f976l, this.f977m, interfaceC1634d);
        c0210y2.f972h = obj;
        return c0210y2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            q5.a r0 = p132q5.EnumC1729a.f7419c
            int r1 = r10.f971g
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r2 = r10.f976l
            androidx.lifecycle.t r3 = r10.f975k
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L20
            if (r1 != r4) goto L18
            java.lang.Object r0 = r10.f972h
            i6.q0 r0 = (p071i6.InterfaceC1065q0) r0
            p048g.AbstractC0836a.m2485d0(r11)     // Catch: java.lang.Throwable -> L16
            goto L6a
        L16:
            r11 = move-exception
            goto L7d
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            p048g.AbstractC0836a.m2485d0(r11)
            java.lang.Object r11 = r10.f972h
            i6.t r11 = (p071i6.InterfaceC1070t) r11
            z5.m r1 = r10.f973i     // Catch: java.lang.Throwable -> L58
            java.lang.Object r1 = r1.f9483c     // Catch: java.lang.Throwable -> L58
            androidx.compose.ui.platform.q1 r1 = (androidx.compose.p008ui.platform.C0177q1) r1     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L5b
            android.view.View r6 = r10.f977m     // Catch: java.lang.Throwable -> L58
            android.content.Context r6 = r6.getContext()     // Catch: java.lang.Throwable -> L58
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L58
            l6.b0 r6 = androidx.compose.p008ui.platform.AbstractC0113b3.m374a(r6)     // Catch: java.lang.Throwable -> L58
            java.lang.Object r7 = r6.getValue()     // Catch: java.lang.Throwable -> L58
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L58
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L58
            z.t0 r8 = r1.f880c     // Catch: java.lang.Throwable -> L58
            r8.m5054g(r7)     // Catch: java.lang.Throwable -> L58
            androidx.compose.ui.platform.t2 r7 = new androidx.compose.ui.platform.t2     // Catch: java.lang.Throwable -> L58
            r8 = 1
            r7.<init>(r6, r1, r5, r8)     // Catch: java.lang.Throwable -> L58
            r1 = 3
            i6.e1 r11 = p071i6.AbstractC1074v.m2917j(r11, r5, r7, r1)     // Catch: java.lang.Throwable -> L58
            goto L5c
        L58:
            r11 = move-exception
            r0 = r5
            goto L7d
        L5b:
            r11 = r5
        L5c:
            z.i1 r1 = r10.f974j     // Catch: java.lang.Throwable -> L79
            r10.f972h = r11     // Catch: java.lang.Throwable -> L79
            r10.f971g = r4     // Catch: java.lang.Throwable -> L79
            java.lang.Object r1 = r1.m4913l(r10)     // Catch: java.lang.Throwable -> L79
            if (r1 != r0) goto L69
            return r0
        L69:
            r0 = r11
        L6a:
            if (r0 == 0) goto L6f
            r0.mo2903c(r5)
        L6f:
            androidx.lifecycle.o r11 = r3.getLifecycle()
            r11.mo1039b(r2)
            l5.i r11 = p093l5.C1386i.f6605a
            return r11
        L79:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
        L7d:
            if (r0 == 0) goto L82
            r0.mo2903c(r5)
        L82:
            androidx.lifecycle.o r0 = r3.getLifecycle()
            r0.mo1039b(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0210y2.mo381h(java.lang.Object):java.lang.Object");
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0210y2) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }
}
