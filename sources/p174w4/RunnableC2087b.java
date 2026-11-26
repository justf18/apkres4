package p174w4;

import android.os.SystemClock;
import com.google.android.material.progressindicator.BaseProgressIndicator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.b */
/* loaded from: classes.dex */
public final class RunnableC2087b implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f8292c;

    /* renamed from: d */
    public final /* synthetic */ BaseProgressIndicator f8293d;

    public /* synthetic */ RunnableC2087b(BaseProgressIndicator baseProgressIndicator, int i7) {
        this.f8292c = i7;
        this.f8293d = baseProgressIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f8292c;
        BaseProgressIndicator baseProgressIndicator = this.f8293d;
        switch (i7) {
            case 0:
                int i8 = BaseProgressIndicator.f3672o;
                if (baseProgressIndicator.f3677g > 0) {
                    SystemClock.uptimeMillis();
                }
                baseProgressIndicator.setVisibility(0);
                break;
            default:
                int i9 = BaseProgressIndicator.f3672o;
                ((AbstractC2097l) baseProgressIndicator.getCurrentDrawable()).m4660e(false, false, true);
                if ((baseProgressIndicator.getProgressDrawable() == null || !baseProgressIndicator.getProgressDrawable().isVisible()) && (baseProgressIndicator.getIndeterminateDrawable() == null || !baseProgressIndicator.getIndeterminateDrawable().isVisible())) {
                    baseProgressIndicator.setVisibility(4);
                }
                baseProgressIndicator.getClass();
                break;
        }
    }
}
