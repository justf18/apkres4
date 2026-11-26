package p123p4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.compose.p008ui.platform.C0170o2;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.k */
/* loaded from: classes.dex */
public final class C1621k extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f7059a;

    /* renamed from: b */
    public final /* synthetic */ boolean f7060b;

    /* renamed from: c */
    public final /* synthetic */ C0170o2 f7061c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC1628r f7062d;

    public C1621k(AbstractC1628r abstractC1628r, boolean z6, C0170o2 c0170o2) {
        this.f7062d = abstractC1628r;
        this.f7060b = z6;
        this.f7061c = c0170o2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7059a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC1628r abstractC1628r = this.f7062d;
        abstractC1628r.f7114r = 0;
        abstractC1628r.f7108l = null;
        if (this.f7059a) {
            return;
        }
        FloatingActionButton floatingActionButton = abstractC1628r.f7118v;
        boolean z6 = this.f7060b;
        floatingActionButton.m1974a(z6 ? 8 : 4, z6);
        C0170o2 c0170o2 = this.f7061c;
        if (c0170o2 != null) {
            ((AbstractC1593j) c0170o2.f862d).mo1731U((FloatingActionButton) c0170o2.f863e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        AbstractC1628r abstractC1628r = this.f7062d;
        abstractC1628r.f7118v.m1974a(0, this.f7060b);
        abstractC1628r.f7114r = 1;
        abstractC1628r.f7108l = animator;
        this.f7059a = false;
    }
}
