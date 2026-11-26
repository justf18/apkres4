package p062h5;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.emoji2.text.C0241u;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.sekolah.cbt.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p011b1.C0420b0;
import p048g.AbstractC0836a;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;
import p158u2.AbstractC1983c;
import p158u2.InterfaceC1984d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.n */
/* loaded from: classes.dex */
public final class C0954n extends LinearLayout {

    /* renamed from: c */
    public final TextInputLayout f5432c;

    /* renamed from: d */
    public final FrameLayout f5433d;

    /* renamed from: e */
    public final CheckableImageButton f5434e;

    /* renamed from: f */
    public ColorStateList f5435f;

    /* renamed from: g */
    public PorterDuff.Mode f5436g;

    /* renamed from: h */
    public View.OnLongClickListener f5437h;

    /* renamed from: i */
    public final CheckableImageButton f5438i;

    /* renamed from: j */
    public final C0420b0 f5439j;

    /* renamed from: k */
    public int f5440k;

    /* renamed from: l */
    public final LinkedHashSet f5441l;

    /* renamed from: m */
    public ColorStateList f5442m;

    /* renamed from: n */
    public PorterDuff.Mode f5443n;

    /* renamed from: o */
    public int f5444o;

    /* renamed from: p */
    public ImageView.ScaleType f5445p;

    /* renamed from: q */
    public View.OnLongClickListener f5446q;

    /* renamed from: r */
    public CharSequence f5447r;

    /* renamed from: s */
    public final AppCompatTextView f5448s;

    /* renamed from: t */
    public boolean f5449t;

    /* renamed from: u */
    public EditText f5450u;

    /* renamed from: v */
    public final AccessibilityManager f5451v;

    /* renamed from: w */
    public InterfaceC1984d f5452w;

    /* renamed from: x */
    public final C0951k f5453x;

