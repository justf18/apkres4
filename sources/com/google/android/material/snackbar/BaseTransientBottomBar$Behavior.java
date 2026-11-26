package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import p015b5.C0525f;
import p016c.C0546a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: j */
    public final C0525f f3760j;

    public BaseTransientBottomBar$Behavior() {
        C0525f c0525f = new C0525f(13);
        this.f3149g = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f3150h = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f3148f = 0;
        this.f3760j = c0525f;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p043f2.AbstractC0818b
    /* renamed from: k */
    public final boolean mo1833k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f3760j.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (C0546a.f3011b == null) {
                    C0546a.f3011b = new C0546a();
                }
                synchronized (C0546a.f3011b.f3012a) {
                }
            }
        } else if (coordinatorLayout.m752s(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (C0546a.f3011b == null) {
                C0546a.f3011b = new C0546a();
            }
            synchronized (C0546a.f3011b.f3012a) {
            }
        }
        return super.mo1833k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* renamed from: w */
    public final boolean mo1835w(View view) {
        this.f3760j.getClass();
        return view instanceof BaseTransientBottomBar$SnackbarBaseLayout;
    }
}
