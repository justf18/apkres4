package p151t2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.m0 */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC1906m0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public C1879e2 f7829a = null;

    /* renamed from: b */
    public final /* synthetic */ View f7830b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1935w f7831c;

    public ViewOnApplyWindowInsetsListenerC1906m0(View view, InterfaceC1935w interfaceC1935w) {
        this.f7830b = view;
        this.f7831c = interfaceC1935w;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C1879e2 c1879e2M4254h = C1879e2.m4254h(view, windowInsets);
        int i7 = Build.VERSION.SDK_INT;
        InterfaceC1935w interfaceC1935w = this.f7831c;
        if (i7 < 30) {
            AbstractC1909n0.m4338a(windowInsets, this.f7830b);
            if (c1879e2M4254h.equals(this.f7829a)) {
                return interfaceC1935w.mo84l(view, c1879e2M4254h).m4260g();
            }
        }
        this.f7829a = c1879e2M4254h;
        C1879e2 c1879e2Mo84l = interfaceC1935w.mo84l(view, c1879e2M4254h);
        if (i7 >= 30) {
            return c1879e2Mo84l.m4260g();
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(view);
        return c1879e2Mo84l.m4260g();
    }
}
