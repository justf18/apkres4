package androidx.compose.p008ui.platform;

import p093l5.C1386i;
import p107n3.C1501d;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.l1 */
/* loaded from: classes.dex */
public final class C0157l1 extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ boolean f815c;

    /* renamed from: d */
    public final /* synthetic */ C1501d f816d;

    /* renamed from: e */
    public final /* synthetic */ String f817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0157l1(boolean z6, C1501d c1501d, String str) {
        super(0);
        this.f815c = z6;
        this.f816d = c1501d;
        this.f817e = str;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        if (this.f815c) {
            C1501d c1501d = this.f816d;
            c1501d.getClass();
            String str = this.f817e;
            AbstractC2326h.m5099e("key", str);
            c1501d.f6819a.mo3580b(str);
        }
        return C1386i.f6605a;
    }
}
