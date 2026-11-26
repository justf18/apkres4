package p014b4;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.g */
/* loaded from: classes.dex */
public final class RunnableC0512g implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ ActionMenuView f2873c;

    /* renamed from: d */
    public final /* synthetic */ int f2874d;

    /* renamed from: e */
    public final /* synthetic */ boolean f2875e;

    /* renamed from: f */
    public final /* synthetic */ BottomAppBar f2876f;

    public RunnableC0512g(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i7, boolean z6) {
        this.f2876f = bottomAppBar;
        this.f2873c = actionMenuView;
        this.f2874d = i7;
        this.f2875e = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f2874d;
        boolean z6 = this.f2875e;
        BottomAppBar bottomAppBar = this.f2876f;
        this.f2873c.setTranslationX(bottomAppBar.m1843D(r3, i7, z6));
    }
}
