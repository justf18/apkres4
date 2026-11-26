package androidx.compose.p008ui.platform;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.contentcapture.ContentCaptureSession;
import com.sekolah.cbt.R;
import java.util.Iterator;
import p026d1.AbstractC0693f;
import p026d1.AbstractC0694g;
import p026d1.C0691d;
import p055g6.AbstractC0884i;
import p071i6.C1033e1;
import p151t2.C1874d1;
import p187z.InterfaceC2256o;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.g2 */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0137g2 implements View.OnAttachStateChangeListener {

    /* renamed from: c */
    public final /* synthetic */ int f782c;

    /* renamed from: d */
    public final /* synthetic */ Object f783d;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0137g2(int i7, Object obj) {
        this.f782c = i7;
        this.f783d = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ContentCaptureSession contentCaptureSessionM2230a;
        switch (this.f782c) {
            case 1:
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.f783d;
                AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.f661i;
                accessibilityManager.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.f662j);
                accessibilityManager.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.f663k);
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 30) {
                    AbstractC0694g.m2231a(view, 1);
                }
                androidComposeViewAccessibilityDelegateCompat.f677y = (i7 < 29 || (contentCaptureSessionM2230a = AbstractC0693f.m2230a(view)) == null) ? null : new C0691d(contentCaptureSessionM2230a, view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z6;
        switch (this.f782c) {
            case 0:
                AbstractComposeView abstractComposeView = (AbstractComposeView) this.f783d;
                Iterator it = AbstractC0884i.m2563k0(abstractComposeView.getParent(), C1874d1.f7802k).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            AbstractC2326h.m5099e("<this>", view2);
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z6 = true;
                            }
                        }
                    }
                }
                if (!z6) {
                    InterfaceC2256o interfaceC2256o = abstractComposeView.f560e;
                    if (interfaceC2256o != null) {
                        ((WrappedComposition) interfaceC2256o).mo355a();
                    }
                    abstractComposeView.f560e = null;
                    abstractComposeView.requestLayout();
                    break;
                }
                break;
            case 1:
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.f783d;
                androidComposeViewAccessibilityDelegateCompat.f665m.removeCallbacks(androidComposeViewAccessibilityDelegateCompat.f654M);
                AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.f661i;
                accessibilityManager.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.f662j);
                accessibilityManager.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.f663k);
                androidComposeViewAccessibilityDelegateCompat.f677y = null;
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((C1033e1) this.f783d).mo2903c(null);
                break;
        }
    }

    /* renamed from: a */
    private final void m421a(View view) {
    }

    /* renamed from: b */
    private final void m422b(View view) {
    }
}
