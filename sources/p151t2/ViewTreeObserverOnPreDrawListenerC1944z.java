package p151t2;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.z */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1944z implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: c */
    public final View f7886c;

    /* renamed from: d */
    public ViewTreeObserver f7887d;

    /* renamed from: e */
    public final Runnable f7888e;

    public ViewTreeObserverOnPreDrawListenerC1944z(View view, Runnable runnable) {
        this.f7886c = view;
        this.f7887d = view.getViewTreeObserver();
        this.f7888e = runnable;
    }

    /* renamed from: a */
    public static void m4458a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC1944z viewTreeObserverOnPreDrawListenerC1944z = new ViewTreeObserverOnPreDrawListenerC1944z(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1944z);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1944z);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f7887d.isAlive();
        View view = this.f7886c;
        if (zIsAlive) {
            this.f7887d.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f7888e.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f7887d = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f7887d.isAlive();
        View view2 = this.f7886c;
        if (zIsAlive) {
            this.f7887d.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
