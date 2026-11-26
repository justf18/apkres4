package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.RunnableC0064d;
import androidx.activity.RunnableC0071k;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.p008ui.platform.C0127e2;
import androidx.emoji2.text.C0241u;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p015b5.C0515a;
import p015b5.C0525f;
import p015b5.C0528i;
import p015b5.C0529j;
import p015b5.C0532m;
import p015b5.C0533n;
import p015b5.C0535p;
import p015b5.InterfaceC0521d;
import p029d4.C0724a;
import p029d4.C0725b;
import p048g.AbstractC0836a;
import p062h5.C0946f;
import p062h5.C0947g;
import p062h5.C0950j;
import p062h5.C0952l;
import p062h5.C0954n;
import p062h5.C0957q;
import p062h5.C0958r;
import p062h5.C0962v;
import p062h5.C0963w;
import p062h5.C0964x;
import p062h5.C0966z;
import p062h5.InterfaceC0965y;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1120c;
import p075j2.AbstractC1121d;
import p087l.AbstractC1257h1;
import p087l.C1322v;
import p090l2.AbstractC1351a;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p130q3.AbstractC1718n;
import p130q3.C1711g;
import p136r2.AbstractC1742g;
import p136r2.AbstractC1743h;
import p136r2.AbstractC1744i;
import p136r2.C1737b;
import p138r4.AbstractC1768e;
import p138r4.AbstractC1769e0;
import p138r4.C1766d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1918q0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: D0 */
    public static final int[][] f3859D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    public ColorStateList f3860A;

    /* renamed from: A0 */
    public boolean f3861A0;

    /* renamed from: B */
    public ColorStateList f3862B;

    /* renamed from: B0 */
    public boolean f3863B0;

    /* renamed from: C */
    public ColorStateList f3864C;

    /* renamed from: C0 */
    public boolean f3865C0;

    /* renamed from: D */
    public ColorStateList f3866D;

    /* renamed from: E */
    public boolean f3867E;

    /* renamed from: F */
    public CharSequence f3868F;

    /* renamed from: G */
    public boolean f3869G;

    /* renamed from: H */
    public C0529j f3870H;

    /* renamed from: I */
    public C0529j f3871I;

    /* renamed from: J */
    public StateListDrawable f3872J;

    /* renamed from: K */
    public boolean f3873K;

    /* renamed from: L */
    public C0529j f3874L;

    /* renamed from: M */
    public C0529j f3875M;

    /* renamed from: N */
    public C0535p f3876N;

    /* renamed from: O */
    public boolean f3877O;

    /* renamed from: P */
    public final int f3878P;

    /* renamed from: Q */
    public int f3879Q;

    /* renamed from: R */
    public int f3880R;

    /* renamed from: S */
    public int f3881S;

    /* renamed from: T */
    public int f3882T;

    /* renamed from: U */
    public int f3883U;

    /* renamed from: V */
    public int f3884V;

    /* renamed from: W */
    public int f3885W;

    /* renamed from: a0 */
    public final Rect f3886a0;

    /* renamed from: b0 */
    public final Rect f3887b0;

    /* renamed from: c */
    public final FrameLayout f3888c;

    /* renamed from: c0 */
    public final RectF f3889c0;

    /* renamed from: d */
    public final C0962v f3890d;

    /* renamed from: d0 */
    public Typeface f3891d0;

    /* renamed from: e */
    public final C0954n f3892e;

    /* renamed from: e0 */
    public ColorDrawable f3893e0;

    /* renamed from: f */
    public EditText f3894f;

    /* renamed from: f0 */
    public int f3895f0;

    /* renamed from: g */
    public CharSequence f3896g;

    /* renamed from: g0 */
    public final LinkedHashSet f3897g0;

    /* renamed from: h */
    public int f3898h;

    /* renamed from: h0 */
    public ColorDrawable f3899h0;

    /* renamed from: i */
    public int f3900i;

    /* renamed from: i0 */
    public int f3901i0;

    /* renamed from: j */
    public int f3902j;

    /* renamed from: j0 */
    public Drawable f3903j0;

    /* renamed from: k */
    public int f3904k;

    /* renamed from: k0 */
    public ColorStateList f3905k0;

    /* renamed from: l */
    public final C0958r f3906l;

    /* renamed from: l0 */
    public ColorStateList f3907l0;

    /* renamed from: m */
    public boolean f3908m;

    /* renamed from: m0 */
    public int f3909m0;

    /* renamed from: n */
    public int f3910n;

    /* renamed from: n0 */
    public int f3911n0;

    /* renamed from: o */
    public boolean f3912o;

    /* renamed from: o0 */
    public int f3913o0;

    /* renamed from: p */
    public InterfaceC0965y f3914p;

    /* renamed from: p0 */
    public ColorStateList f3915p0;

    /* renamed from: q */
    public AppCompatTextView f3916q;

    /* renamed from: q0 */
    public int f3917q0;

    /* renamed from: r */
    public int f3918r;

    /* renamed from: r0 */
    public int f3919r0;

    /* renamed from: s */
    public int f3920s;

    /* renamed from: s0 */
    public int f3921s0;

    /* renamed from: t */
    public CharSequence f3922t;

    /* renamed from: t0 */
    public int f3923t0;

    /* renamed from: u */
    public boolean f3924u;

    /* renamed from: u0 */
    public int f3925u0;

    /* renamed from: v */
    public AppCompatTextView f3926v;

    /* renamed from: v0 */
    public boolean f3927v0;

    /* renamed from: w */
    public ColorStateList f3928w;

    /* renamed from: w0 */
    public final C1766d f3929w0;

    /* renamed from: x */
    public int f3930x;

    /* renamed from: x0 */
    public boolean f3931x0;

    /* renamed from: y */
    public C1711g f3932y;

    /* renamed from: y0 */
    public boolean f3933y0;

    /* renamed from: z */
    public C1711g f3934z;

    /* renamed from: z0 */
    public ValueAnimator f3935z0;

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f3894f;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.f3870H;
        }
        int iM2460E = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorControlHighlight, this.f3894f);
        int i7 = this.f3879Q;
        int[][] iArr = f3859D0;
        if (i7 != 2) {
            if (i7 != 1) {
                return null;
            }
            C0529j c0529j = this.f3870H;
            int i8 = this.f3885W;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC0836a.m2470Q(iM2460E, 0.1f, i8), i8}), c0529j, c0529j);
        }
        Context context = getContext();
        C0529j c0529j2 = this.f3870H;
        TypedValue typedValueM3773g0 = AbstractC1593j.m3773g0(context, com.sekolah.cbt.R.attr.colorSurface, "TextInputLayout");
        int i9 = typedValueM3773g0.resourceId;
        int iM2976a = i9 != 0 ? AbstractC1120c.m2976a(context, i9) : typedValueM3773g0.data;
        C0529j c0529j3 = new C0529j(c0529j2.f2921c.f2902a);
        int iM2470Q = AbstractC0836a.m2470Q(iM2460E, 0.1f, iM2976a);
        c0529j3.m1758m(new ColorStateList(iArr, new int[]{iM2470Q, 0}));
        c0529j3.setTint(iM2976a);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM2470Q, iM2976a});
        C0529j c0529j4 = new C0529j(c0529j2.f2921c.f2902a);
        c0529j4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0529j3, c0529j4), c0529j2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f3872J == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f3872J = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f3872J.addState(new int[0], m2045f(false));
        }
        return this.f3872J;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f3871I == null) {
            this.f3871I = m2045f(true);
        }
        return this.f3871I;
    }

    /* renamed from: k */
    public static void m2039k(ViewGroup viewGroup, boolean z6) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            childAt.setEnabled(z6);
            if (childAt instanceof ViewGroup) {
                m2039k((ViewGroup) childAt, z6);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f3894f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        getEndIconMode();
        this.f3894f = editText;
        int i7 = this.f3898h;
        if (i7 != -1) {
            setMinEms(i7);
        } else {
            setMinWidth(this.f3902j);
        }
        int i8 = this.f3900i;
        if (i8 != -1) {
            setMaxEms(i8);
        } else {
            setMaxWidth(this.f3904k);
        }
        this.f3873K = false;
        m2048i();
        setTextInputAccessibilityDelegate(new C0964x(this));
        Typeface typeface = this.f3894f.getTypeface();
        C1766d c1766d = this.f3929w0;
        boolean zM4072m = c1766d.m4072m(typeface);
        boolean zM4074o = c1766d.m4074o(typeface);
        if (zM4072m || zM4074o) {
            c1766d.m4068i(false);
        }
        float textSize = this.f3894f.getTextSize();
        if (c1766d.f7597l != textSize) {
            c1766d.f7597l = textSize;
            c1766d.m4068i(false);
        }
        int i9 = Build.VERSION.SDK_INT;
        float letterSpacing = this.f3894f.getLetterSpacing();
        if (c1766d.f7588g0 != letterSpacing) {
            c1766d.f7588g0 = letterSpacing;
            c1766d.m4068i(false);
        }
        int gravity = this.f3894f.getGravity();
        c1766d.m4071l((gravity & (-113)) | 48);
        if (c1766d.f7593j != gravity) {
            c1766d.f7593j = gravity;
            c1766d.m4068i(false);
        }
        this.f3894f.addTextChangedListener(new C0963w(this, 0));
        if (this.f3905k0 == null) {
            this.f3905k0 = this.f3894f.getHintTextColors();
        }
        if (this.f3867E) {
            if (TextUtils.isEmpty(this.f3868F)) {
                CharSequence hint = this.f3894f.getHint();
                this.f3896g = hint;
                setHint(hint);
                this.f3894f.setHint((CharSequence) null);
            }
            this.f3869G = true;
        }
        if (i9 >= 29) {
            m2054p();
        }
        if (this.f3916q != null) {
            m2052n(this.f3894f.getText());
        }
        m2056r();
        this.f3906l.m2681b();
        this.f3890d.bringToFront();
        C0954n c0954n = this.f3892e;
        c0954n.bringToFront();
        Iterator it = this.f3897g0.iterator();
        while (it.hasNext()) {
            ((C0952l) it.next()).m2660a(this);
        }
        c0954n.m2675m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m2059u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f3868F)) {
            return;
        }
        this.f3868F = charSequence;
        C1766d c1766d = this.f3929w0;
        if (charSequence == null || !TextUtils.equals(c1766d.f7555G, charSequence)) {
            c1766d.f7555G = charSequence;
            c1766d.f7556H = null;
            Bitmap bitmap = c1766d.f7559K;
            if (bitmap != null) {
                bitmap.recycle();
                c1766d.f7559K = null;
            }
            c1766d.m4068i(false);
        }
        if (this.f3927v0) {
            return;
        }
        m2049j();
    }

    private void setPlaceholderTextEnabled(boolean z6) {
        if (this.f3924u == z6) {
            return;
        }
        if (z6) {
            AppCompatTextView appCompatTextView = this.f3926v;
            if (appCompatTextView != null) {
                this.f3888c.addView(appCompatTextView);
                this.f3926v.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f3926v;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f3926v = null;
        }
        this.f3924u = z6;
    }

    /* renamed from: a */
    public final void m2040a(float f7) {
        C1766d c1766d = this.f3929w0;
        if (c1766d.f7577b == f7) {
            return;
        }
        if (this.f3935z0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f3935z0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC1593j.m3772f0(getContext(), com.sekolah.cbt.R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8731b));
            this.f3935z0.setDuration(AbstractC1593j.m3771e0(getContext(), com.sekolah.cbt.R.attr.motionDurationMedium4, 167));
            this.f3935z0.addUpdateListener(new C0724a(3, this));
        }
        this.f3935z0.setFloatValues(c1766d.f7577b, f7);
        this.f3935z0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i7, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f3888c;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m2058t();
        setEditText((EditText) view);
    }

    /* renamed from: b */
    public final void m2041b() {
        int i7;
        int i8;
        C0529j c0529j = this.f3870H;
        if (c0529j == null) {
            return;
        }
        C0535p c0535p = c0529j.f2921c.f2902a;
        C0535p c0535p2 = this.f3876N;
        if (c0535p != c0535p2) {
            c0529j.setShapeAppearanceModel(c0535p2);
        }
        if (this.f3879Q == 2 && (i7 = this.f3881S) > -1 && (i8 = this.f3884V) != 0) {
            C0529j c0529j2 = this.f3870H;
            c0529j2.m1764s(i7);
            c0529j2.m1763r(ColorStateList.valueOf(i8));
        }
        int iM3327c = this.f3885W;
        if (this.f3879Q == 1) {
            iM3327c = AbstractC1351a.m3327c(this.f3885W, AbstractC0836a.m2461F(getContext(), com.sekolah.cbt.R.attr.colorSurface, 0));
        }
        this.f3885W = iM3327c;
        this.f3870H.m1758m(ColorStateList.valueOf(iM3327c));
        C0529j c0529j3 = this.f3874L;
        if (c0529j3 != null && this.f3875M != null) {
            if (this.f3881S > -1 && this.f3884V != 0) {
                c0529j3.m1758m(this.f3894f.isFocused() ? ColorStateList.valueOf(this.f3909m0) : ColorStateList.valueOf(this.f3884V));
                this.f3875M.m1758m(ColorStateList.valueOf(this.f3884V));
            }
            invalidate();
        }
        m2057s();
    }

    /* renamed from: c */
    public final int m2042c() {
        float fM4065e;
        if (!this.f3867E) {
            return 0;
        }
        int i7 = this.f3879Q;
        C1766d c1766d = this.f3929w0;
        if (i7 == 0) {
            fM4065e = c1766d.m4065e();
        } else {
            if (i7 != 2) {
                return 0;
            }
            fM4065e = c1766d.m4065e() / 2.0f;
        }
        return (int) fM4065e;
    }

    /* renamed from: d */
    public final C1711g m2043d() {
        C1711g c1711g = new C1711g();
        c1711g.f7364e = AbstractC1593j.m3771e0(getContext(), com.sekolah.cbt.R.attr.motionDurationShort2, 87);
        c1711g.f7365f = AbstractC1593j.m3772f0(getContext(), com.sekolah.cbt.R.attr.motionEasingLinearInterpolator, AbstractC2156a.f8730a);
        return c1711g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i7) {
        EditText editText = this.f3894f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i7);
            return;
        }
        if (this.f3896g != null) {
            boolean z6 = this.f3869G;
            this.f3869G = false;
            CharSequence hint = editText.getHint();
            this.f3894f.setHint(this.f3896g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i7);
                return;
            } finally {
                this.f3894f.setHint(hint);
                this.f3869G = z6;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i7);
        onProvideAutofillVirtualStructure(viewStructure, i7);
        FrameLayout frameLayout = this.f3888c;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i8 = 0; i8 < frameLayout.getChildCount(); i8++) {
            View childAt = frameLayout.getChildAt(i8);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i8);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i7);
            if (childAt == this.f3894f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f3863B0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f3863B0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C0529j c0529j;
        super.draw(canvas);
        boolean z6 = this.f3867E;
        C1766d c1766d = this.f3929w0;
        if (z6) {
            c1766d.m4064d(canvas);
        }
        if (this.f3875M == null || (c0529j = this.f3874L) == null) {
            return;
        }
        c0529j.draw(canvas);
        if (this.f3894f.isFocused()) {
            Rect bounds = this.f3875M.getBounds();
            Rect bounds2 = this.f3874L.getBounds();
            float f7 = c1766d.f7577b;
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC2156a.m4805c(iCenterX, f7, bounds2.left);
            bounds.right = AbstractC2156a.m4805c(iCenterX, f7, bounds2.right);
            this.f3875M.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f3861A0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f3861A0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            r4.d r3 = r4.f3929w0
            if (r3 == 0) goto L2f
            r3.f7566R = r1
            android.content.res.ColorStateList r1 = r3.f7603o
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.f7601n
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.m4068i(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.f3894f
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = p151t2.AbstractC1945z0.f7889a
            boolean r3 = p151t2.AbstractC1900k0.m4316c(r4)
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.m2059u(r0, r2)
        L47:
            r4.m2056r()
            r4.m2062x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.f3861A0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    /* renamed from: e */
    public final boolean m2044e() {
        return this.f3867E && !TextUtils.isEmpty(this.f3868F) && (this.f3870H instanceof C0947g);
    }

    /* renamed from: f */
    public final C0529j m2045f(boolean z6) throws Resources.NotFoundException {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_shape_corner_size_small_component);
        float f7 = z6 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f3894f;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.sekolah.cbt.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C0532m c0532m = new C0532m();
        C0532m c0532m2 = new C0532m();
        C0532m c0532m3 = new C0532m();
        C0532m c0532m4 = new C0532m();
        int i7 = 0;
        C0525f c0525f = new C0525f(i7);
        C0525f c0525f2 = new C0525f(i7);
        C0525f c0525f3 = new C0525f(i7);
        C0525f c0525f4 = new C0525f(i7);
        C0515a c0515a = new C0515a(f7);
        C0515a c0515a2 = new C0515a(f7);
        C0515a c0515a3 = new C0515a(dimensionPixelOffset);
        C0515a c0515a4 = new C0515a(dimensionPixelOffset);
        C0535p c0535p = new C0535p();
        c0535p.f2960a = c0532m;
        c0535p.f2961b = c0532m2;
        c0535p.f2962c = c0532m3;
        c0535p.f2963d = c0532m4;
        c0535p.f2964e = c0515a;
        c0535p.f2965f = c0515a2;
        c0535p.f2966g = c0515a4;
        c0535p.f2967h = c0515a3;
        c0535p.f2968i = c0525f;
        c0535p.f2969j = c0525f2;
        c0535p.f2970k = c0525f3;
        c0535p.f2971l = c0525f4;
        EditText editText2 = this.f3894f;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = C0529j.f2920z;
            TypedValue typedValueM3773g0 = AbstractC1593j.m3773g0(context, com.sekolah.cbt.R.attr.colorSurface, C0529j.class.getSimpleName());
            int i8 = typedValueM3773g0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i8 != 0 ? AbstractC1120c.m2976a(context, i8) : typedValueM3773g0.data);
        }
        C0529j c0529j = new C0529j();
        c0529j.m1756k(context);
        c0529j.m1758m(dropDownBackgroundTintList);
        c0529j.m1757l(popupElevation);
        c0529j.setShapeAppearanceModel(c0535p);
        C0528i c0528i = c0529j.f2921c;
        if (c0528i.f2908g == null) {
            c0528i.f2908g = new Rect();
        }
        c0529j.f2921c.f2908g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        c0529j.invalidateSelf();
        return c0529j;
    }

    /* renamed from: g */
    public final int m2046g(int i7, boolean z6) {
        return ((z6 || getPrefixText() == null) ? (!z6 || getSuffixText() == null) ? this.f3894f.getCompoundPaddingLeft() : this.f3892e.m2665c() : this.f3890d.m2690a()) + i7;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f3894f;
        if (editText == null) {
            return super.getBaseline();
        }
        return m2042c() + getPaddingTop() + editText.getBaseline();
    }

    public C0529j getBoxBackground() {
        int i7 = this.f3879Q;
        if (i7 == 1 || i7 == 2) {
            return this.f3870H;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f3885W;
    }

    public int getBoxBackgroundMode() {
        return this.f3879Q;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f3880R;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        RectF rectF = this.f3889c0;
        return zM4091l ? this.f3876N.f2967h.mo1734a(rectF) : this.f3876N.f2966g.mo1734a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        RectF rectF = this.f3889c0;
        return zM4091l ? this.f3876N.f2966g.mo1734a(rectF) : this.f3876N.f2967h.mo1734a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        RectF rectF = this.f3889c0;
        return zM4091l ? this.f3876N.f2964e.mo1734a(rectF) : this.f3876N.f2965f.mo1734a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        RectF rectF = this.f3889c0;
        return zM4091l ? this.f3876N.f2965f.mo1734a(rectF) : this.f3876N.f2964e.mo1734a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f3913o0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f3915p0;
    }

    public int getBoxStrokeWidth() {
        return this.f3882T;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f3883U;
    }

    public int getCounterMaxLength() {
        return this.f3910n;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f3908m && this.f3912o && (appCompatTextView = this.f3916q) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f3862B;
    }

    public ColorStateList getCounterTextColor() {
        return this.f3860A;
    }

    public ColorStateList getCursorColor() {
        return this.f3864C;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f3866D;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f3905k0;
    }

    public EditText getEditText() {
        return this.f3894f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f3892e.f5438i.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f3892e.f5438i.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f3892e.f5444o;
    }

    public int getEndIconMode() {
        return this.f3892e.f5440k;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f3892e.f5445p;
    }

    public CheckableImageButton getEndIconView() {
        return this.f3892e.f5438i;
    }

    public CharSequence getError() {
        C0958r c0958r = this.f3906l;
        if (c0958r.f5482q) {
            return c0958r.f5481p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f3906l.f5485t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f3906l.f5484s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f3906l.f5483r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f3892e.f5434e.getDrawable();
    }

    public CharSequence getHelperText() {
        C0958r c0958r = this.f3906l;
        if (c0958r.f5489x) {
            return c0958r.f5488w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f3906l.f5490y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f3867E) {
            return this.f3868F;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f3929w0.m4065e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C1766d c1766d = this.f3929w0;
        return c1766d.m4066f(c1766d.f7603o);
    }

    public ColorStateList getHintTextColor() {
        return this.f3907l0;
    }

    public InterfaceC0965y getLengthCounter() {
        return this.f3914p;
    }

    public int getMaxEms() {
        return this.f3900i;
    }

    public int getMaxWidth() {
        return this.f3904k;
    }

    public int getMinEms() {
        return this.f3898h;
    }

    public int getMinWidth() {
        return this.f3902j;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f3892e.f5438i.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f3892e.f5438i.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f3924u) {
            return this.f3922t;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f3930x;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f3928w;
    }

    public CharSequence getPrefixText() {
        return this.f3890d.f5502e;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f3890d.f5501d.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f3890d.f5501d;
    }

    public C0535p getShapeAppearanceModel() {
        return this.f3876N;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f3890d.f5503f.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f3890d.f5503f.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f3890d.f5506i;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f3890d.f5507j;
    }

    public CharSequence getSuffixText() {
        return this.f3892e.f5447r;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f3892e.f5448s.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f3892e.f5448s;
    }

    public Typeface getTypeface() {
        return this.f3891d0;
    }

    /* renamed from: h */
    public final int m2047h(int i7, boolean z6) {
        return i7 - ((z6 || getSuffixText() == null) ? (!z6 || getPrefixText() == null) ? this.f3894f.getCompoundPaddingRight() : this.f3890d.m2690a() : this.f3892e.m2665c());
    }

    /* renamed from: i */
    public final void m2048i() {
        int i7 = this.f3879Q;
        if (i7 == 0) {
            this.f3870H = null;
            this.f3874L = null;
            this.f3875M = null;
        } else if (i7 == 1) {
            this.f3870H = new C0529j(this.f3876N);
            this.f3874L = new C0529j();
            this.f3875M = new C0529j();
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException(this.f3879Q + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f3867E || (this.f3870H instanceof C0947g)) {
                this.f3870H = new C0529j(this.f3876N);
            } else {
                C0535p c0535p = this.f3876N;
                int i8 = C0947g.f5409B;
                if (c0535p == null) {
                    c0535p = new C0535p();
                }
                C0946f c0946f = new C0946f(c0535p, new RectF());
                C0947g c0947g = new C0947g(c0946f);
                c0947g.f5410A = c0946f;
                this.f3870H = c0947g;
            }
            this.f3874L = null;
            this.f3875M = null;
        }
        m2057s();
        m2062x();
        if (this.f3879Q == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f3880R = getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (AbstractC1593j.m3759Q(getContext())) {
                this.f3880R = getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f3894f != null && this.f3879Q == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f3894f;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1893i0.m4305k(editText, AbstractC1893i0.m4300f(editText), getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_filled_edittext_font_2_0_padding_top), AbstractC1893i0.m4299e(this.f3894f), getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (AbstractC1593j.m3759Q(getContext())) {
                EditText editText2 = this.f3894f;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                AbstractC1893i0.m4305k(editText2, AbstractC1893i0.m4300f(editText2), getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_filled_edittext_font_1_3_padding_top), AbstractC1893i0.m4299e(this.f3894f), getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f3879Q != 0) {
            m2058t();
        }
        EditText editText3 = this.f3894f;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i9 = this.f3879Q;
                if (i9 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i9 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2049j() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m2049j():void");
    }

    /* renamed from: l */
    public final void m2050l(AppCompatTextView appCompatTextView, int i7) {
        try {
            appCompatTextView.setTextAppearance(i7);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.sekolah.cbt.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(AbstractC1120c.m2976a(getContext(), com.sekolah.cbt.R.color.design_error));
    }

    /* renamed from: m */
    public final boolean m2051m() {
        C0958r c0958r = this.f3906l;
        return (c0958r.f5480o != 1 || c0958r.f5483r == null || TextUtils.isEmpty(c0958r.f5481p)) ? false : true;
    }

    /* renamed from: n */
    public final void m2052n(Editable editable) {
        ((C0127e2) this.f3914p).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z6 = this.f3912o;
        int i7 = this.f3910n;
        if (i7 == -1) {
            this.f3916q.setText(String.valueOf(length));
            this.f3916q.setContentDescription(null);
            this.f3912o = false;
        } else {
            this.f3912o = length > i7;
            Context context = getContext();
            this.f3916q.setContentDescription(context.getString(this.f3912o ? com.sekolah.cbt.R.string.character_counter_overflowed_content_description : com.sekolah.cbt.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f3910n)));
            if (z6 != this.f3912o) {
                m2053o();
            }
            String str = C1737b.f7438b;
            Locale locale = Locale.getDefault();
            int i8 = AbstractC1744i.f7452a;
            C1737b c1737b = AbstractC1743h.m4045a(locale) == 1 ? C1737b.f7441e : C1737b.f7440d;
            AppCompatTextView appCompatTextView = this.f3916q;
            String string = getContext().getString(com.sekolah.cbt.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f3910n));
            c1737b.getClass();
            C0725b c0725b = AbstractC1742g.f7448a;
            appCompatTextView.setText(string != null ? c1737b.m4041c(string).toString() : null);
        }
        if (this.f3894f == null || z6 == this.f3912o) {
            return;
        }
        m2059u(false, false);
        m2062x();
        m2056r();
    }

    /* renamed from: o */
    public final void m2053o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f3916q;
        if (appCompatTextView != null) {
            m2050l(appCompatTextView, this.f3912o ? this.f3918r : this.f3920s);
            if (!this.f3912o && (colorStateList2 = this.f3860A) != null) {
                this.f3916q.setTextColor(colorStateList2);
            }
            if (!this.f3912o || (colorStateList = this.f3862B) == null) {
                return;
            }
            this.f3916q.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3929w0.m4067h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        C0954n c0954n = this.f3892e;
        c0954n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z6 = false;
        this.f3865C0 = false;
        if (this.f3894f != null && this.f3894f.getMeasuredHeight() < (iMax = Math.max(c0954n.getMeasuredHeight(), this.f3890d.getMeasuredHeight()))) {
            this.f3894f.setMinimumHeight(iMax);
            z6 = true;
        }
        boolean zM2055q = m2055q();
        if (z6 || zM2055q) {
            this.f3894f.post(new RunnableC0064d(14, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        EditText editText = this.f3894f;
        if (editText != null) {
            Rect rect = this.f3886a0;
            AbstractC1768e.m4077a(this, editText, rect);
            C0529j c0529j = this.f3874L;
            if (c0529j != null) {
                int i11 = rect.bottom;
                c0529j.setBounds(rect.left, i11 - this.f3882T, rect.right, i11);
            }
            C0529j c0529j2 = this.f3875M;
            if (c0529j2 != null) {
                int i12 = rect.bottom;
                c0529j2.setBounds(rect.left, i12 - this.f3883U, rect.right, i12);
            }
            if (this.f3867E) {
                float textSize = this.f3894f.getTextSize();
                C1766d c1766d = this.f3929w0;
                if (c1766d.f7597l != textSize) {
                    c1766d.f7597l = textSize;
                    c1766d.m4068i(false);
                }
                int gravity = this.f3894f.getGravity();
                c1766d.m4071l((gravity & (-113)) | 48);
                if (c1766d.f7593j != gravity) {
                    c1766d.f7593j = gravity;
                    c1766d.m4068i(false);
                }
                if (this.f3894f == null) {
                    throw new IllegalStateException();
                }
                boolean zM4091l = AbstractC1769e0.m4091l(this);
                int i13 = rect.bottom;
                Rect rect2 = this.f3887b0;
                rect2.bottom = i13;
                int i14 = this.f3879Q;
                if (i14 == 1) {
                    rect2.left = m2046g(rect.left, zM4091l);
                    rect2.top = rect.top + this.f3880R;
                    rect2.right = m2047h(rect.right, zM4091l);
                } else if (i14 != 2) {
                    rect2.left = m2046g(rect.left, zM4091l);
                    rect2.top = getPaddingTop();
                    rect2.right = m2047h(rect.right, zM4091l);
                } else {
                    rect2.left = this.f3894f.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - m2042c();
                    rect2.right = rect.right - this.f3894f.getPaddingRight();
                }
                int i15 = rect2.left;
                int i16 = rect2.top;
                int i17 = rect2.right;
                int i18 = rect2.bottom;
                Rect rect3 = c1766d.f7589h;
                if (rect3.left != i15 || rect3.top != i16 || rect3.right != i17 || rect3.bottom != i18) {
                    rect3.set(i15, i16, i17, i18);
                    c1766d.f7567S = true;
                }
                if (this.f3894f == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c1766d.f7569U;
                textPaint.setTextSize(c1766d.f7597l);
                textPaint.setTypeface(c1766d.f7617z);
                textPaint.setLetterSpacing(c1766d.f7588g0);
                float f7 = -textPaint.ascent();
                rect2.left = this.f3894f.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.f3879Q != 1 || this.f3894f.getMinLines() > 1) ? rect.top + this.f3894f.getCompoundPaddingTop() : (int) (rect.centerY() - (f7 / 2.0f));
                rect2.right = rect.right - this.f3894f.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.f3879Q != 1 || this.f3894f.getMinLines() > 1) ? rect.bottom - this.f3894f.getCompoundPaddingBottom() : (int) (rect2.top + f7);
                rect2.bottom = compoundPaddingBottom;
                int i19 = rect2.left;
                int i20 = rect2.top;
                int i21 = rect2.right;
                Rect rect4 = c1766d.f7587g;
                if (rect4.left != i19 || rect4.top != i20 || rect4.right != i21 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i19, i20, i21, compoundPaddingBottom);
                    c1766d.f7567S = true;
                }
                c1766d.m4068i(false);
                if (!m2044e() || this.f3927v0) {
                    return;
                }
                m2049j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        EditText editText;
        super.onMeasure(i7, i8);
        boolean z6 = this.f3865C0;
        C0954n c0954n = this.f3892e;
        if (!z6) {
            c0954n.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f3865C0 = true;
        }
        if (this.f3926v != null && (editText = this.f3894f) != null) {
            this.f3926v.setGravity(editText.getGravity());
            this.f3926v.setPadding(this.f3894f.getCompoundPaddingLeft(), this.f3894f.getCompoundPaddingTop(), this.f3894f.getCompoundPaddingRight(), this.f3894f.getCompoundPaddingBottom());
        }
        c0954n.m2675m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0966z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0966z c0966z = (C0966z) parcelable;
        super.onRestoreInstanceState(c0966z.f90c);
        setError(c0966z.f5513e);
        if (c0966z.f5514f) {
            post(new RunnableC0071k(5, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        boolean z6 = i7 == 1;
        if (z6 != this.f3877O) {
            InterfaceC0521d interfaceC0521d = this.f3876N.f2964e;
            RectF rectF = this.f3889c0;
            float fMo1734a = interfaceC0521d.mo1734a(rectF);
            float fMo1734a2 = this.f3876N.f2965f.mo1734a(rectF);
            float fMo1734a3 = this.f3876N.f2967h.mo1734a(rectF);
            float fMo1734a4 = this.f3876N.f2966g.mo1734a(rectF);
            C0535p c0535p = this.f3876N;
            AbstractC0000a abstractC0000a = c0535p.f2960a;
            AbstractC0000a abstractC0000a2 = c0535p.f2961b;
            AbstractC0000a abstractC0000a3 = c0535p.f2963d;
            AbstractC0000a abstractC0000a4 = c0535p.f2962c;
            C0525f c0525f = new C0525f(0);
            C0525f c0525f2 = new C0525f(0);
            C0525f c0525f3 = new C0525f(0);
            C0525f c0525f4 = new C0525f(0);
            C0515a c0515a = new C0515a(fMo1734a2);
            C0515a c0515a2 = new C0515a(fMo1734a);
            C0515a c0515a3 = new C0515a(fMo1734a4);
            C0515a c0515a4 = new C0515a(fMo1734a3);
            C0535p c0535p2 = new C0535p();
            c0535p2.f2960a = abstractC0000a2;
            c0535p2.f2961b = abstractC0000a;
            c0535p2.f2962c = abstractC0000a3;
            c0535p2.f2963d = abstractC0000a4;
            c0535p2.f2964e = c0515a;
            c0535p2.f2965f = c0515a2;
            c0535p2.f2966g = c0515a4;
            c0535p2.f2967h = c0515a3;
            c0535p2.f2968i = c0525f;
            c0535p2.f2969j = c0525f2;
            c0535p2.f2970k = c0525f3;
            c0535p2.f2971l = c0525f4;
            this.f3877O = z6;
            setShapeAppearanceModel(c0535p2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0966z c0966z = new C0966z(super.onSaveInstanceState());
        if (m2051m()) {
            c0966z.f5513e = getError();
        }
        C0954n c0954n = this.f3892e;
        c0966z.f5514f = c0954n.f5440k != 0 && c0954n.f5438i.f3527f;
        return c0966z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2054p() {
        /*
            r3 = this;
            android.content.res.ColorStateList r0 = r3.f3864C
            if (r0 == 0) goto L5
            goto L26
        L5:
            android.content.Context r0 = r3.getContext()
            r1 = 2130903287(0x7f0300f7, float:1.7413388E38)
            android.util.TypedValue r1 = p121p1.AbstractC1593j.m3767c0(r0, r1)
            if (r1 != 0) goto L13
            goto L25
        L13:
            int r2 = r1.resourceId
            if (r2 == 0) goto L1c
            android.content.res.ColorStateList r0 = p075j2.AbstractC1121d.m2981c(r0, r2)
            goto L26
        L1c:
            int r0 = r1.data
            if (r0 == 0) goto L25
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L26
        L25:
            r0 = 0
        L26:
            android.widget.EditText r1 = r3.f3894f
            if (r1 == 0) goto L51
            android.graphics.drawable.Drawable r1 = androidx.compose.p008ui.platform.AbstractC0193u1.m639i(r1)
            if (r1 != 0) goto L31
            goto L51
        L31:
            android.widget.EditText r1 = r3.f3894f
            android.graphics.drawable.Drawable r1 = androidx.compose.p008ui.platform.AbstractC0193u1.m639i(r1)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r3.m2051m()
            if (r2 != 0) goto L49
            androidx.appcompat.widget.AppCompatTextView r2 = r3.f3916q
            if (r2 == 0) goto L4e
            boolean r2 = r3.f3912o
            if (r2 == 0) goto L4e
        L49:
            android.content.res.ColorStateList r2 = r3.f3866D
            if (r2 == 0) goto L4e
            r0 = r2
        L4e:
            p098m2.AbstractC1428b.m3424h(r1, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m2054p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2055q() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m2055q():boolean");
    }

    /* renamed from: r */
    public final void m2056r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f3894f;
        if (editText == null || this.f3879Q != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = AbstractC1257h1.f6268a;
        Drawable drawableMutate = background.mutate();
        if (m2051m()) {
            drawableMutate.setColorFilter(C1322v.m3249c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f3912o && (appCompatTextView = this.f3916q) != null) {
            drawableMutate.setColorFilter(C1322v.m3249c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f3894f.refreshDrawableState();
        }
    }

    /* renamed from: s */
    public final void m2057s() {
        EditText editText = this.f3894f;
        if (editText == null || this.f3870H == null) {
            return;
        }
        if ((this.f3873K || editText.getBackground() == null) && this.f3879Q != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.f3894f;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(editText2, editTextBoxBackground);
            this.f3873K = true;
        }
    }

    public void setBoxBackgroundColor(int i7) {
        if (this.f3885W != i7) {
            this.f3885W = i7;
            this.f3917q0 = i7;
            this.f3921s0 = i7;
            this.f3923t0 = i7;
            m2041b();
        }
    }

    public void setBoxBackgroundColorResource(int i7) {
        setBoxBackgroundColor(AbstractC1120c.m2976a(getContext(), i7));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f3917q0 = defaultColor;
        this.f3885W = defaultColor;
        this.f3919r0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f3921s0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f3923t0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m2041b();
    }

    public void setBoxBackgroundMode(int i7) {
        if (i7 == this.f3879Q) {
            return;
        }
        this.f3879Q = i7;
        if (this.f3894f != null) {
            m2048i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i7) {
        this.f3880R = i7;
    }

    public void setBoxCornerFamily(int i7) {
        C0533n c0533nM1776g = this.f3876N.m1776g();
        InterfaceC0521d interfaceC0521d = this.f3876N.f2964e;
        c0533nM1776g.f2947a = AbstractC0000a.m41w(i7);
        c0533nM1776g.f2951e = interfaceC0521d;
        InterfaceC0521d interfaceC0521d2 = this.f3876N.f2965f;
        c0533nM1776g.f2948b = AbstractC0000a.m41w(i7);
        c0533nM1776g.f2952f = interfaceC0521d2;
        InterfaceC0521d interfaceC0521d3 = this.f3876N.f2967h;
        c0533nM1776g.f2950d = AbstractC0000a.m41w(i7);
        c0533nM1776g.f2954h = interfaceC0521d3;
        InterfaceC0521d interfaceC0521d4 = this.f3876N.f2966g;
        c0533nM1776g.f2949c = AbstractC0000a.m41w(i7);
        c0533nM1776g.f2953g = interfaceC0521d4;
        this.f3876N = c0533nM1776g.m1768a();
        m2041b();
    }

    public void setBoxCornerRadii(float f7, float f8, float f9, float f10) {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        this.f3877O = zM4091l;
        float f11 = zM4091l ? f8 : f7;
        if (!zM4091l) {
            f7 = f8;
        }
        float f12 = zM4091l ? f10 : f9;
        if (!zM4091l) {
            f9 = f10;
        }
        C0529j c0529j = this.f3870H;
        if (c0529j != null && c0529j.m1754i() == f11) {
            C0529j c0529j2 = this.f3870H;
            if (c0529j2.f2921c.f2902a.f2965f.mo1734a(c0529j2.m1752g()) == f7) {
                C0529j c0529j3 = this.f3870H;
                if (c0529j3.f2921c.f2902a.f2967h.mo1734a(c0529j3.m1752g()) == f12) {
                    C0529j c0529j4 = this.f3870H;
                    if (c0529j4.f2921c.f2902a.f2966g.mo1734a(c0529j4.m1752g()) == f9) {
                        return;
                    }
                }
            }
        }
        C0533n c0533nM1776g = this.f3876N.m1776g();
        c0533nM1776g.f2951e = new C0515a(f11);
        c0533nM1776g.f2952f = new C0515a(f7);
        c0533nM1776g.f2954h = new C0515a(f12);
        c0533nM1776g.f2953g = new C0515a(f9);
        this.f3876N = c0533nM1776g.m1768a();
        m2041b();
    }

    public void setBoxCornerRadiiResources(int i7, int i8, int i9, int i10) {
        setBoxCornerRadii(getContext().getResources().getDimension(i7), getContext().getResources().getDimension(i8), getContext().getResources().getDimension(i10), getContext().getResources().getDimension(i9));
    }

    public void setBoxStrokeColor(int i7) {
        if (this.f3913o0 != i7) {
            this.f3913o0 = i7;
            m2062x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f3909m0 = colorStateList.getDefaultColor();
            this.f3925u0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f3911n0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f3913o0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f3913o0 != colorStateList.getDefaultColor()) {
            this.f3913o0 = colorStateList.getDefaultColor();
        }
        m2062x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f3915p0 != colorStateList) {
            this.f3915p0 = colorStateList;
            m2062x();
        }
    }

    public void setBoxStrokeWidth(int i7) {
        this.f3882T = i7;
        m2062x();
    }

    public void setBoxStrokeWidthFocused(int i7) {
        this.f3883U = i7;
        m2062x();
    }

    public void setBoxStrokeWidthFocusedResource(int i7) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i7));
    }

    public void setBoxStrokeWidthResource(int i7) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public void setCounterEnabled(boolean z6) {
        if (this.f3908m != z6) {
            C0958r c0958r = this.f3906l;
            if (z6) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f3916q = appCompatTextView;
                appCompatTextView.setId(com.sekolah.cbt.R.id.textinput_counter);
                Typeface typeface = this.f3891d0;
                if (typeface != null) {
                    this.f3916q.setTypeface(typeface);
                }
                this.f3916q.setMaxLines(1);
                c0958r.m2680a(this.f3916q, 2);
                AbstractC1905m.m4331h((ViewGroup.MarginLayoutParams) this.f3916q.getLayoutParams(), getResources().getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_textinput_counter_margin_start));
                m2053o();
                if (this.f3916q != null) {
                    EditText editText = this.f3894f;
                    m2052n(editText != null ? editText.getText() : null);
                }
            } else {
                c0958r.m2686g(this.f3916q, 2);
                this.f3916q = null;
            }
            this.f3908m = z6;
        }
    }

    public void setCounterMaxLength(int i7) {
        if (this.f3910n != i7) {
            if (i7 > 0) {
                this.f3910n = i7;
            } else {
                this.f3910n = -1;
            }
            if (!this.f3908m || this.f3916q == null) {
                return;
            }
            EditText editText = this.f3894f;
            m2052n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i7) {
        if (this.f3918r != i7) {
            this.f3918r = i7;
            m2053o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f3862B != colorStateList) {
            this.f3862B = colorStateList;
            m2053o();
        }
    }

    public void setCounterTextAppearance(int i7) {
        if (this.f3920s != i7) {
            this.f3920s = i7;
            m2053o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f3860A != colorStateList) {
            this.f3860A = colorStateList;
            m2053o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f3864C != colorStateList) {
            this.f3864C = colorStateList;
            m2054p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f3866D != colorStateList) {
            this.f3866D = colorStateList;
            if (m2051m() || (this.f3916q != null && this.f3912o)) {
                m2054p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f3905k0 = colorStateList;
        this.f3907l0 = colorStateList;
        if (this.f3894f != null) {
            m2059u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        m2039k(this, z6);
        super.setEnabled(z6);
    }

    public void setEndIconActivated(boolean z6) {
        this.f3892e.f5438i.setActivated(z6);
    }

    public void setEndIconCheckable(boolean z6) {
        this.f3892e.f5438i.setCheckable(z6);
    }

    public void setEndIconContentDescription(int i7) {
        C0954n c0954n = this.f3892e;
        CharSequence text = i7 != 0 ? c0954n.getResources().getText(i7) : null;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i7) {
        C0954n c0954n = this.f3892e;
        Drawable drawableM2463H = i7 != 0 ? AbstractC0836a.m2463H(c0954n.getContext(), i7) : null;
        TextInputLayout textInputLayout = c0954n.f5432c;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        checkableImageButton.setImageDrawable(drawableM2463H);
        if (drawableM2463H != null) {
            AbstractC0836a.m2492h(textInputLayout, checkableImageButton, c0954n.f5442m, c0954n.f5443n);
            AbstractC0836a.m2476W(textInputLayout, checkableImageButton, c0954n.f5442m);
        }
    }

    public void setEndIconMinSize(int i7) {
        C0954n c0954n = this.f3892e;
        if (i7 < 0) {
            c0954n.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i7 != c0954n.f5444o) {
            c0954n.f5444o = i7;
            CheckableImageButton checkableImageButton = c0954n.f5438i;
            checkableImageButton.setMinimumWidth(i7);
            checkableImageButton.setMinimumHeight(i7);
            CheckableImageButton checkableImageButton2 = c0954n.f5434e;
            checkableImageButton2.setMinimumWidth(i7);
            checkableImageButton2.setMinimumHeight(i7);
        }
    }

    public void setEndIconMode(int i7) {
        this.f3892e.m2669g(i7);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        C0954n c0954n = this.f3892e;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        View.OnLongClickListener onLongClickListener = c0954n.f5446q;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0954n c0954n = this.f3892e;
        c0954n.f5446q = onLongClickListener;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        C0954n c0954n = this.f3892e;
        c0954n.f5445p = scaleType;
        c0954n.f5438i.setScaleType(scaleType);
        c0954n.f5434e.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        C0954n c0954n = this.f3892e;
        if (c0954n.f5442m != colorStateList) {
            c0954n.f5442m = colorStateList;
            AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5438i, colorStateList, c0954n.f5443n);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        C0954n c0954n = this.f3892e;
        if (c0954n.f5443n != mode) {
            c0954n.f5443n = mode;
            AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5438i, c0954n.f5442m, mode);
        }
    }

    public void setEndIconVisible(boolean z6) {
        this.f3892e.m2670h(z6);
    }

    public void setError(CharSequence charSequence) {
        C0958r c0958r = this.f3906l;
        if (!c0958r.f5482q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c0958r.m2685f();
            return;
        }
        c0958r.m2682c();
        c0958r.f5481p = charSequence;
        c0958r.f5483r.setText(charSequence);
        int i7 = c0958r.f5479n;
        if (i7 != 1) {
            c0958r.f5480o = 1;
        }
        c0958r.m2688i(i7, c0958r.f5480o, c0958r.m2687h(c0958r.f5483r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i7) {
        C0958r c0958r = this.f3906l;
        c0958r.f5485t = i7;
        AppCompatTextView appCompatTextView = c0958r.f5483r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1900k0.m4319f(appCompatTextView, i7);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        C0958r c0958r = this.f3906l;
        c0958r.f5484s = charSequence;
        AppCompatTextView appCompatTextView = c0958r.f5483r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z6) {
        C0958r c0958r = this.f3906l;
        TextInputLayout textInputLayout = c0958r.f5473h;
        if (c0958r.f5482q == z6) {
            return;
        }
        c0958r.m2682c();
        if (z6) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(c0958r.f5472g);
            c0958r.f5483r = appCompatTextView;
            appCompatTextView.setId(com.sekolah.cbt.R.id.textinput_error);
            c0958r.f5483r.setTextAlignment(5);
            Typeface typeface = c0958r.f5465B;
            if (typeface != null) {
                c0958r.f5483r.setTypeface(typeface);
            }
            int i7 = c0958r.f5486u;
            c0958r.f5486u = i7;
            AppCompatTextView appCompatTextView2 = c0958r.f5483r;
            if (appCompatTextView2 != null) {
                c0958r.f5473h.m2050l(appCompatTextView2, i7);
            }
            ColorStateList colorStateList = c0958r.f5487v;
            c0958r.f5487v = colorStateList;
            AppCompatTextView appCompatTextView3 = c0958r.f5483r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = c0958r.f5484s;
            c0958r.f5484s = charSequence;
            AppCompatTextView appCompatTextView4 = c0958r.f5483r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i8 = c0958r.f5485t;
            c0958r.f5485t = i8;
            AppCompatTextView appCompatTextView5 = c0958r.f5483r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1900k0.m4319f(appCompatTextView5, i8);
            }
            c0958r.f5483r.setVisibility(4);
            c0958r.m2680a(c0958r.f5483r, 0);
        } else {
            c0958r.m2685f();
            c0958r.m2686g(c0958r.f5483r, 0);
            c0958r.f5483r = null;
            textInputLayout.m2056r();
            textInputLayout.m2062x();
        }
        c0958r.f5482q = z6;
    }

    public void setErrorIconDrawable(int i7) {
        C0954n c0954n = this.f3892e;
        c0954n.m2671i(i7 != 0 ? AbstractC0836a.m2463H(c0954n.getContext(), i7) : null);
        AbstractC0836a.m2476W(c0954n.f5432c, c0954n.f5434e, c0954n.f5435f);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        C0954n c0954n = this.f3892e;
        CheckableImageButton checkableImageButton = c0954n.f5434e;
        View.OnLongClickListener onLongClickListener = c0954n.f5437h;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0954n c0954n = this.f3892e;
        c0954n.f5437h = onLongClickListener;
        CheckableImageButton checkableImageButton = c0954n.f5434e;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        C0954n c0954n = this.f3892e;
        if (c0954n.f5435f != colorStateList) {
            c0954n.f5435f = colorStateList;
            AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5434e, colorStateList, c0954n.f5436g);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        C0954n c0954n = this.f3892e;
        if (c0954n.f5436g != mode) {
            c0954n.f5436g = mode;
            AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5434e, c0954n.f5435f, mode);
        }
    }

    public void setErrorTextAppearance(int i7) {
        C0958r c0958r = this.f3906l;
        c0958r.f5486u = i7;
        AppCompatTextView appCompatTextView = c0958r.f5483r;
        if (appCompatTextView != null) {
            c0958r.f5473h.m2050l(appCompatTextView, i7);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        C0958r c0958r = this.f3906l;
        c0958r.f5487v = colorStateList;
        AppCompatTextView appCompatTextView = c0958r.f5483r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z6) {
        if (this.f3931x0 != z6) {
            this.f3931x0 = z6;
            m2059u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C0958r c0958r = this.f3906l;
        if (zIsEmpty) {
            if (c0958r.f5489x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!c0958r.f5489x) {
            setHelperTextEnabled(true);
        }
        c0958r.m2682c();
        c0958r.f5488w = charSequence;
        c0958r.f5490y.setText(charSequence);
        int i7 = c0958r.f5479n;
        if (i7 != 2) {
            c0958r.f5480o = 2;
        }
        c0958r.m2688i(i7, c0958r.f5480o, c0958r.m2687h(c0958r.f5490y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        C0958r c0958r = this.f3906l;
        c0958r.f5464A = colorStateList;
        AppCompatTextView appCompatTextView = c0958r.f5490y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z6) {
        C0958r c0958r = this.f3906l;
        TextInputLayout textInputLayout = c0958r.f5473h;
        if (c0958r.f5489x == z6) {
            return;
        }
        c0958r.m2682c();
        if (z6) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(c0958r.f5472g);
            c0958r.f5490y = appCompatTextView;
            appCompatTextView.setId(com.sekolah.cbt.R.id.textinput_helper_text);
            c0958r.f5490y.setTextAlignment(5);
            Typeface typeface = c0958r.f5465B;
            if (typeface != null) {
                c0958r.f5490y.setTypeface(typeface);
            }
            c0958r.f5490y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = c0958r.f5490y;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1900k0.m4319f(appCompatTextView2, 1);
            int i7 = c0958r.f5491z;
            c0958r.f5491z = i7;
            AppCompatTextView appCompatTextView3 = c0958r.f5490y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i7);
            }
            ColorStateList colorStateList = c0958r.f5464A;
            c0958r.f5464A = colorStateList;
            AppCompatTextView appCompatTextView4 = c0958r.f5490y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            c0958r.m2680a(c0958r.f5490y, 1);
            c0958r.f5490y.setAccessibilityDelegate(new C0957q(c0958r));
        } else {
            c0958r.m2682c();
            int i8 = c0958r.f5479n;
            if (i8 == 2) {
                c0958r.f5480o = 0;
            }
            c0958r.m2688i(i8, c0958r.f5480o, c0958r.m2687h(c0958r.f5490y, HttpUrl.FRAGMENT_ENCODE_SET));
            c0958r.m2686g(c0958r.f5490y, 1);
            c0958r.f5490y = null;
            textInputLayout.m2056r();
            textInputLayout.m2062x();
        }
        c0958r.f5489x = z6;
    }

    public void setHelperTextTextAppearance(int i7) {
        C0958r c0958r = this.f3906l;
        c0958r.f5491z = i7;
        AppCompatTextView appCompatTextView = c0958r.f5490y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i7);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f3867E) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z6) {
        this.f3933y0 = z6;
    }

    public void setHintEnabled(boolean z6) {
        if (z6 != this.f3867E) {
            this.f3867E = z6;
            if (z6) {
                CharSequence hint = this.f3894f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f3868F)) {
                        setHint(hint);
                    }
                    this.f3894f.setHint((CharSequence) null);
                }
                this.f3869G = true;
            } else {
                this.f3869G = false;
                if (!TextUtils.isEmpty(this.f3868F) && TextUtils.isEmpty(this.f3894f.getHint())) {
                    this.f3894f.setHint(this.f3868F);
                }
                setHintInternal(null);
            }
            if (this.f3894f != null) {
                m2058t();
            }
        }
    }

    public void setHintTextAppearance(int i7) {
        C1766d c1766d = this.f3929w0;
        c1766d.m4070k(i7);
        this.f3907l0 = c1766d.f7603o;
        if (this.f3894f != null) {
            m2059u(false, false);
            m2058t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f3907l0 != colorStateList) {
            if (this.f3905k0 == null) {
                C1766d c1766d = this.f3929w0;
                if (c1766d.f7603o != colorStateList) {
                    c1766d.f7603o = colorStateList;
                    c1766d.m4068i(false);
                }
            }
            this.f3907l0 = colorStateList;
            if (this.f3894f != null) {
                m2059u(false, false);
            }
        }
    }

    public void setLengthCounter(InterfaceC0965y interfaceC0965y) {
        this.f3914p = interfaceC0965y;
    }

    public void setMaxEms(int i7) {
        this.f3900i = i7;
        EditText editText = this.f3894f;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxEms(i7);
    }

    public void setMaxWidth(int i7) {
        this.f3904k = i7;
        EditText editText = this.f3894f;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxWidth(i7);
    }

    public void setMaxWidthResource(int i7) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    public void setMinEms(int i7) {
        this.f3898h = i7;
        EditText editText = this.f3894f;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinEms(i7);
    }

    public void setMinWidth(int i7) {
        this.f3902j = i7;
        EditText editText = this.f3894f;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinWidth(i7);
    }

    public void setMinWidthResource(int i7) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i7) {
        C0954n c0954n = this.f3892e;
        c0954n.f5438i.setContentDescription(i7 != 0 ? c0954n.getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i7) {
        C0954n c0954n = this.f3892e;
        c0954n.f5438i.setImageDrawable(i7 != 0 ? AbstractC0836a.m2463H(c0954n.getContext(), i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z6) {
        C0954n c0954n = this.f3892e;
        if (z6 && c0954n.f5440k != 1) {
            c0954n.m2669g(1);
        } else if (z6) {
            c0954n.getClass();
        } else {
            c0954n.m2669g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        C0954n c0954n = this.f3892e;
        c0954n.f5442m = colorStateList;
        AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5438i, colorStateList, c0954n.f5443n);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        C0954n c0954n = this.f3892e;
        c0954n.f5443n = mode;
        AbstractC0836a.m2492h(c0954n.f5432c, c0954n.f5438i, c0954n.f5442m, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f3926v == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f3926v = appCompatTextView;
            appCompatTextView.setId(com.sekolah.cbt.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f3926v;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4288s(appCompatTextView2, 2);
            C1711g c1711gM2043d = m2043d();
            this.f3932y = c1711gM2043d;
            c1711gM2043d.f7363d = 67L;
            this.f3934z = m2043d();
            setPlaceholderTextAppearance(this.f3930x);
            setPlaceholderTextColor(this.f3928w);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f3924u) {
                setPlaceholderTextEnabled(true);
            }
            this.f3922t = charSequence;
        }
        EditText editText = this.f3894f;
        m2060v(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i7) {
        this.f3930x = i7;
        AppCompatTextView appCompatTextView = this.f3926v;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i7);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f3928w != colorStateList) {
            this.f3928w = colorStateList;
            AppCompatTextView appCompatTextView = this.f3926v;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        C0962v c0962v = this.f3890d;
        c0962v.getClass();
        c0962v.f5502e = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c0962v.f5501d.setText(charSequence);
        c0962v.m2694e();
    }

    public void setPrefixTextAppearance(int i7) {
        this.f3890d.f5501d.setTextAppearance(i7);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f3890d.f5501d.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(C0535p c0535p) {
        C0529j c0529j = this.f3870H;
        if (c0529j == null || c0529j.f2921c.f2902a == c0535p) {
            return;
        }
        this.f3876N = c0535p;
        m2041b();
    }

    public void setStartIconCheckable(boolean z6) {
        this.f3890d.f5503f.setCheckable(z6);
    }

    public void setStartIconContentDescription(int i7) {
        setStartIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setStartIconDrawable(int i7) {
        setStartIconDrawable(i7 != 0 ? AbstractC0836a.m2463H(getContext(), i7) : null);
    }

    public void setStartIconMinSize(int i7) {
        C0962v c0962v = this.f3890d;
        if (i7 < 0) {
            c0962v.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i7 != c0962v.f5506i) {
            c0962v.f5506i = i7;
            CheckableImageButton checkableImageButton = c0962v.f5503f;
            checkableImageButton.setMinimumWidth(i7);
            checkableImageButton.setMinimumHeight(i7);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        C0962v c0962v = this.f3890d;
        CheckableImageButton checkableImageButton = c0962v.f5503f;
        View.OnLongClickListener onLongClickListener = c0962v.f5508k;
        checkableImageButton.setOnClickListener(onClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        C0962v c0962v = this.f3890d;
        c0962v.f5508k = onLongClickListener;
        CheckableImageButton checkableImageButton = c0962v.f5503f;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        AbstractC0836a.m2477Z(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        C0962v c0962v = this.f3890d;
        c0962v.f5507j = scaleType;
        c0962v.f5503f.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        C0962v c0962v = this.f3890d;
        if (c0962v.f5504g != colorStateList) {
            c0962v.f5504g = colorStateList;
            AbstractC0836a.m2492h(c0962v.f5500c, c0962v.f5503f, colorStateList, c0962v.f5505h);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        C0962v c0962v = this.f3890d;
        if (c0962v.f5505h != mode) {
            c0962v.f5505h = mode;
            AbstractC0836a.m2492h(c0962v.f5500c, c0962v.f5503f, c0962v.f5504g, mode);
        }
    }

    public void setStartIconVisible(boolean z6) {
        this.f3890d.m2692c(z6);
    }

    public void setSuffixText(CharSequence charSequence) {
        C0954n c0954n = this.f3892e;
        c0954n.getClass();
        c0954n.f5447r = TextUtils.isEmpty(charSequence) ? null : charSequence;
        c0954n.f5448s.setText(charSequence);
        c0954n.m2676n();
    }

    public void setSuffixTextAppearance(int i7) {
        this.f3892e.f5448s.setTextAppearance(i7);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f3892e.f5448s.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C0964x c0964x) {
        EditText editText = this.f3894f;
        if (editText != null) {
            AbstractC1945z0.m4474p(editText, c0964x);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f3891d0) {
            this.f3891d0 = typeface;
            C1766d c1766d = this.f3929w0;
            boolean zM4072m = c1766d.m4072m(typeface);
            boolean zM4074o = c1766d.m4074o(typeface);
            if (zM4072m || zM4074o) {
                c1766d.m4068i(false);
            }
            C0958r c0958r = this.f3906l;
            if (typeface != c0958r.f5465B) {
                c0958r.f5465B = typeface;
                AppCompatTextView appCompatTextView = c0958r.f5483r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = c0958r.f5490y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f3916q;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    /* renamed from: t */
    public final void m2058t() {
        if (this.f3879Q != 1) {
            FrameLayout frameLayout = this.f3888c;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iM2042c = m2042c();
            if (iM2042c != layoutParams.topMargin) {
                layoutParams.topMargin = iM2042c;
                frameLayout.requestLayout();
            }
        }
    }

    /* renamed from: u */
    public final void m2059u(boolean z6, boolean z7) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f3894f;
        boolean z8 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f3894f;
        boolean z9 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f3905k0;
        C1766d c1766d = this.f3929w0;
        if (colorStateList2 != null) {
            c1766d.m4069j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f3905k0;
            c1766d.m4069j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f3925u0) : this.f3925u0));
        } else if (m2051m()) {
            AppCompatTextView appCompatTextView2 = this.f3906l.f5483r;
            c1766d.m4069j(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f3912o && (appCompatTextView = this.f3916q) != null) {
            c1766d.m4069j(appCompatTextView.getTextColors());
        } else if (z9 && (colorStateList = this.f3907l0) != null && c1766d.f7603o != colorStateList) {
            c1766d.f7603o = colorStateList;
            c1766d.m4068i(false);
        }
        C0954n c0954n = this.f3892e;
        C0962v c0962v = this.f3890d;
        if (z8 || !this.f3931x0 || (isEnabled() && z9)) {
            if (z7 || this.f3927v0) {
                ValueAnimator valueAnimator = this.f3935z0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f3935z0.cancel();
                }
                if (z6 && this.f3933y0) {
                    m2040a(1.0f);
                } else {
                    c1766d.m4075p(1.0f);
                }
                this.f3927v0 = false;
                if (m2044e()) {
                    m2049j();
                }
                EditText editText3 = this.f3894f;
                m2060v(editText3 != null ? editText3.getText() : null);
                c0962v.f5509l = false;
                c0962v.m2694e();
                c0954n.f5449t = false;
                c0954n.m2676n();
                return;
            }
            return;
        }
        if (z7 || !this.f3927v0) {
            ValueAnimator valueAnimator2 = this.f3935z0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f3935z0.cancel();
            }
            if (z6 && this.f3933y0) {
                m2040a(0.0f);
            } else {
                c1766d.m4075p(0.0f);
            }
            if (m2044e() && !((C0947g) this.f3870H).f5410A.f5408s.isEmpty() && m2044e()) {
                ((C0947g) this.f3870H).m2652w(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f3927v0 = true;
            AppCompatTextView appCompatTextView3 = this.f3926v;
            if (appCompatTextView3 != null && this.f3924u) {
                appCompatTextView3.setText((CharSequence) null);
                AbstractC1718n.m4015a(this.f3888c, this.f3934z);
                this.f3926v.setVisibility(4);
            }
            c0962v.f5509l = true;
            c0962v.m2694e();
            c0954n.f5449t = true;
            c0954n.m2676n();
        }
    }

    /* renamed from: v */
    public final void m2060v(Editable editable) {
        ((C0127e2) this.f3914p).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f3888c;
        if (length != 0 || this.f3927v0) {
            AppCompatTextView appCompatTextView = this.f3926v;
            if (appCompatTextView == null || !this.f3924u) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            AbstractC1718n.m4015a(frameLayout, this.f3934z);
            this.f3926v.setVisibility(4);
            return;
        }
        if (this.f3926v == null || !this.f3924u || TextUtils.isEmpty(this.f3922t)) {
            return;
        }
        this.f3926v.setText(this.f3922t);
        AbstractC1718n.m4015a(frameLayout, this.f3932y);
        this.f3926v.setVisibility(0);
        this.f3926v.bringToFront();
        announceForAccessibility(this.f3922t);
    }

    /* renamed from: w */
    public final void m2061w(boolean z6, boolean z7) {
        int defaultColor = this.f3915p0.getDefaultColor();
        int colorForState = this.f3915p0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f3915p0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z6) {
            this.f3884V = colorForState2;
        } else if (z7) {
            this.f3884V = colorForState;
        } else {
            this.f3884V = defaultColor;
        }
    }

    /* renamed from: x */
    public final void m2062x() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.f3870H == null || this.f3879Q == 0) {
            return;
        }
        boolean z6 = false;
        boolean z7 = isFocused() || ((editText2 = this.f3894f) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f3894f) != null && editText.isHovered())) {
            z6 = true;
        }
        if (!isEnabled()) {
            this.f3884V = this.f3925u0;
        } else if (m2051m()) {
            if (this.f3915p0 != null) {
                m2061w(z7, z6);
            } else {
                this.f3884V = getErrorCurrentTextColors();
            }
        } else if (!this.f3912o || (appCompatTextView = this.f3916q) == null) {
            if (z7) {
                this.f3884V = this.f3913o0;
            } else if (z6) {
                this.f3884V = this.f3911n0;
            } else {
                this.f3884V = this.f3909m0;
            }
        } else if (this.f3915p0 != null) {
            m2061w(z7, z6);
        } else {
            this.f3884V = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m2054p();
        }
        C0954n c0954n = this.f3892e;
        TextInputLayout textInputLayout = c0954n.f5432c;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        TextInputLayout textInputLayout2 = c0954n.f5432c;
        c0954n.m2674l();
        AbstractC0836a.m2476W(textInputLayout2, c0954n.f5434e, c0954n.f5435f);
        AbstractC0836a.m2476W(textInputLayout2, checkableImageButton, c0954n.f5442m);
        if (c0954n.m2664b() instanceof C0950j) {
            if (!textInputLayout.m2051m() || checkableImageButton.getDrawable() == null) {
                AbstractC0836a.m2492h(textInputLayout, checkableImageButton, c0954n.f5442m, c0954n.f5443n);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                AbstractC1428b.m3423g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        C0962v c0962v = this.f3890d;
        AbstractC0836a.m2476W(c0962v.f5500c, c0962v.f5503f, c0962v.f5504g);
        if (this.f3879Q == 2) {
            int i7 = this.f3881S;
            if (z7 && isEnabled()) {
                this.f3881S = this.f3883U;
            } else {
                this.f3881S = this.f3882T;
            }
            if (this.f3881S != i7 && m2044e() && !this.f3927v0) {
                if (m2044e()) {
                    ((C0947g) this.f3870H).m2652w(0.0f, 0.0f, 0.0f, 0.0f);
                }
                m2049j();
            }
        }
        if (this.f3879Q == 1) {
            if (!isEnabled()) {
                this.f3885W = this.f3919r0;
            } else if (z6 && !z7) {
                this.f3885W = this.f3923t0;
            } else if (z7) {
                this.f3885W = this.f3921s0;
            } else {
                this.f3885W = this.f3917q0;
            }
        }
        m2041b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.textInputStyle);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f3890d.f5503f;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f3890d.m2691b(drawable);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_Design_TextInputLayout), attributeSet, i7);
        this.f3898h = -1;
        this.f3900i = -1;
        this.f3902j = -1;
        this.f3904k = -1;
        this.f3906l = new C0958r(this);
        this.f3914p = new C0127e2(2);
        this.f3886a0 = new Rect();
        this.f3887b0 = new Rect();
        this.f3889c0 = new RectF();
        this.f3897g0 = new LinkedHashSet();
        C1766d c1766d = new C1766d(this);
        this.f3929w0 = c1766d;
        this.f3865C0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f3888c = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = AbstractC2156a.f8730a;
        c1766d.f7571W = linearInterpolator;
        c1766d.m4068i(false);
        c1766d.f7570V = linearInterpolator;
        c1766d.m4068i(false);
        c1766d.m4071l(8388659);
        C0241u c0241uM4093n = AbstractC1769e0.m4093n(context2, attributeSet, AbstractC2085a.f8270g0, i7, com.sekolah.cbt.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        C0962v c0962v = new C0962v(this, c0241uM4093n);
        this.f3890d = c0962v;
        TypedArray typedArray = (TypedArray) c0241uM4093n.f1450e;
        this.f3867E = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.f3933y0 = typedArray.getBoolean(47, true);
        this.f3931x0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.f3876N = C0535p.m1773d(context2, attributeSet, i7, com.sekolah.cbt.R.style.Widget_Design_TextInputLayout).m1768a();
        this.f3878P = context2.getResources().getDimensionPixelOffset(com.sekolah.cbt.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f3880R = typedArray.getDimensionPixelOffset(9, 0);
        this.f3882T = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f3883U = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f3881S = this.f3882T;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        C0533n c0533nM1776g = this.f3876N.m1776g();
        if (dimension >= 0.0f) {
            c0533nM1776g.f2951e = new C0515a(dimension);
        }
        if (dimension2 >= 0.0f) {
            c0533nM1776g.f2952f = new C0515a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            c0533nM1776g.f2953g = new C0515a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            c0533nM1776g.f2954h = new C0515a(dimension4);
        }
        this.f3876N = c0533nM1776g.m1768a();
        ColorStateList colorStateListM3793w = AbstractC1593j.m3793w(context2, c0241uM4093n, 7);
        if (colorStateListM3793w != null) {
            int defaultColor = colorStateListM3793w.getDefaultColor();
            this.f3917q0 = defaultColor;
            this.f3885W = defaultColor;
            if (colorStateListM3793w.isStateful()) {
                this.f3919r0 = colorStateListM3793w.getColorForState(new int[]{-16842910}, -1);
                this.f3921s0 = colorStateListM3793w.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f3923t0 = colorStateListM3793w.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f3921s0 = this.f3917q0;
                ColorStateList colorStateListM2981c = AbstractC1121d.m2981c(context2, com.sekolah.cbt.R.color.mtrl_filled_background_color);
                this.f3919r0 = colorStateListM2981c.getColorForState(new int[]{-16842910}, -1);
                this.f3923t0 = colorStateListM2981c.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f3885W = 0;
            this.f3917q0 = 0;
            this.f3919r0 = 0;
            this.f3921s0 = 0;
            this.f3923t0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListM888z = c0241uM4093n.m888z(1);
            this.f3907l0 = colorStateListM888z;
            this.f3905k0 = colorStateListM888z;
        }
        ColorStateList colorStateListM3793w2 = AbstractC1593j.m3793w(context2, c0241uM4093n, 14);
        this.f3913o0 = typedArray.getColor(14, 0);
        this.f3909m0 = AbstractC1120c.m2976a(context2, com.sekolah.cbt.R.color.mtrl_textinput_default_box_stroke_color);
        this.f3925u0 = AbstractC1120c.m2976a(context2, com.sekolah.cbt.R.color.mtrl_textinput_disabled_color);
        this.f3911n0 = AbstractC1120c.m2976a(context2, com.sekolah.cbt.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM3793w2 != null) {
            setBoxStrokeColorStateList(colorStateListM3793w2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(AbstractC1593j.m3793w(context2, c0241uM4093n, 15));
        }
        if (typedArray.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(49, 0));
        }
        this.f3864C = c0241uM4093n.m888z(24);
        this.f3866D = c0241uM4093n.m888z(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i8 = typedArray.getInt(34, 1);
        boolean z6 = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z7 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(57, 0);
        CharSequence text3 = typedArray.getText(56);
        boolean z8 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f3920s = typedArray.getResourceId(22, 0);
        this.f3918r = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i8);
        setCounterOverflowTextAppearance(this.f3918r);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f3920s);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(c0241uM4093n.m888z(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(c0241uM4093n.m888z(46));
        }
        if (typedArray.hasValue(50)) {
            setHintTextColor(c0241uM4093n.m888z(50));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(c0241uM4093n.m888z(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(c0241uM4093n.m888z(21));
        }
        if (typedArray.hasValue(58)) {
            setPlaceholderTextColor(c0241uM4093n.m888z(58));
        }
        C0954n c0954n = new C0954n(this, c0241uM4093n);
        this.f3892e = c0954n;
        boolean z9 = typedArray.getBoolean(0, true);
        c0241uM4093n.m863S();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && i9 >= 26) {
            AbstractC1918q0.m4405m(this, 1);
        }
        frameLayout.addView(c0962v);
        frameLayout.addView(c0954n);
        addView(frameLayout);
        setEnabled(z9);
        setHelperTextEnabled(z7);
        setErrorEnabled(z6);
        setCounterEnabled(z8);
        setHelperText(text2);
    }

    public void setHint(int i7) {
        setHint(i7 != 0 ? getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f3892e.f5438i.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f3892e.f5438i.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f3892e.m2671i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f3892e.f5438i;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        C0954n c0954n = this.f3892e;
        TextInputLayout textInputLayout = c0954n.f5432c;
        CheckableImageButton checkableImageButton = c0954n.f5438i;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC0836a.m2492h(textInputLayout, checkableImageButton, c0954n.f5442m, c0954n.f5443n);
            AbstractC0836a.m2476W(textInputLayout, checkableImageButton, c0954n.f5442m);
        }
    }
}
