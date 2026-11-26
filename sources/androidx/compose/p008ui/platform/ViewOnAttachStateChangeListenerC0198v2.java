package androidx.compose.p008ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC0279q;
import androidx.fragment.app.C0263i;
import androidx.fragment.app.C0272m0;
import androidx.fragment.app.LayoutInflaterFactory2C0289w;
import p187z.C2240i1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.v2 */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0198v2 implements View.OnAttachStateChangeListener {

    /* renamed from: c */
    public final /* synthetic */ int f936c = 0;

    /* renamed from: d */
    public final /* synthetic */ Object f937d;

    /* renamed from: e */
    public final /* synthetic */ Object f938e;

    public ViewOnAttachStateChangeListenerC0198v2(LayoutInflaterFactory2C0289w layoutInflaterFactory2C0289w, C0272m0 c0272m0) {
        this.f938e = layoutInflaterFactory2C0289w;
        this.f937d = c0272m0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f936c) {
            case 0:
                break;
            default:
                C0272m0 c0272m0 = (C0272m0) this.f937d;
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
                c0272m0.m983k();
                C0263i.m952f((ViewGroup) abstractComponentCallbacksC0279q.f1652G.getParent(), ((LayoutInflaterFactory2C0289w) this.f938e).f1713c.m950y()).m957e();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f936c) {
            case 0:
                ((View) this.f937d).removeOnAttachStateChangeListener(this);
                ((C2240i1) this.f938e).m4906d();
                break;
        }
    }

    public ViewOnAttachStateChangeListenerC0198v2(View view, C2240i1 c2240i1) {
        this.f937d = view;
        this.f938e = c2240i1;
    }

    /* renamed from: a */
    private final void m657a(View view) {
    }

    /* renamed from: b */
    private final void m658b(View view) {
    }
}
