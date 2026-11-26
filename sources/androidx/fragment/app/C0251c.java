package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.c */
/* loaded from: classes.dex */
public final class C0251c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f1513a;

    /* renamed from: b */
    public final /* synthetic */ View f1514b;

    /* renamed from: c */
    public final /* synthetic */ boolean f1515c;

    /* renamed from: d */
    public final /* synthetic */ C0284s0 f1516d;

    /* renamed from: e */
    public final /* synthetic */ C0259g f1517e;

    public C0251c(ViewGroup viewGroup, View view, boolean z6, C0284s0 c0284s0, C0259g c0259g) {
        this.f1513a = viewGroup;
        this.f1514b = view;
        this.f1515c = z6;
        this.f1516d = c0284s0;
        this.f1517e = c0259g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f1513a;
        View view = this.f1514b;
        viewGroup.endViewTransition(view);
        if (this.f1515c) {
            AbstractC0068h.m141a(this.f1516d.f1694a, view);
        }
        this.f1517e.m364d();
    }
}
