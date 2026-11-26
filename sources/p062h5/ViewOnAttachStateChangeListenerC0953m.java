package p062h5;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.search.SearchBar;
import java.util.WeakHashMap;
import p080k.ViewOnKeyListenerC1148e0;
import p080k.ViewOnKeyListenerC1151g;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p158u2.AbstractC1983c;
import p158u2.InterfaceC1984d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.m */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0953m implements View.OnAttachStateChangeListener {

    /* renamed from: c */
    public final /* synthetic */ int f5430c;

    /* renamed from: d */
    public final /* synthetic */ Object f5431d;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0953m(int i7, Object obj) {
        this.f5430c = i7;
        this.f5431d = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i7 = this.f5430c;
        Object obj = this.f5431d;
        switch (i7) {
            case 0:
                C0954n c0954n = (C0954n) obj;
                AccessibilityManager accessibilityManager = c0954n.f5451v;
                if (c0954n.f5452w != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1900k0.m4315b(c0954n)) {
                        AbstractC1983c.m4495a(accessibilityManager, c0954n.f5452w);
                        break;
                    }
                }
                break;
            case 1:
            case 2:
                break;
            default:
                SearchBar searchBar = (SearchBar) obj;
                AbstractC1983c.m4495a(searchBar.f3702m0, searchBar.f3703n0);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f5430c) {
            case 0:
                C0954n c0954n = (C0954n) this.f5431d;
                InterfaceC1984d interfaceC1984d = c0954n.f5452w;
                if (interfaceC1984d != null && (accessibilityManager = c0954n.f5451v) != null) {
                    AbstractC1983c.m4496b(accessibilityManager, interfaceC1984d);
                    break;
                }
                break;
            case 1:
                ViewOnKeyListenerC1151g viewOnKeyListenerC1151g = (ViewOnKeyListenerC1151g) this.f5431d;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC1151g.f5982z;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC1151g.f5982z = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1151g.f5982z.removeGlobalOnLayoutListener(viewOnKeyListenerC1151g.f5967k);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                ViewOnKeyListenerC1148e0 viewOnKeyListenerC1148e0 = (ViewOnKeyListenerC1148e0) this.f5431d;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC1148e0.f5947q;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC1148e0.f5947q = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1148e0.f5947q.removeGlobalOnLayoutListener(viewOnKeyListenerC1148e0.f5941k);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                SearchBar searchBar = (SearchBar) this.f5431d;
                AbstractC1983c.m4496b(searchBar.f3702m0, searchBar.f3703n0);
                break;
        }
    }

    /* renamed from: a */
    private final void m2661a(View view) {
    }

    /* renamed from: b */
    private final void m2662b(View view) {
    }
}
