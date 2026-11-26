package androidx.compose.p008ui.platform;

import android.view.MotionEvent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.t */
/* loaded from: classes.dex */
public final class RunnableC0187t implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ AndroidComposeView f911c;

    public RunnableC0187t(AndroidComposeView androidComposeView) {
        this.f911c = androidComposeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidComposeView androidComposeView = this.f911c;
        androidComposeView.removeCallbacks(this);
        MotionEvent motionEvent = androidComposeView.f620p0;
        if (motionEvent != null) {
            boolean z6 = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (z6) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i7 = 7;
            if (actionMasked != 7 && actionMasked != 9) {
                i7 = 2;
            }
            AndroidComposeView androidComposeView2 = this.f911c;
            androidComposeView2.m290A(motionEvent, i7, androidComposeView2.f622q0, false);
        }
    }
}
