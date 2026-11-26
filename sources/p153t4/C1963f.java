package p153t4;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.sekolah.cbt.R;
import p068i3.C1006a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.f */
/* loaded from: classes.dex */
public final class C1963f extends AbstractC1958a {

    /* renamed from: g */
    public final float f7917g;

    /* renamed from: h */
    public final float f7918h;

    public C1963f(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f7917g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f7918h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    /* renamed from: a */
    public final AnimatorSet m4479a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f7909b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i7), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C1006a(1));
        return animatorSet;
    }

    /* renamed from: b */
    public final void m4480b(float f7) {
        float interpolation = this.f7908a.getInterpolation(f7);
        View view = this.f7909b;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f8 = this.f7917g / width;
        float f9 = this.f7918h / height;
        float fM4803a = 1.0f - AbstractC2156a.m4803a(0.0f, f8, interpolation);
        float fM4803a2 = 1.0f - AbstractC2156a.m4803a(0.0f, f9, interpolation);
        view.setScaleX(fM4803a);
        view.setPivotY(height);
        view.setScaleY(fM4803a2);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                View childAt = viewGroup.getChildAt(i7);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM4803a2 != 0.0f ? fM4803a / fM4803a2 : 1.0f);
            }
        }
    }
}
