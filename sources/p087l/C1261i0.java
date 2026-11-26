package p087l;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import p080k.ViewTreeObserverOnGlobalLayoutListenerC1145d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.i0 */
/* loaded from: classes.dex */
public final class C1261i0 implements PopupWindow.OnDismissListener {

    /* renamed from: c */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1145d f6272c;

    /* renamed from: d */
    public final /* synthetic */ C1266j0 f6273d;

    public C1261i0(C1266j0 c1266j0, ViewTreeObserverOnGlobalLayoutListenerC1145d viewTreeObserverOnGlobalLayoutListenerC1145d) {
        this.f6273d = c1266j0;
        this.f6272c = viewTreeObserverOnGlobalLayoutListenerC1145d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f6273d.f6289I.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f6272c);
        }
    }
}
