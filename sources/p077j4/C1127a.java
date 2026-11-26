package p077j4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j4.a */
/* loaded from: classes.dex */
public final class C1127a extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f5877a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1132f f5878b;

    public /* synthetic */ C1127a(InterfaceC1132f interfaceC1132f, int i7) {
        this.f5877a = i7;
        this.f5878b = interfaceC1132f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5877a) {
            case 0:
                this.f5878b.mo1932c();
                break;
            default:
                InterfaceC1132f interfaceC1132f = this.f5878b;
                C1131e revealInfo = interfaceC1132f.getRevealInfo();
                revealInfo.f5885c = Float.MAX_VALUE;
                interfaceC1132f.setRevealInfo(revealInfo);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f5877a) {
            case 0:
                this.f5878b.mo1934e();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
