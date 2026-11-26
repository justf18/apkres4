package p043f2;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p123p4.AbstractC1628r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f2.f */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0822f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: c */
    public final /* synthetic */ int f5152c;

    /* renamed from: d */
    public final /* synthetic */ Object f5153d;

    public /* synthetic */ ViewTreeObserverOnPreDrawListenerC0822f(int i7, Object obj) {
        this.f5152c = i7;
        this.f5153d = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f5152c) {
            case 0:
                ((CoordinatorLayout) this.f5153d).m753t(0);
                break;
            default:
                AbstractC1628r abstractC1628r = (AbstractC1628r) this.f5153d;
                float rotation = abstractC1628r.f7118v.getRotation();
                if (abstractC1628r.f7111o != rotation) {
                    abstractC1628r.f7111o = rotation;
                    abstractC1628r.mo3862q();
                    break;
                }
                break;
        }
        return true;
    }
}
