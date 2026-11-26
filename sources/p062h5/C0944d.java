package p062h5;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import androidx.activity.RunnableC0064d;
import com.google.android.material.datepicker.ViewOnClickListenerC0590n;
import com.google.android.material.internal.CheckableImageButton;
import com.sekolah.cbt.R;
import p121p1.AbstractC1593j;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.d */
/* loaded from: classes.dex */
public final class C0944d extends AbstractC0955o {

    /* renamed from: e */
    public final int f5398e;

    /* renamed from: f */
    public final int f5399f;

    /* renamed from: g */
    public final TimeInterpolator f5400g;

    /* renamed from: h */
    public final TimeInterpolator f5401h;

    /* renamed from: i */
    public EditText f5402i;

    /* renamed from: j */
    public final ViewOnClickListenerC0590n f5403j;

    /* renamed from: k */
    public final ViewOnFocusChangeListenerC0941a f5404k;

    /* renamed from: l */
    public AnimatorSet f5405l;

    /* renamed from: m */
    public ValueAnimator f5406m;

    public C0944d(C0954n c0954n) {
        super(c0954n);
        this.f5403j = new ViewOnClickListenerC0590n(1, this);
        this.f5404k = new ViewOnFocusChangeListenerC0941a(this, 0);
        this.f5398e = AbstractC1593j.m3771e0(c0954n.getContext(), R.attr.motionDurationShort3, 100);
        this.f5399f = AbstractC1593j.m3771e0(c0954n.getContext(), R.attr.motionDurationShort3, 150);
        this.f5400g = AbstractC1593j.m3772f0(c0954n.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC2156a.f8730a);
        this.f5401h = AbstractC1593j.m3772f0(c0954n.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8733d);
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: a */
    public final void mo2640a() {
        if (this.f5455b.f5447r != null) {
            return;
        }
        m2650s(m2651t());
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: c */
    public final int mo2641c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: d */
    public final int mo2642d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: e */
    public final View.OnFocusChangeListener mo2643e() {
        return this.f5404k;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: f */
    public final View.OnClickListener mo2644f() {
        return this.f5403j;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: g */
    public final View.OnFocusChangeListener mo2645g() {
        return this.f5404k;
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: l */
    public final void mo2646l(EditText editText) {
        this.f5402i = editText;
        this.f5454a.setEndIconVisible(m2651t());
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: o */
    public final void mo2647o(boolean z6) {
        if (this.f5455b.f5447r == null) {
            return;
        }
        m2650s(z6);
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: q */
    public final void mo2648q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f5401h);
        valueAnimatorOfFloat.setDuration(this.f5399f);
        final int i7 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h5.b

            /* renamed from: b */
            public final /* synthetic */ C0944d f5395b;

            {
                this.f5395b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        C0944d c0944d = this.f5395b;
                        c0944d.getClass();
                        c0944d.f5457d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0944d c0944d2 = this.f5395b;
                        c0944d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0944d2.f5457d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f5400g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i8 = this.f5398e;
        valueAnimatorOfFloat2.setDuration(i8);
        final int i9 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h5.b

            /* renamed from: b */
            public final /* synthetic */ C0944d f5395b;

            {
                this.f5395b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        C0944d c0944d = this.f5395b;
                        c0944d.getClass();
                        c0944d.f5457d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0944d c0944d2 = this.f5395b;
                        c0944d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0944d2.f5457d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5405l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f5405l.addListener(new C0943c(this, i9));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i8);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: h5.b

            /* renamed from: b */
            public final /* synthetic */ C0944d f5395b;

            {
                this.f5395b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        C0944d c0944d = this.f5395b;
                        c0944d.getClass();
                        c0944d.f5457d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        C0944d c0944d2 = this.f5395b;
                        c0944d2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c0944d2.f5457d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f5406m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C0943c(this, i7));
    }

    @Override // p062h5.AbstractC0955o
    /* renamed from: r */
    public final void mo2649r() {
        EditText editText = this.f5402i;
        if (editText != null) {
            editText.post(new RunnableC0064d(12, this));
        }
    }

    /* renamed from: s */
    public final void m2650s(boolean z6) {
        boolean z7 = this.f5455b.m2666d() == z6;
        if (z6 && !this.f5405l.isRunning()) {
            this.f5406m.cancel();
            this.f5405l.start();
            if (z7) {
                this.f5405l.end();
                return;
            }
            return;
        }
        if (z6) {
            return;
        }
        this.f5405l.cancel();
        this.f5406m.start();
        if (z7) {
            this.f5406m.end();
        }
    }

    /* renamed from: t */
    public final boolean m2651t() {
        EditText editText = this.f5402i;
        if (editText != null) {
            return (editText.hasFocus() || this.f5457d.hasFocus()) && this.f5402i.getText().length() > 0;
        }
        return false;
    }
}
