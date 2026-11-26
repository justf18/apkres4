package p153t4;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.sekolah.cbt.R;
import p005a4.C0047a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.g */
/* loaded from: classes.dex */
public final class C1964g extends AbstractC1958a {

    /* renamed from: g */
    public final float f7919g;

    /* renamed from: h */
    public final float f7920h;

    /* renamed from: i */
    public float f7921i;

    /* renamed from: j */
    public Rect f7922j;

    /* renamed from: k */
    public Rect f7923k;

    /* renamed from: l */
    public Integer f7924l;

    public C1964g(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f7919g = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        this.f7920h = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
    }

    /* renamed from: a */
    public final AnimatorSet m4481a(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        View view2 = this.f7909b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new C0047a(12, view));
        return animatorSet;
    }

    /* renamed from: b */
    public final int m4482b() {
        WindowInsets rootWindowInsets;
        if (this.f7924l == null) {
            int[] iArr = new int[2];
            View view = this.f7909b;
            view.getLocationOnScreen(iArr);
            if (iArr[1] == 0 && Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                int iMax = Math.max(radius, roundedCorner2 != null ? roundedCorner2.getRadius() : 0);
                RoundedCorner roundedCorner3 = rootWindowInsets.getRoundedCorner(3);
                int radius2 = roundedCorner3 != null ? roundedCorner3.getRadius() : 0;
                RoundedCorner roundedCorner4 = rootWindowInsets.getRoundedCorner(2);
                iMax = Math.max(iMax, Math.max(radius2, roundedCorner4 != null ? roundedCorner4.getRadius() : 0));
            }
            this.f7924l = Integer.valueOf(iMax);
        }
        return this.f7924l.intValue();
    }
}