    public C0954n(TextInputLayout textInputLayout, C0241u c0241u) {
        CharSequence text;
        super(textInputLayout.getContext());
        int i7 = 0;
        this.f5440k = 0;
        this.f5441l = new LinkedHashSet();
        this.f5453x = new C0951k(this);
        C0952l c0952l = new C0952l(this);
        this.f5451v = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f5432c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f5433d = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM2663a = m2663a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f5434e = checkableImageButtonM2663a;
        CheckableImageButton checkableImageButtonM2663a2 = m2663a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f5438i = checkableImageButtonM2663a2;
        this.f5439j = new C0420b0(this, c0241u);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f5448s = appCompatTextView;
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        if (typedArray.hasValue(38)) {
            this.f5435f = AbstractC1593j.m3793w(getContext(), c0241u, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f5436g = AbstractC1769e0.m4094o(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m2671i(c0241u.m847A(37));
        }
        checkableImageButtonM2663a.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(checkableImageButtonM2663a, 2);
        checkableImageButtonM2663a.setClickable(false);
        checkableImageButtonM2663a.setPressable(false);
        checkableImageButtonM2663a.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f5442m = AbstractC1593j.m3793w(getContext(), c0241u, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f5443n = AbstractC1769e0.m4094o(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            m2669g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonM2663a2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonM2663a2.setContentDescription(text);
            }
            checkableImageButtonM2663a2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f5442m = AbstractC1593j.m3793w(getContext(), c0241u, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f5443n = AbstractC1769e0.m4094o(typedArray.getInt(55, -1), null);
            }
            m2669g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonM2663a2.getContentDescription() != text2) {
                checkableImageButtonM2663a2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f5444o) {
            this.f5444o = dimensionPixelSize;
            checkableImageButtonM2663a2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonM2663a2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonM2663a.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonM2663a.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeM2501o = AbstractC0836a.m2501o(typedArray.getInt(31, -1));
            this.f5445p = scaleTypeM2501o;
            checkableImageButtonM2663a2.setScaleType(scaleTypeM2501o);
            checkableImageButtonM2663a.setScaleType(scaleTypeM2501o);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        AbstractC1900k0.m4319f(appCompatTextView, 1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            appCompatTextView.setTextColor(c0241u.m888z(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f5447r = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        m2676n();
        frameLayout.addView(checkableImageButtonM2663a2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM2663a);
        textInputLayout.f3897g0.add(c0952l);
        if (textInputLayout.f3894f != null) {
            c0952l.m2660a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0953m(i7, this));
    }

    /* renamed from: a */
    public final CheckableImageButton m2663a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i7) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i7);
        if (AbstractC1593j.m3759Q(getContext())) {
            AbstractC1905m.m4331h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* renamed from: b */
    public final AbstractC0955o m2664b() {
        AbstractC0955o c0945e;
        int i7 = this.f5440k;
        C0420b0 c0420b0 = this.f5439j;
        SparseArray sparseArray = (SparseArray) c0420b0.f2352c;
        AbstractC0955o abstractC0955o = (AbstractC0955o) sparseArray.get(i7);
        if (abstractC0955o != null) {
            return abstractC0955o;
        }
        C0954n c0954n = (C0954n) c0420b0.f2353d;
        if (i7 == -1) {
            c0945e = new C0945e(c0954n, 0);
        } else if (i7 == 0) {
            c0945e = new C0945e(c0954n, 1);
        } else if (i7 == 1) {
            c0945e = new C0961u(c0954n, c0420b0.f2351b);
        } else if (i7 == 2) {
            c0945e = new C0944d(c0954n);
        } else {
            if (i7 != 3) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Invalid end icon mode: "));
            }
            c0945e = new C0950j(c0954n);
        }
        sparseArray.append(i7, c0945e);
        return c0945e;
    }

    /* renamed from: c */
    public final int m2665c() {
        int iM4326c;
        if (m2666d() || m2667e()) {
            CheckableImageButton checkableImageButton = this.f5438i;
            iM4326c = AbstractC1905m.m4326c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth();
        } else {
            iM4326c = 0;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4299e(this.f5448s) + AbstractC1893i0.m4299e(this) + iM4326c;
    }

    /* renamed from: d */
    public final boolean m2666d() {
        return this.f5433d.getVisibility() == 0 && this.f5438i.getVisibility() == 0;
    }

    /* renamed from: e */
    public final boolean m2667e() {
        return this.f5434e.getVisibility() == 0;
    }

    /* renamed from: f */
    public final void m2668f(boolean z6) {
        boolean z7;
        boolean zIsActivated;
        boolean z8;
        AbstractC0955o abstractC0955oM2664b = m2664b();
        boolean zMo2678j = abstractC0955oM2664b.mo2678j();
        CheckableImageButton checkableImageButton = this.f5438i;
        boolean z9 = true;
        if (!zMo2678j || (z8 = checkableImageButton.f3527f) == abstractC0955oM2664b.mo2655k()) {
            z7 = false;
        } else {
            checkableImageButton.setChecked(!z8);
            z7 = true;
        }
        if (!(abstractC0955oM2664b instanceof C0950j) || (zIsActivated = checkableImageButton.isActivated()) == ((C0950j) abstractC0955oM2664b).f5421l) {
            z9 = z7;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z6 || z9) {
            AbstractC0836a.m2476W(this.f5432c, checkableImageButton, this.f5442m);
        }
    }

    /* renamed from: g */
    public final void m2669g(int i7) {
        if (this.f5440k == i7) {
            return;
        }
        AbstractC0955o abstractC0955oM2664b = m2664b();
        InterfaceC1984d interfaceC1984d = this.f5452w;
        AccessibilityManager accessibilityManager = this.f5451v;
        if (interfaceC1984d != null && accessibilityManager != null) {
            AbstractC1983c.m4496b(accessibilityManager, interfaceC1984d);
        }
        this.f5452w = null;
        abstractC0955oM2664b.mo2649r();
        this.f5440k = i7;
        Iterator it = this.f5441l.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        m2670h(i7 != 0);
        AbstractC0955o abstractC0955oM2664b2 = m2664b();
        int iMo2642d = this.f5439j.f2350a;
        if (iMo2642d == 0) {
            iMo2642d = abstractC0955oM2664b2.mo2642d();
        }
        Drawable drawableM2463H = iMo2642d != 0 ? AbstractC0836a.m2463H(getContext(), iMo2642d) : null;
        CheckableImageButton checkableImageButton = this.f5438i;
        checkableImageButton.setImageDrawable(drawableM2463H);
        TextInputLayout textInputLayout = this.f5432c;
        if (drawableM2463H != null) {
            AbstractC0836a.m2492h(textInputLayout, checkableImageButton, this.f5442m, this.f5443n);
            AbstractC0836a.m2476W(textInputLayout, checkableImageButton, this.f5442m);
        }
        int iMo2641c = abstractC0955oM2664b2.mo2641c();
        CharSequence text = iMo2641c != 0 ? getResources().getText(iMo2641c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(abstractC0955oM2664b2.mo2678j());
        if (!abstractC0955oM2664b2.mo2654i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i7);
        }
        abstractC0955oM2664b2.mo2648q();
        InterfaceC1984d interfaceC1984dMo2653h = abstractC0955oM2664b2.mo2653h();
        this.f5452w = interfaceC1984dMo2653h;
        if (interfaceC1984dMo2653h != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(this)) {
                AbstractC1983c.m4495a(accessibilityManager, this.f5452w);
            }
        }
        View.OnClickListener onClickListenerMo2644f = abstractC0955oM2664b2.mo2644f();
        View.OnLongClickListener onLongClickListener = this.f5446q;
        checkableImageButton.setOnClickListener(onClickListenerMo2644f);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
        EditText editText = this.f5450u;
        if (editText != null) {
            abstractC0955oM2664b2.mo2646l(editText);
            m2672j(abstractC0955oM2664b2);
        }
        AbstractC0836a.m2492h(textInputLayout, checkableImageButton, this.f5442m, this.f5443n);
        m2668f(true);
    }

    /* renamed from: h */
    public final void m2670h(boolean z6) {
        if (m2666d() != z6) {
            this.f5438i.setVisibility(z6 ? 0 : 8);
            m2673k();
            m2675m();
            this.f5432c.m2055q();
        }
    }

    /* renamed from: i */
    public final void m2671i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5434e;
        checkableImageButton.setImageDrawable(drawable);
        m2674l();
        AbstractC0836a.m2492h(this.f5432c, checkableImageButton, this.f5435f, this.f5436g);
    }

    /* renamed from: j */
    public final void m2672j(AbstractC0955o abstractC0955o) {
        if (this.f5450u == null) {
            return;
        }
        if (abstractC0955o.mo2643e() != null) {
            this.f5450u.setOnFocusChangeListener(abstractC0955o.mo2643e());
        }
        if (abstractC0955o.mo2645g() != null) {
            this.f5438i.setOnFocusChangeListener(abstractC0955o.mo2645g());
        }
    }

    /* renamed from: k */
    public final void m2673k() {
        this.f5433d.setVisibility((this.f5438i.getVisibility() != 0 || m2667e()) ? 8 : 0);
        setVisibility((m2666d() || m2667e() || !((this.f5447r == null || this.f5449t) ? 8 : false)) ? 0 : 8);
    }

    /* renamed from: l */
    public final void m2674l() {
        CheckableImageButton checkableImageButton = this.f5434e;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f5432c;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f3906l.f5482q && textInputLayout.m2051m()) ? 0 : 8);
        m2673k();
        m2675m();
        if (this.f5440k != 0) {
            return;
        }
        textInputLayout.m2055q();
    }

    /* renamed from: m */
    public final void m2675m() {
        int iM4299e;
        TextInputLayout textInputLayout = this.f5432c;
        if (textInputLayout.f3894f == null) {
            return;
        }
        if (m2666d() || m2667e()) {
            iM4299e = 0;
        } else {
            EditText editText = textInputLayout.f3894f;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            iM4299e = AbstractC1893i0.m4299e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f3894f.getPaddingTop();
        int paddingBottom = textInputLayout.f3894f.getPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(this.f5448s, dimensionPixelSize, paddingTop, iM4299e, paddingBottom);
    }

    /* renamed from: n */
    public final void m2676n() {
        AppCompatTextView appCompatTextView = this.f5448s;
        int visibility = appCompatTextView.getVisibility();
        int i7 = (this.f5447r == null || this.f5449t) ? 8 : 0;
        if (visibility != i7) {
            m2664b().mo2647o(i7 == 0);
        }
        m2673k();
        appCompatTextView.setVisibility(i7);
        this.f5432c.m2055q();
    }
}
