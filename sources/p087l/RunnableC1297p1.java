package p087l;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.p1 */
/* loaded from: classes.dex */
public final class RunnableC1297p1 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f6391c;

    /* renamed from: d */
    public final /* synthetic */ AbstractViewOnTouchListenerC1302q1 f6392d;

    public /* synthetic */ RunnableC1297p1(AbstractViewOnTouchListenerC1302q1 abstractViewOnTouchListenerC1302q1, int i7) {
        this.f6391c = i7;
        this.f6392d = abstractViewOnTouchListenerC1302q1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6391c) {
            case 0:
                ViewParent parent = this.f6392d.f6397f.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC1302q1 abstractViewOnTouchListenerC1302q1 = this.f6392d;
                abstractViewOnTouchListenerC1302q1.m3216a();
                View view = abstractViewOnTouchListenerC1302q1.f6397f;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC1302q1.mo2990c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC1302q1.f6400i = true;
                    break;
                }
                break;
        }
    }
}
