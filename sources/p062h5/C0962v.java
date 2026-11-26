package p062h5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.emoji2.text.C0241u;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.v */
/* loaded from: classes.dex */
public final class C0962v extends LinearLayout {

    /* renamed from: c */
    public final TextInputLayout f5500c;

    /* renamed from: d */
    public final AppCompatTextView f5501d;

    /* renamed from: e */
    public CharSequence f5502e;

    /* renamed from: f */
    public final CheckableImageButton f5503f;

    /* renamed from: g */
    public ColorStateList f5504g;

    /* renamed from: h */
    public PorterDuff.Mode f5505h;

    /* renamed from: i */
    public int f5506i;

    /* renamed from: j */
    public ImageView.ScaleType f5507j;

    /* renamed from: k */
    public View.OnLongClickListener f5508k;

    /* renamed from: l */
    public boolean f5509l;

    public C0962v(TextInputLayout textInputLayout, C0241u c0241u) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f5500c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f5503f = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f5501d = appCompatTextView;
        if (AbstractC1593j.m3759Q(getContext())) {
            AbstractC1905m.m4330g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f5508k;
        checkableImageButton.setOnClickListener(null);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
        this.f5508k = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC0836a.m2477Z(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        if (typedArray.hasValue(69)) {
            this.f5504g = AbstractC1593j.m3793w(getContext(), c0241u, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f5505h = AbstractC1769e0.m4094o(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            m2691b(c0241u.m847A(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f5506i) {
            this.f5506i = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeM2501o = AbstractC0836a.m2501o(typedArray.getInt(68, -1));
            this.f5507j = scaleTypeM2501o;
            checkableImageButton.setScaleType(scaleTypeM2501o);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1900k0.m4319f(appCompatTextView, 1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            appCompatTextView.setTextColor(c0241u.m888z(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f5502e = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        m2694e();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* renamed from: a */
    public final int m2690a() {
        int iM4325b;
        CheckableImageButton checkableImageButton = this.f5503f;
        if (checkableImageButton.getVisibility() == 0) {
            iM4325b = AbstractC1905m.m4325b((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        } else {
            iM4325b = 0;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4300f(this.f5501d) + AbstractC1893i0.m4300f(this) + iM4325b;
    }

    /* renamed from: b */
    public final void m2691b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5503f;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f5504g;
            PorterDuff.Mode mode = this.f5505h;
            TextInputLayout textInputLayout = this.f5500c;
            AbstractC0836a.m2492h(textInputLayout, checkableImageButton, colorStateList, mode);
            m2692c(true);
            AbstractC0836a.m2476W(textInputLayout, checkableImageButton, this.f5504g);
            return;
        }
        m2692c(false);
        View.OnLongClickListener onLongClickListener = this.f5508k;
        checkableImageButton.setOnClickListener(null);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
        this.f5508k = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC0836a.m2477Z(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    /* renamed from: c */
    public final void m2692c(boolean z6) {
        CheckableImageButton checkableImageButton = this.f5503f;
        if ((checkableImageButton.getVisibility() == 0) != z6) {
            checkableImageButton.setVisibility(z6 ? 0 : 8);
            m2693d();
            m2694e();
        }
    }

    /* renamed from: d */
    public final void m2693d() throws Resources.NotFoundException {
        int iM4300f;
        EditText editText = this.f5500c.f3894f;
        if (editText == null) {
            return;
        }
        if (this.f5503f.getVisibility() == 0) {
            iM4300f = 0;
        } else {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            iM4300f = AbstractC1893i0.m4300f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(this.f5501d, iM4300f, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    /* renamed from: e */
    public final void m2694e() {
        int i7 = (this.f5502e == null || this.f5509l) ? 8 : 0;
        setVisibility((this.f5503f.getVisibility() == 0 || i7 == 0) ? 0 : 8);
        this.f5501d.setVisibility(i7);
        this.f5500c.m2055q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) throws Resources.NotFoundException {
        super.onMeasure(i7, i8);
        m2693d();
    }
}
