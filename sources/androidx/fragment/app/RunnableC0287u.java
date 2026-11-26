package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import p151t2.ViewTreeObserverOnPreDrawListenerC1944z;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
public final class RunnableC0287u extends AnimationSet implements Runnable {

    /* renamed from: c */
    public final ViewGroup f1707c;

    /* renamed from: d */
    public final View f1708d;

    /* renamed from: e */
    public boolean f1709e;

    /* renamed from: f */
    public boolean f1710f;

    /* renamed from: g */
    public boolean f1711g;

    public RunnableC0287u(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1711g = true;
        this.f1707c = viewGroup;
        this.f1708d = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j7, Transformation transformation) {
        this.f1711g = true;
        if (this.f1709e) {
            return !this.f1710f;
        }
        if (!super.getTransformation(j7, transformation)) {
            this.f1709e = true;
            ViewTreeObserverOnPreDrawListenerC1944z.m4458a(this.f1707c, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z6 = this.f1709e;
        ViewGroup viewGroup = this.f1707c;
        if (z6 || !this.f1711g) {
            viewGroup.endViewTransition(this.f1708d);
            this.f1710f = true;
        } else {
            this.f1711g = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j7, Transformation transformation, float f7) {
        this.f1711g = true;
        if (this.f1709e) {
            return !this.f1710f;
        }
        if (!super.getTransformation(j7, transformation, f7)) {
            this.f1709e = true;
            ViewTreeObserverOnPreDrawListenerC1944z.m4458a(this.f1707c, this);
        }
        return true;
    }
}
