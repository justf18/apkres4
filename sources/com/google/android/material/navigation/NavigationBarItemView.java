package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.emoji2.text.RunnableC0230j;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p075j2.AbstractC1119b;
import p078j5.ViewOnLayoutChangeListenerC1133a;
import p080k.C1159o;
import p080k.InterfaceC1140a0;
import p091l3.C1372i;
import p098m2.AbstractC1428b;
import p151t2.AbstractC1861a0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1915p0;
import p151t2.AbstractC1945z0;
import p158u2.AbstractC1989i;
import p158u2.C1988h;
import p158u2.C1993m;
import p160u4.C2009c;
import p178x3.AbstractC2156a;
import p185y4.AbstractC2207a;
import p191z3.C2304a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements InterfaceC1140a0 {

    /* renamed from: I */
    public static final int[] f3577I = {R.attr.state_checked};

    /* renamed from: J */
    public static final C1372i f3578J = new C1372i(12);

    /* renamed from: K */
    public static final C2009c f3579K = new C2009c(12);

    /* renamed from: A */
    public C1372i f3580A;

    /* renamed from: B */
    public float f3581B;

    /* renamed from: C */
    public boolean f3582C;

    /* renamed from: D */
    public int f3583D;

    /* renamed from: E */
    public int f3584E;

    /* renamed from: F */
    public boolean f3585F;

    /* renamed from: G */
    public int f3586G;

    /* renamed from: H */
    public C2304a f3587H;

    /* renamed from: c */
    public boolean f3588c;

    /* renamed from: d */
    public ColorStateList f3589d;

    /* renamed from: e */
    public Drawable f3590e;

    /* renamed from: f */
    public int f3591f;

    /* renamed from: g */
    public int f3592g;

    /* renamed from: h */
    public int f3593h;

    /* renamed from: i */
    public float f3594i;

    /* renamed from: j */
    public float f3595j;

    /* renamed from: k */
    public float f3596k;

    /* renamed from: l */
    public int f3597l;

    /* renamed from: m */
    public boolean f3598m;

    /* renamed from: n */
    public final FrameLayout f3599n;

    /* renamed from: o */
    public final View f3600o;

    /* renamed from: p */
    public final ImageView f3601p;

    /* renamed from: q */
    public final ViewGroup f3602q;

    /* renamed from: r */
    public final TextView f3603r;

    /* renamed from: s */
    public final TextView f3604s;

    /* renamed from: t */
    public int f3605t;

    /* renamed from: u */
    public int f3606u;

    /* renamed from: v */
    public C1159o f3607v;

    /* renamed from: w */
    public ColorStateList f3608w;

    /* renamed from: x */
    public Drawable f3609x;

    /* renamed from: y */
    public Drawable f3610y;

    /* renamed from: z */
    public ValueAnimator f3611z;

    public NavigationBarItemView(Context context) {
        super(context);
        this.f3588c = false;
        this.f3605t = -1;
        this.f3606u = 0;
        this.f3580A = f3578J;
        this.f3581B = 0.0f;
        this.f3582C = false;
        this.f3583D = 0;
        this.f3584E = 0;
        this.f3585F = false;
        this.f3586G = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f3599n = (FrameLayout) findViewById(com.sekolah.cbt.R.id.navigation_bar_item_icon_container);
        this.f3600o = findViewById(com.sekolah.cbt.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.sekolah.cbt.R.id.navigation_bar_item_icon_view);
        this.f3601p = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.sekolah.cbt.R.id.navigation_bar_item_labels_group);
        this.f3602q = viewGroup;
        TextView textView = (TextView) findViewById(com.sekolah.cbt.R.id.navigation_bar_item_small_label_view);
        this.f3603r = textView;
        TextView textView2 = (TextView) findViewById(com.sekolah.cbt.R.id.navigation_bar_item_large_label_view);
        this.f3604s = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f3591f = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f3592g = viewGroup.getPaddingBottom();
        this.f3593h = getResources().getDimensionPixelSize(com.sekolah.cbt.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(textView, 2);
        AbstractC1889h0.m4288s(textView2, 2);
        setFocusable(true);
        m1983a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1133a(2, this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1979f(android.widget.TextView r4, int r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4.setTextAppearance(r5)
            android.content.Context r0 = r4.getContext()
            r1 = 0
            if (r5 != 0) goto Lb
            goto L1f
        Lb:
            int[] r2 = p173w3.AbstractC2085a.f8266e0
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            boolean r3 = r5.getValue(r1, r2)
            r5.recycle()
            if (r3 != 0) goto L21
        L1f:
            r5 = r1
            goto L4c
        L21:
            int r5 = r2.getComplexUnit()
            r3 = 2
            if (r5 != r3) goto L3e
            int r5 = r2.data
            float r5 = android.util.TypedValue.complexToFloat(r5)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            goto L4c
        L3e:
            int r5 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r5 = android.util.TypedValue.complexToDimensionPixelSize(r5, r0)
        L4c:
            if (r5 == 0) goto L52
            float r5 = (float) r5
            r4.setTextSize(r1, r5)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationBarItemView.m1979f(android.widget.TextView, int):void");
    }

    /* renamed from: g */
    public static void m1980g(View view, float f7, float f8, int i7) {
        view.setScaleX(f7);
        view.setScaleY(f8);
        view.setVisibility(i7);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f3599n;
        return frameLayout != null ? frameLayout : this.f3601p;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i7 = 0;
        for (int i8 = 0; i8 < iIndexOfChild; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i7++;
            }
        }
        return i7;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        C2304a c2304a = this.f3587H;
        int minimumWidth = c2304a == null ? 0 : c2304a.getMinimumWidth() - this.f3587H.f9378g.f9418b.f9415y.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f3601p.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    /* renamed from: h */
    public static void m1981h(View view, int i7, int i8) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i7;
        layoutParams.bottomMargin = i7;
        layoutParams.gravity = i8;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: j */
    public static void m1982j(int i7, View view) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i7);
    }

    /* renamed from: a */
    public final void m1983a(float f7, float f8) {
        this.f3594i = f7 - f8;
        this.f3595j = (f8 * 1.0f) / f7;
        this.f3596k = (f7 * 1.0f) / f8;
    }

    @Override // p080k.InterfaceC1140a0
    /* renamed from: b */
    public final void mo183b(C1159o c1159o) {
        this.f3607v = c1159o;
        setCheckable(c1159o.isCheckable());
        setChecked(c1159o.isChecked());
        setEnabled(c1159o.isEnabled());
        setIcon(c1159o.getIcon());
        setTitle(c1159o.f6032e);
        setId(c1159o.f6028a);
        if (!TextUtils.isEmpty(c1159o.f6044q)) {
            setContentDescription(c1159o.f6044q);
        }
        AbstractC0836a.m2483c0(this, !TextUtils.isEmpty(c1159o.f6045r) ? c1159o.f6045r : c1159o.f6032e);
        setVisibility(c1159o.isVisible() ? 0 : 8);
        this.f3588c = true;
    }

    /* renamed from: c */
    public final void m1984c() {
        C1159o c1159o = this.f3607v;
        if (c1159o != null) {
            setChecked(c1159o.isChecked());
        }
    }

    /* renamed from: d */
    public final void m1985d() {
        Drawable rippleDrawable = this.f3590e;
        ColorStateList colorStateList = this.f3589d;
        FrameLayout frameLayout = this.f3599n;
        RippleDrawable rippleDrawable2 = null;
        boolean z6 = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f3582C && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(AbstractC2207a.m4884c(this.f3589d), null, activeIndicatorDrawable);
                z6 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(AbstractC2207a.m4882a(this.f3589d), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z6);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f3599n;
        if (frameLayout != null && this.f3582C) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public final void m1986e(float f7, float f8) {
        View view = this.f3600o;
        if (view != null) {
            C1372i c1372i = this.f3580A;
            c1372i.getClass();
            view.setScaleX(AbstractC2156a.m4803a(0.4f, 1.0f, f7));
            view.setScaleY(c1372i.mo3383b(f7, f8));
            view.setAlpha(AbstractC2156a.m4804b(0.0f, 1.0f, f8 == 0.0f ? 0.8f : 0.0f, f8 == 0.0f ? 1.0f : 0.2f, f7));
        }
        this.f3581B = f7;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f3600o;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C2304a getBadge() {
        return this.f3587H;
    }

    public int getItemBackgroundResId() {
        return com.sekolah.cbt.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // p080k.InterfaceC1140a0
    public C1159o getItemData() {
        return this.f3607v;
    }

    public int getItemDefaultMarginResId() {
        return com.sekolah.cbt.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f3605t;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.f3602q;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.f3593h : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.f3602q;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    /* renamed from: i */
    public final void m1987i(int i7) {
        View view = this.f3600o;
        if (view == null || i7 <= 0) {
            return;
        }
        int iMin = Math.min(this.f3583D, i7 - (this.f3586G * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.f3585F && this.f3597l == 2) ? iMin : this.f3584E;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        C1159o c1159o = this.f3607v;
        if (c1159o != null && c1159o.isCheckable() && this.f3607v.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3577I);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) throws Resources.NotFoundException {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2304a c2304a = this.f3587H;
        if (c2304a != null && c2304a.isVisible()) {
            C1159o c1159o = this.f3607v;
            CharSequence charSequence = c1159o.f6032e;
            if (!TextUtils.isEmpty(c1159o.f6044q)) {
                charSequence = this.f3607v.f6044q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f3587H.m5074c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) C1993m.m4531a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f7993a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1988h.f7978g.f7989a);
        }
        AbstractC1989i.m4506c(accessibilityNodeInfo).putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.sekolah.cbt.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        post(new RunnableC0230j(i7, 4, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f3600o;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m1985d();
    }

    public void setActiveIndicatorEnabled(boolean z6) {
        this.f3582C = z6;
        m1985d();
        View view = this.f3600o;
        if (view != null) {
            view.setVisibility(z6 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i7) {
        this.f3584E = i7;
        m1987i(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i7) {
        if (this.f3593h != i7) {
            this.f3593h = i7;
            m1984c();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i7) {
        this.f3586G = i7;
        m1987i(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z6) {
        this.f3585F = z6;
    }

    public void setActiveIndicatorWidth(int i7) {
        this.f3583D = i7;
        m1987i(getWidth());
    }

    public void setBadge(C2304a c2304a) {
        C2304a c2304a2 = this.f3587H;
        if (c2304a2 == c2304a) {
            return;
        }
        ImageView imageView = this.f3601p;
        if (c2304a2 != null && imageView != null && c2304a2 != null) {
            setClipChildren(true);
            setClipToPadding(true);
            C2304a c2304a3 = this.f3587H;
            if (c2304a3 != null) {
                if (c2304a3.m5075d() != null) {
                    c2304a3.m5075d().setForeground(null);
                } else {
                    imageView.getOverlay().remove(c2304a3);
                }
            }
            this.f3587H = null;
        }
        this.f3587H = c2304a;
        if (imageView == null || c2304a == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        C2304a c2304a4 = this.f3587H;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        c2304a4.setBounds(rect);
        c2304a4.m5080i(imageView, null);
        if (c2304a4.m5075d() != null) {
            c2304a4.m5075d().setForeground(c2304a4);
        } else {
            imageView.getOverlay().add(c2304a4);
        }
    }

    public void setCheckable(boolean z6) {
        refreshDrawableState();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setChecked(boolean r13) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationBarItemView.setChecked(boolean):void");
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        this.f3603r.setEnabled(z6);
        this.f3604s.setEnabled(z6);
        this.f3601p.setEnabled(z6);
        if (!z6) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1915p0.m4377d(this, null);
        } else {
            PointerIcon pointerIconM4210b = AbstractC1861a0.m4210b(getContext(), 1002);
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1915p0.m4377d(this, pointerIconM4210b);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f3609x) {
            return;
        }
        this.f3609x = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f3610y = drawable;
            ColorStateList colorStateList = this.f3608w;
            if (colorStateList != null) {
                AbstractC1428b.m3424h(drawable, colorStateList);
            }
        }
        this.f3601p.setImageDrawable(drawable);
    }

    public void setIconSize(int i7) {
        ImageView imageView = this.f3601p;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i7;
        layoutParams.height = i7;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f3608w = colorStateList;
        if (this.f3607v == null || (drawable = this.f3610y) == null) {
            return;
        }
        AbstractC1428b.m3424h(drawable, colorStateList);
        this.f3610y.invalidateSelf();
    }

    public void setItemBackground(int i7) {
        setItemBackground(i7 == 0 ? null : AbstractC1119b.m2974b(getContext(), i7));
    }

    public void setItemPaddingBottom(int i7) {
        if (this.f3592g != i7) {
            this.f3592g = i7;
            m1984c();
        }
    }

    public void setItemPaddingTop(int i7) {
        if (this.f3591f != i7) {
            this.f3591f = i7;
            m1984c();
        }
    }

    public void setItemPosition(int i7) {
        this.f3605t = i7;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f3589d = colorStateList;
        m1985d();
    }

    public void setLabelVisibilityMode(int i7) {
        if (this.f3597l != i7) {
            this.f3597l = i7;
            if (this.f3585F && i7 == 2) {
                this.f3580A = f3579K;
            } else {
                this.f3580A = f3578J;
            }
            m1987i(getWidth());
            m1984c();
        }
    }

    public void setShifting(boolean z6) {
        if (this.f3598m != z6) {
            this.f3598m = z6;
            m1984c();
        }
    }

    public void setTextAppearanceActive(int i7) throws Resources.NotFoundException {
        this.f3606u = i7;
        TextView textView = this.f3604s;
        m1979f(textView, i7);
        m1983a(this.f3603r.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z6) throws Resources.NotFoundException {
        setTextAppearanceActive(this.f3606u);
        TextView textView = this.f3604s;
        textView.setTypeface(textView.getTypeface(), z6 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i7) throws Resources.NotFoundException {
        TextView textView = this.f3603r;
        m1979f(textView, i7);
        m1983a(textView.getTextSize(), this.f3604s.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3603r.setTextColor(colorStateList);
            this.f3604s.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f3603r.setText(charSequence);
        this.f3604s.setText(charSequence);
        C1159o c1159o = this.f3607v;
        if (c1159o == null || TextUtils.isEmpty(c1159o.f6044q)) {
            setContentDescription(charSequence);
        }
        C1159o c1159o2 = this.f3607v;
        if (c1159o2 != null && !TextUtils.isEmpty(c1159o2.f6045r)) {
            charSequence = this.f3607v.f6045r;
        }
        AbstractC0836a.m2483c0(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f3590e = drawable;
        m1985d();
    }

    public void setShortcut(boolean z6, char c7) {
    }
}
