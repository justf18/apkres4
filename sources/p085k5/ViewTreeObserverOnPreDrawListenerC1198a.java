package p085k5;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;
import p115o4.InterfaceC1547a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k5.a */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1198a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: c */
    public final /* synthetic */ View f6144c;

    /* renamed from: d */
    public final /* synthetic */ int f6145d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC1547a f6146e;

    /* renamed from: f */
    public final /* synthetic */ ExpandableBehavior f6147f;

    public ViewTreeObserverOnPreDrawListenerC1198a(ExpandableBehavior expandableBehavior, View view, int i7, InterfaceC1547a interfaceC1547a) {
        this.f6147f = expandableBehavior;
        this.f6144c = view;
        this.f6145d = i7;
        this.f6146e = interfaceC1547a;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f6144c;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f6147f;
        if (expandableBehavior.f3977c == this.f6145d) {
            Object obj = this.f6146e;
            expandableBehavior.mo2074w((View) obj, view, ((FloatingActionButton) obj).f3503q.f6201a, false);
        }
        return false;
    }
}
