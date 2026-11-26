package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p005a4.C0048b;
import p013b3.C0505d;
import p043f2.AbstractC0818b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1988h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC0818b {

    /* renamed from: c */
    public C0505d f3145c;

    /* renamed from: d */
    public boolean f3146d;

    /* renamed from: e */
    public boolean f3147e;

    /* renamed from: f */
    public int f3148f = 2;

    /* renamed from: g */
    public float f3149g = 0.0f;

    /* renamed from: h */
    public float f3150h = 0.5f;

    /* renamed from: i */
    public final C0048b f3151i = new C0048b(this);

    @Override // p043f2.AbstractC0818b
    /* renamed from: k */
    public boolean mo1833k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM752s = this.f3146d;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM752s = coordinatorLayout.m752s(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f3146d = zM752s;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3146d = false;
        }
        if (zM752s) {
            if (this.f3145c == null) {
                this.f3145c = new C0505d(coordinatorLayout.getContext(), coordinatorLayout, this.f3151i);
            }
            if (!this.f3147e && this.f3145c.m1726q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1889h0.m4272c(view) == 0) {
            int i8 = 1;
            AbstractC1889h0.m4288s(view, 1);
            AbstractC1945z0.m4471m(1048576, view);
            AbstractC1945z0.m4467i(0, view);
            if (mo1835w(view)) {
                AbstractC1945z0.m4472n(view, C1988h.f7985n, null, new C0001a(i8, this));
            }
        }
        return false;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: v */
    public final boolean mo1834v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f3145c == null) {
            return false;
        }
        if (this.f3147e && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f3145c.m1719j(motionEvent);
        return true;
    }

    /* renamed from: w */
    public boolean mo1835w(View view) {
        return true;
    }
}
