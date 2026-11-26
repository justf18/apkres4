package p062h5;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.r */
/* loaded from: classes.dex */
public final class C0958r {

    /* renamed from: A */
    public ColorStateList f5464A;

    /* renamed from: B */
    public Typeface f5465B;

    /* renamed from: a */
    public final int f5466a;

    /* renamed from: b */
    public final int f5467b;

    /* renamed from: c */
    public final int f5468c;

    /* renamed from: d */
    public final TimeInterpolator f5469d;

    /* renamed from: e */
    public final TimeInterpolator f5470e;

    /* renamed from: f */
    public final TimeInterpolator f5471f;

    /* renamed from: g */
    public final Context f5472g;

    /* renamed from: h */
    public final TextInputLayout f5473h;

    /* renamed from: i */
    public LinearLayout f5474i;

    /* renamed from: j */
    public int f5475j;

    /* renamed from: k */
    public FrameLayout f5476k;

    /* renamed from: l */
    public AnimatorSet f5477l;

    /* renamed from: m */
    public final float f5478m;

    /* renamed from: n */
    public int f5479n;

    /* renamed from: o */
    public int f5480o;

    /* renamed from: p */
    public CharSequence f5481p;

    /* renamed from: q */
    public boolean f5482q;

    /* renamed from: r */
    public AppCompatTextView f5483r;

    /* renamed from: s */
    public CharSequence f5484s;

    /* renamed from: t */
    public int f5485t;

    /* renamed from: u */
    public int f5486u;

    /* renamed from: v */
    public ColorStateList f5487v;

    /* renamed from: w */
    public CharSequence f5488w;

    /* renamed from: x */
    public boolean f5489x;

    /* renamed from: y */
    public AppCompatTextView f5490y;

    /* renamed from: z */
    public int f5491z;

    public C0958r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f5472g = context;
        this.f5473h = textInputLayout;
        this.f5478m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f5466a = AbstractC1593j.m3771e0(context, R.attr.motionDurationShort4, 217);
        this.f5467b = AbstractC1593j.m3771e0(context, R.attr.motionDurationMedium4, 167);
        this.f5468c = AbstractC1593j.m3771e0(context, R.attr.motionDurationShort4, 167);
        this.f5469d = AbstractC1593j.m3772f0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC2156a.f8733d);
        LinearInterpolator linearInterpolator = AbstractC2156a.f8730a;
        this.f5470e = AbstractC1593j.m3772f0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f5471f = AbstractC1593j.m3772f0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    /* renamed from: a */
    public final void m2680a(AppCompatTextView appCompatTextView, int i7) {
        if (this.f5474i == null && this.f5476k == null) {
            Context context = this.f5472g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f5474i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f5474i;
            TextInputLayout textInputLayout = this.f5473h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f5476k = new FrameLayout(context);
            this.f5474i.addView(this.f5476k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m2681b();
            }
        }
        if (i7 == 0 || i7 == 1) {
            this.f5476k.setVisibility(0);
            this.f5476k.addView(appCompatTextView);
        } else {
            this.f5474i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5474i.setVisibility(0);
        this.f5475j++;
    }

    /* renamed from: b */
    public final void m2681b() {
        if (this.f5474i != null) {
            TextInputLayout textInputLayout = this.f5473h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f5472g;
                boolean zM3759Q = AbstractC1593j.m3759Q(context);
                LinearLayout linearLayout = this.f5474i;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                int iM4300f = AbstractC1893i0.m4300f(editText);
                if (zM3759Q) {
                    iM4300f = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zM3759Q) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int iM4299e = AbstractC1893i0.m4299e(editText);
                if (zM3759Q) {
                    iM4299e = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                AbstractC1893i0.m4305k(linearLayout, iM4300f, dimensionPixelSize, iM4299e, 0);
            }
        }
    }

    /* renamed from: c */
    public final void m2682c() {
        AnimatorSet animatorSet = this.f5477l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* renamed from: d */
    public final void m2683d(ArrayList arrayList, boolean z6, AppCompatTextView appCompatTextView, int i7, int i8, int i9) {
        if (appCompatTextView == null || !z6) {
            return;
        }
        if (i7 == i9 || i7 == i8) {
            boolean z7 = i9 == i7;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, z7 ? 1.0f : 0.0f);
            int i10 = this.f5468c;
            objectAnimatorOfFloat.setDuration(z7 ? this.f5467b : i10);
            objectAnimatorOfFloat.setInterpolator(z7 ? this.f5470e : this.f5471f);
            if (i7 == i9 && i8 != 0) {
                objectAnimatorOfFloat.setStartDelay(i10);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i9 != i7 || i8 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f5478m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f5466a);
            objectAnimatorOfFloat2.setInterpolator(this.f5469d);
            objectAnimatorOfFloat2.setStartDelay(i10);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    /* renamed from: e */
    public final TextView m2684e(int i7) {
        if (i7 == 1) {
            return this.f5483r;
        }
        if (i7 != 2) {
            return null;
        }
        return this.f5490y;
    }

    /* renamed from: f */
    public final void m2685f() {
        this.f5481p = null;
        m2682c();
        if (this.f5479n == 1) {
            if (!this.f5489x || TextUtils.isEmpty(this.f5488w)) {
                this.f5480o = 0;
            } else {
                this.f5480o = 2;
            }
        }
        m2688i(this.f5479n, this.f5480o, m2687h(this.f5483r, HttpUrl.FRAGMENT_ENCODE_SET));
    }

    /* renamed from: g */
    public final void m2686g(AppCompatTextView appCompatTextView, int i7) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f5474i;
        if (linearLayout == null) {
            return;
        }
        if ((i7 == 0 || i7 == 1) && (frameLayout = this.f5476k) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i8 = this.f5475j - 1;
        this.f5475j = i8;
        LinearLayout linearLayout2 = this.f5474i;
        if (i8 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* renamed from: h */
    public final boolean m2687h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        TextInputLayout textInputLayout = this.f5473h;
        if (AbstractC1900k0.m4316c(textInputLayout) && textInputLayout.isEnabled()) {
            return (this.f5480o == this.f5479n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* renamed from: i */
    public final void m2688i(int i7, int i8, boolean z6) {
        TextView textViewM2684e;
        TextView textViewM2684e2;
        if (i7 == i8) {
            return;
        }
        if (z6) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f5477l = animatorSet;
            ArrayList arrayList = new ArrayList();
            m2683d(arrayList, this.f5489x, this.f5490y, 2, i7, i8);
            m2683d(arrayList, this.f5482q, this.f5483r, 1, i7, i8);
            AbstractC1593j.m3765Y(animatorSet, arrayList);
            animatorSet.addListener(new C0956p(this, i8, m2684e(i7), i7, m2684e(i8)));
            animatorSet.start();
        } else if (i7 != i8) {
            if (i8 != 0 && (textViewM2684e2 = m2684e(i8)) != null) {
                textViewM2684e2.setVisibility(0);
                textViewM2684e2.setAlpha(1.0f);
            }
            if (i7 != 0 && (textViewM2684e = m2684e(i7)) != null) {
                textViewM2684e.setVisibility(4);
                if (i7 == 1) {
                    textViewM2684e.setText((CharSequence) null);
                }
            }
            this.f5479n = i8;
        }
        TextInputLayout textInputLayout = this.f5473h;
        textInputLayout.m2056r();
        textInputLayout.m2059u(z6, false);
        textInputLayout.m2062x();
    }
}
