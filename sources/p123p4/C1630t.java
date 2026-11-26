package p123p4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import p015b5.C0529j;
import p015b5.C0535p;
import p075j2.AbstractC1120c;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.t */
/* loaded from: classes.dex */
public final class C1630t extends AbstractC1628r {

    /* renamed from: N */
    public StateListAnimator f7123N;

    @Override // p123p4.AbstractC1628r
    /* renamed from: e */
    public final float mo3850e() {
        return this.f7118v.getElevation();
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: f */
    public final void mo3851f(Rect rect) {
        if (((FloatingActionButton) this.f7119w.f9d).f3499m) {
            super.mo3851f(rect);
            return;
        }
        if (this.f7102f) {
            FloatingActionButton floatingActionButton = this.f7118v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i7 = this.f7107k;
            if (sizeDimension < i7) {
                int sizeDimension2 = (i7 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: g */
    public final void mo3852g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7) {
        Drawable layerDrawable;
        C0535p c0535p = this.f7097a;
        c0535p.getClass();
        C1629s c1629s = new C1629s(c0535p);
        this.f7098b = c1629s;
        c1629s.setTintList(colorStateList);
        if (mode != null) {
            this.f7098b.setTintMode(mode);
        }
        C0529j c0529j = this.f7098b;
        FloatingActionButton floatingActionButton = this.f7118v;
        c0529j.m1756k(floatingActionButton.getContext());
        if (i7 > 0) {
            Context context = floatingActionButton.getContext();
            C0535p c0535p2 = this.f7097a;
            c0535p2.getClass();
            C1614d c1614d = new C1614d(c0535p2);
            int iM2976a = AbstractC1120c.m2976a(context, R.color.design_fab_stroke_top_outer_color);
            int iM2976a2 = AbstractC1120c.m2976a(context, R.color.design_fab_stroke_top_inner_color);
            int iM2976a3 = AbstractC1120c.m2976a(context, R.color.design_fab_stroke_end_inner_color);
            int iM2976a4 = AbstractC1120c.m2976a(context, R.color.design_fab_stroke_end_outer_color);
            c1614d.f7041i = iM2976a;
            c1614d.f7042j = iM2976a2;
            c1614d.f7043k = iM2976a3;
            c1614d.f7044l = iM2976a4;
            float f7 = i7;
            if (c1614d.f7040h != f7) {
                c1614d.f7040h = f7;
                c1614d.f7034b.setStrokeWidth(f7 * 1.3333f);
                c1614d.f7046n = true;
                c1614d.invalidateSelf();
            }
            if (colorStateList != null) {
                c1614d.f7045m = colorStateList.getColorForState(c1614d.getState(), c1614d.f7045m);
            }
            c1614d.f7048p = colorStateList;
            c1614d.f7046n = true;
            c1614d.invalidateSelf();
            this.f7100d = c1614d;
            C1614d c1614d2 = this.f7100d;
            c1614d2.getClass();
            C0529j c0529j2 = this.f7098b;
            c0529j2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{c1614d2, c0529j2});
        } else {
            this.f7100d = null;
            layerDrawable = this.f7098b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC2207a.m4884c(colorStateList2), layerDrawable, null);
        this.f7099c = rippleDrawable;
        this.f7101e = rippleDrawable;
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: i */
    public final void mo3854i() {
        m3863r();
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: k */
    public final void mo3856k(float f7, float f8, float f9) {
        int i7 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.f7118v;
        if (floatingActionButton.getStateListAnimator() == this.f7123N) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(AbstractC1628r.f7089H, m3864s(f7, f9));
            stateListAnimator.addState(AbstractC1628r.f7090I, m3864s(f7, f8));
            stateListAnimator.addState(AbstractC1628r.f7091J, m3864s(f7, f8));
            stateListAnimator.addState(AbstractC1628r.f7092K, m3864s(f7, f8));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f7).setDuration(0L));
            if (i7 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(AbstractC1628r.f7084C);
            stateListAnimator.addState(AbstractC1628r.f7093L, animatorSet);
            stateListAnimator.addState(AbstractC1628r.f7094M, m3864s(0.0f, 0.0f));
            this.f7123N = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (mo3861p()) {
            m3863r();
        }
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: n */
    public final void mo3859n(ColorStateList colorStateList) {
        Drawable drawable = this.f7099c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(AbstractC2207a.m4884c(colorStateList));
        } else {
            super.mo3859n(colorStateList);
        }
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: p */
    public final boolean mo3861p() {
        if (((FloatingActionButton) this.f7119w.f9d).f3499m) {
            return true;
        }
        return this.f7102f && this.f7118v.getSizeDimension() < this.f7107k;
    }

    /* renamed from: s */
    public final AnimatorSet m3864s(float f7, float f8) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f7};
        FloatingActionButton floatingActionButton = this.f7118v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f8).setDuration(100L));
        animatorSet.setInterpolator(AbstractC1628r.f7084C);
        return animatorSet;
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: h */
    public final void mo3853h() {
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: q */
    public final void mo3862q() {
    }

    @Override // p123p4.AbstractC1628r
    /* renamed from: j */
    public final void mo3855j(int[] iArr) {
    }
}
