package androidx.compose.material.ripple;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.activity.RunnableC0064d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class RippleHostView extends View {

    /* renamed from: c */
    public Long f554c;

    /* renamed from: d */
    public RunnableC0064d f555d;

    public RippleHostView(Context context) {
        super(context);
    }

    private final void setRippleState(boolean z6) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f555d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l7 = this.f554c;
        long jLongValue = jCurrentAnimationTimeMillis - (l7 != null ? l7.longValue() : 0L);
        if (!z6 && jLongValue < 5) {
            RunnableC0064d runnableC0064d = new RunnableC0064d(16, this);
            this.f555d = runnableC0064d;
            postDelayed(runnableC0064d, 50L);
        }
        this.f554c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(RippleHostView rippleHostView) {
        rippleHostView.getClass();
        rippleHostView.f555d = null;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
    }
}
