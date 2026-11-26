package p087l;

import android.view.View;
import androidx.appcompat.widget.ScrollingTabContainerView;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.h */
/* loaded from: classes.dex */
public final class RunnableC1255h implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6263c;

    /* renamed from: d */
    public final Object f6264d;

    /* renamed from: e */
    public final /* synthetic */ Object f6265e;

    public /* synthetic */ RunnableC1255h(int i7, Object obj, Object obj2) {
        this.f6263c = i7;
        this.f6265e = obj;
        this.f6264d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1155k interfaceC1155k;
        switch (this.f6263c) {
            case 0:
                C1245f c1245f = (C1245f) this.f6264d;
                C1270k c1270k = (C1270k) this.f6265e;
                MenuC1157m menuC1157m = c1270k.f6300e;
                if (menuC1157m != null && (interfaceC1155k = menuC1157m.f6002e) != null) {
                    interfaceC1155k.mo88p(menuC1157m);
                }
                View view = (View) c1270k.f6305j;
                if (view != null && view.getWindowToken() != null) {
                    if (c1245f.m3055b()) {
                        c1270k.f6317v = c1245f;
                    } else if (c1245f.f6069e != null) {
                        c1245f.m3057d(0, 0, false, false);
                        c1270k.f6317v = c1245f;
                    }
                }
                c1270k.f6319x = null;
                break;
            default:
                View view2 = (View) this.f6264d;
                int left = view2.getLeft();
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.f6265e;
                scrollingTabContainerView.smoothScrollTo(left - ((scrollingTabContainerView.getWidth() - view2.getWidth()) / 2), 0);
                scrollingTabContainerView.f396c = null;
                break;
        }
    }
}
