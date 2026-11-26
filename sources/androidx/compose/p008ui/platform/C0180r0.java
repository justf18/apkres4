package androidx.compose.p008ui.platform;

import p011b1.InterfaceC0454s0;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.r0 */
/* loaded from: classes.dex */
public final class C0180r0 extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: c */
    public final /* synthetic */ int f885c = 0;

    /* renamed from: d */
    public final /* synthetic */ C0111b1 f886d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2212e f887e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC0454s0 f888f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180r0(AndroidComposeView androidComposeView, C0111b1 c0111b1, InterfaceC2212e interfaceC2212e) {
        super(2);
        this.f888f = androidComposeView;
        this.f886d = c0111b1;
        this.f887e = interfaceC2212e;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    @Override // p186y5.InterfaceC2212e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
        /*
            r3 = this;
            int r0 = r3.f885c
            switch(r0) {
                case 0: goto L1e;
                default: goto L5;
            }
        L5:
            z.l r4 = (p187z.InterfaceC2247l) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            r5 = 73
            int r5 = p187z.AbstractC2253n.m4983y(r5)
            b1.s0 r0 = r3.f888f
            androidx.compose.ui.platform.b1 r1 = r3.f886d
            y5.e r2 = r3.f887e
            androidx.compose.p008ui.platform.AbstractC0145i1.m424a(r0, r1, r2, r4, r5)
            l5.i r4 = p093l5.C1386i.f6605a
            return r4
        L1e:
            z.l r4 = (p187z.InterfaceC2247l) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 11
            r0 = 2
            if (r5 != r0) goto L39
            r5 = r4
            z.m r5 = (p187z.C2250m) r5
            boolean r0 = r5.m4946o()
            if (r0 != 0) goto L35
            goto L39
        L35:
            r5.m4956z()
            goto L46
        L39:
            b1.s0 r5 = r3.f888f
            androidx.compose.ui.platform.AndroidComposeView r5 = (androidx.compose.p008ui.platform.AndroidComposeView) r5
            y5.e r0 = r3.f887e
            r1 = 72
            androidx.compose.ui.platform.b1 r2 = r3.f886d
            androidx.compose.p008ui.platform.AbstractC0145i1.m424a(r5, r2, r0, r4, r1)
        L46:
            l5.i r4 = p093l5.C1386i.f6605a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0180r0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180r0(InterfaceC0454s0 interfaceC0454s0, C0111b1 c0111b1, InterfaceC2212e interfaceC2212e, int i7) {
        super(2);
        this.f888f = interfaceC0454s0;
        this.f886d = c0111b1;
        this.f887e = interfaceC2212e;
    }
}
