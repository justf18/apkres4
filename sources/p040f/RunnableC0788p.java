package p040f;

import android.view.ViewGroup;
import java.util.WeakHashMap;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p151t2.C1886g1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.p */
/* loaded from: classes.dex */
public final class RunnableC0788p implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f4964c;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C0798z f4965d;

    public /* synthetic */ RunnableC0788p(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, int i7) {
        this.f4964c = i7;
        this.f4965d = layoutInflaterFactory2C0798z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i7 = this.f4964c;
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = this.f4965d;
        switch (i7) {
            case 0:
                if ((layoutInflaterFactory2C0798z.f5028b0 & 1) != 0) {
                    layoutInflaterFactory2C0798z.m2416v(0);
                }
                if ((layoutInflaterFactory2C0798z.f5028b0 & 4096) != 0) {
                    layoutInflaterFactory2C0798z.m2416v(108);
                }
                layoutInflaterFactory2C0798z.f5027a0 = false;
                layoutInflaterFactory2C0798z.f5028b0 = 0;
                break;
            default:
                layoutInflaterFactory2C0798z.f5049y.showAtLocation(layoutInflaterFactory2C0798z.f5048x, 55, 0, 0);
                C1886g1 c1886g1 = layoutInflaterFactory2C0798z.f5001A;
                if (c1886g1 != null) {
                    c1886g1.m4266b();
                }
                if (layoutInflaterFactory2C0798z.f5002B && (viewGroup = layoutInflaterFactory2C0798z.f5003C) != null) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1900k0.m4316c(viewGroup)) {
                        layoutInflaterFactory2C0798z.f5048x.setAlpha(0.0f);
                        C1886g1 c1886g1M4459a = AbstractC1945z0.m4459a(layoutInflaterFactory2C0798z.f5048x);
                        c1886g1M4459a.m4265a(1.0f);
                        layoutInflaterFactory2C0798z.f5001A = c1886g1M4459a;
                        c1886g1M4459a.m4268d(new C0790r(0, this));
                        break;
                    }
                }
                layoutInflaterFactory2C0798z.f5048x.setAlpha(1.0f);
                layoutInflaterFactory2C0798z.f5048x.setVisibility(0);
                break;
        }
    }
}
