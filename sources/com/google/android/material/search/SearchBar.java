package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.sekolah.cbt.R;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.C0529j;
import p015b5.C0535p;
import p029d4.C0727d;
import p048g.AbstractC0836a;
import p062h5.ViewOnAttachStateChangeListenerC0953m;
import p070i5.AbstractC1018a;
import p080k.MenuC1157m;
import p091l3.C1372i;
import p098m2.AbstractC1428b;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p184y3.C2198c;
import p192z4.C2307a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SearchBar extends Toolbar {

    /* renamed from: o0 */
    public static final /* synthetic */ int f3688o0 = 0;

    /* renamed from: W */
    public final TextView f3689W;

    /* renamed from: a0 */
    public final boolean f3690a0;

    /* renamed from: b0 */
    public final boolean f3691b0;

    /* renamed from: c0 */
    public final C1372i f3692c0;

    /* renamed from: d0 */
    public final Drawable f3693d0;

    /* renamed from: e0 */
    public final boolean f3694e0;

    /* renamed from: f0 */
    public final boolean f3695f0;

    /* renamed from: g0 */
    public View f3696g0;

    /* renamed from: h0 */
    public final Integer f3697h0;

    /* renamed from: i0 */
    public Drawable f3698i0;

    /* renamed from: j0 */
    public int f3699j0;

    /* renamed from: k0 */
    public boolean f3700k0;

    /* renamed from: l0 */
    public final C0529j f3701l0;

    /* renamed from: m0 */
    public final AccessibilityManager f3702m0;

    /* renamed from: n0 */
    public final C0727d f3703n0;

    public SearchBar(Context context) {
        this(context, null);
    }

    private void setNavigationIconDecorative(boolean z6) {
        ImageButton imageButtonM4089j = AbstractC1769e0.m4089j(this);
        if (imageButtonM4089j == null) {
            return;
        }
        imageButtonM4089j.setClickable(!z6);
        imageButtonM4089j.setFocusable(!z6);
        Drawable background = imageButtonM4089j.getBackground();
        if (background != null) {
            this.f3698i0 = background;
        }
        imageButtonM4089j.setBackgroundDrawable(z6 ? null : this.f3698i0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (this.f3690a0 && this.f3696g0 == null && !(view instanceof ActionMenuView)) {
            this.f3696g0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i7, layoutParams);
    }

    public View getCenterView() {
        return this.f3696g0;
    }

    public float getCompatElevation() {
        C0529j c0529j = this.f3701l0;
        if (c0529j != null) {
            return c0529j.f2921c.f2914m;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1909n0.m4346i(this);
    }

    public float getCornerSize() {
        return this.f3701l0.m1754i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f3689W.getHint();
    }

    public int getMenuResId() {
        return this.f3699j0;
    }

    public int getStrokeColor() {
        return this.f3701l0.f2921c.f2905d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f3701l0.f2921c.f2911j;
    }

    public CharSequence getText() {
        return this.f3689W.getText();
    }

    public TextView getTextView() {
        return this.f3689W;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* renamed from: m */
    public final void mo258m(int i7) {
        Menu menu = getMenu();
        boolean z6 = menu instanceof MenuC1157m;
        if (z6) {
            ((MenuC1157m) menu).m3042y();
        }
        super.mo258m(i7);
        this.f3699j0 = i7;
        if (z6) {
            ((MenuC1157m) menu).m3041x();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        AbstractC0000a.m30p0(this, this.f3701l0);
        if (this.f3691b0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i7 = marginLayoutParams.leftMargin;
            if (i7 == 0) {
                i7 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i7;
            int i8 = marginLayoutParams.topMargin;
            if (i8 == 0) {
                i8 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i8;
            int i9 = marginLayoutParams.rightMargin;
            if (i9 != 0) {
                dimensionPixelSize = i9;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i10 = marginLayoutParams.bottomMargin;
            if (i10 != 0) {
                dimensionPixelSize2 = i10;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        m1998x();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i7 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i7 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        View view = this.f3696g0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i11 = measuredWidth + measuredWidth2;
        int measuredHeight = this.f3696g0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        int i12 = measuredHeight + measuredHeight2;
        View view2 = this.f3696g0;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1893i0.m4298d(this) == 1) {
            view2.layout(getMeasuredWidth() - i11, measuredHeight2, getMeasuredWidth() - measuredWidth2, i12);
        } else {
            view2.layout(measuredWidth2, measuredHeight2, i11, i12);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        View view = this.f3696g0;
        if (view != null) {
            view.measure(i7, i8);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2307a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2307a c2307a = (C2307a) parcelable;
        super.onRestoreInstanceState(c2307a.f90c);
        setText(c2307a.f9428e);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        C2307a c2307a = new C2307a(super.onSaveInstanceState());
        CharSequence text = getText();
        c2307a.f9428e = text == null ? null : text.toString();
        return c2307a;
    }

    public void setCenterView(View view) {
        View view2 = this.f3696g0;
        if (view2 != null) {
            removeView(view2);
            this.f3696g0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z6) {
        this.f3700k0 = z6;
        m1998x();
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        C0529j c0529j = this.f3701l0;
        if (c0529j != null) {
            c0529j.m1757l(f7);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.f3689W.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iM2460E;
        if (this.f3694e0 && drawable != null) {
            Integer num = this.f3697h0;
            if (num != null) {
                iM2460E = num.intValue();
            } else {
                iM2460E = AbstractC0836a.m2460E(drawable == this.f3693d0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface, this);
            }
            drawable = drawable.mutate();
            AbstractC1428b.m3423g(drawable, iM2460E);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f3695f0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z6) {
        this.f3692c0.getClass();
    }

    public void setStrokeColor(int i7) {
        if (getStrokeColor() != i7) {
            this.f3701l0.m1763r(ColorStateList.valueOf(i7));
        }
    }

    public void setStrokeWidth(float f7) {
        if (getStrokeWidth() != f7) {
            this.f3701l0.m1764s(f7);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f3689W.setText(charSequence);
    }

    /* renamed from: x */
    public final void m1998x() {
        if (getLayoutParams() instanceof C2198c) {
            C2198c c2198c = (C2198c) getLayoutParams();
            if (this.f3700k0) {
                if (c2198c.f9055a == 0) {
                    c2198c.f9055a = 53;
                }
            } else if (c2198c.f9055a == 53) {
                c2198c.f9055a = 0;
            }
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: i */
        public boolean f3704i;

        public ScrollingViewBehavior() {
            this.f3704i = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, p043f2.AbstractC0818b
        /* renamed from: h */
        public final boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            super.mo1823h(coordinatorLayout, view, view2);
            if (!this.f3704i && (view2 instanceof AppBarLayout)) {
                this.f3704i = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3704i = false;
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public void setHint(int i7) {
        this.f3689W.setHint(i7);
    }

    public void setText(int i7) {
        this.f3689W.setText(i7);
    }

    public SearchBar(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Material3_SearchBar), attributeSet, i7);
        this.f3699j0 = -1;
        this.f3703n0 = new C0727d(5, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                    throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
                }
            } else {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
        }
        Drawable drawableM2463H = AbstractC0836a.m2463H(context2, getDefaultNavigationIconResource());
        this.f3693d0 = drawableM2463H;
        C1372i c1372i = new C1372i(14);
        new LinkedHashSet();
        new LinkedHashSet();
        new LinkedHashSet();
        this.f3692c0 = c1372i;
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8251U, i7, R.style.Widget_Material3_SearchBar, new int[0]);
        C0535p c0535pM1768a = C0535p.m1773d(context2, attributeSet, i7, R.style.Widget_Material3_SearchBar).m1768a();
        int color = typedArrayM4092m.getColor(3, 0);
        float dimension = typedArrayM4092m.getDimension(6, 0.0f);
        this.f3691b0 = typedArrayM4092m.getBoolean(4, true);
        this.f3700k0 = typedArrayM4092m.getBoolean(5, true);
        boolean z6 = typedArrayM4092m.getBoolean(8, false);
        this.f3695f0 = typedArrayM4092m.getBoolean(7, false);
        this.f3694e0 = typedArrayM4092m.getBoolean(12, true);
        if (typedArrayM4092m.hasValue(9)) {
            this.f3697h0 = Integer.valueOf(typedArrayM4092m.getColor(9, -1));
        }
        int resourceId = typedArrayM4092m.getResourceId(0, -1);
        String string = typedArrayM4092m.getString(1);
        String string2 = typedArrayM4092m.getString(2);
        float dimension2 = typedArrayM4092m.getDimension(11, -1.0f);
        int color2 = typedArrayM4092m.getColor(10, 0);
        typedArrayM4092m.recycle();
        if (!z6) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableM2463H);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.f3690a0 = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.f3689W = textView;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1909n0.m4356s(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            AbstractC1905m.m4331h((ViewGroup.MarginLayoutParams) textView.getLayoutParams(), getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        C0529j c0529j = new C0529j(c0535pM1768a);
        this.f3701l0 = c0529j;
        c0529j.m1756k(getContext());
        this.f3701l0.m1757l(dimension);
        if (dimension2 >= 0.0f) {
            C0529j c0529j2 = this.f3701l0;
            c0529j2.m1764s(dimension2);
            c0529j2.m1763r(ColorStateList.valueOf(color2));
        }
        int iM2460E = AbstractC0836a.m2460E(R.attr.colorControlHighlight, this);
        this.f3701l0.m1758m(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM2460E);
        C0529j c0529j3 = this.f3701l0;
        AbstractC1889h0.m4286q(this, new RippleDrawable(colorStateListValueOf, c0529j3, c0529j3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f3702m0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0953m(3, this));
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
