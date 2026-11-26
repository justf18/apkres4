package androidx.fragment.app;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.e */
/* loaded from: classes.dex */
public final class RunnableC0255e implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f1522c;

    /* renamed from: d */
    public final /* synthetic */ Object f1523d;

    public /* synthetic */ RunnableC0255e(int i7, Object obj) {
        this.f1522c = i7;
        this.f1523d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1522c) {
            case 0:
                AnimationAnimationListenerC0257f animationAnimationListenerC0257f = (AnimationAnimationListenerC0257f) this.f1523d;
                animationAnimationListenerC0257f.f1526a.endViewTransition(animationAnimationListenerC0257f.f1527b);
                animationAnimationListenerC0257f.f1528c.m364d();
                break;
            case 1:
                DialogInterfaceOnCancelListenerC0271m dialogInterfaceOnCancelListenerC0271m = (DialogInterfaceOnCancelListenerC0271m) this.f1523d;
                dialogInterfaceOnCancelListenerC0271m.f1604U.onDismiss(dialogInterfaceOnCancelListenerC0271m.f1612c0);
                break;
            default:
                ((AbstractC0258f0) this.f1523d).m945t(true);
                break;
        }
    }
}
