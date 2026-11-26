package p153t4;

import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C0062b;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p068i3.C1006a;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.i */
/* loaded from: classes.dex */
public final class C1966i extends AbstractC1958a {

    /* renamed from: g */
    public final float f7928g;

    /* renamed from: h */
    public final float f7929h;

    /* renamed from: i */
    public final float f7930i;

    public C1966i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f7928g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f7929h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f7930i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    /* renamed from: a */
    public final void m4483a() {
        C0062b c0062b = this.f7913f;
        this.f7913f = null;
        if (c0062b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f7909b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i7), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f7912e);
        animatorSet.start();
    }

    /* renamed from: b */
    public final void m4484b(C0062b c0062b, int i7, AnimatorListenerAdapter animatorListenerAdapter, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        int i8;
        boolean z6 = c0062b.f132d == 0;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        View view = this.f7909b;
        boolean z7 = (Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(view)) & 3) == 3;
        float scaleX = view.getScaleX() * view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i8 = z7 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
        } else {
            i8 = 0;
        }
        float f7 = scaleX + i8;
        Property property = View.TRANSLATION_X;
        if (z7) {
            f7 = -f7;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f7);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new C1006a(1));
        objectAnimatorOfFloat.setDuration(AbstractC2156a.m4805c(this.f7910c, c0062b.f131c, this.f7911d));
        objectAnimatorOfFloat.addListener(new C1965h(this, z6, i7));
        objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        objectAnimatorOfFloat.start();
    }

    /* renamed from: c */
    public final void m4485c(int i7, float f7, boolean z6) {
        float interpolation = this.f7908a.getInterpolation(f7);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        View view = this.f7909b;
        boolean z7 = (Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(view)) & 3) == 3;
        boolean z8 = z6 == z7;
        int width = view.getWidth();
        int height = view.getHeight();
        float f8 = width;
        if (f8 > 0.0f) {
            float f9 = height;
            if (f9 <= 0.0f) {
                return;
            }
            float f10 = this.f7928g / f8;
            float f11 = this.f7929h / f8;
            float f12 = this.f7930i / f9;
            if (z7) {
                f8 = 0.0f;
            }
            view.setPivotX(f8);
            if (!z8) {
                f11 = -f10;
            }
            float fM4803a = AbstractC2156a.m4803a(0.0f, f11, interpolation);
            float f13 = fM4803a + 1.0f;
            view.setScaleX(f13);
            float fM4803a2 = 1.0f - AbstractC2156a.m4803a(0.0f, f12, interpolation);
            view.setScaleY(fM4803a2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                    View childAt = viewGroup.getChildAt(i8);
                    childAt.setPivotX(z7 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f14 = z8 ? 1.0f - fM4803a : 1.0f;
                    float f15 = fM4803a2 != 0.0f ? (f13 / fM4803a2) * f14 : 1.0f;
                    childAt.setScaleX(f14);
                    childAt.setScaleY(f15);
                }
            }
        }
    }
}
