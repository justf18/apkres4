package p080k;

import p001a0.C0001a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.e */
/* loaded from: classes.dex */
public final class RunnableC1147e implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ C1149f f5930c;

    /* renamed from: d */
    public final /* synthetic */ C1159o f5931d;

    /* renamed from: e */
    public final /* synthetic */ MenuC1157m f5932e;

    /* renamed from: f */
    public final /* synthetic */ C0001a f5933f;

    public RunnableC1147e(C0001a c0001a, C1149f c1149f, C1159o c1159o, MenuC1157m menuC1157m) {
        this.f5933f = c0001a;
        this.f5930c = c1149f;
        this.f5931d = c1159o;
        this.f5932e = menuC1157m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnKeyListenerC1151g viewOnKeyListenerC1151g = (ViewOnKeyListenerC1151g) this.f5933f.f9d;
        C1149f c1149f = this.f5930c;
        if (c1149f != null) {
            viewOnKeyListenerC1151g.f5959B = true;
            c1149f.f5954b.m3028c(false);
            viewOnKeyListenerC1151g.f5959B = false;
        }
        C1159o c1159o = this.f5931d;
        if (c1159o.isEnabled() && c1159o.hasSubMenu()) {
            this.f5932e.m3034q(c1159o, null, 4);
        }
    }
}
