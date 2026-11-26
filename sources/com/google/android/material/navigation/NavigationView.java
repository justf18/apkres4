package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.C0062b;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.emoji2.text.C0241u;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.AbstractC0518b0;
import p015b5.C0515a;
import p015b5.C0529j;
import p015b5.C0533n;
import p015b5.C0535p;
import p028d3.C0721c;
import p045f4.C0829b;
import p072j.C1093j;
import p075j2.AbstractC1119b;
import p075j2.AbstractC1121d;
import p080k.C1159o;
import p080k.ViewTreeObserverOnGlobalLayoutListenerC1145d;
import p085k5.C1200c;
import p138r4.C1778j;
import p138r4.C1789u;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p153t4.C1960c;
import p153t4.C1966i;
import p153t4.InterfaceC1959b;
import p160u4.AbstractC2007a;
import p160u4.C2016j;
import p160u4.C2018l;
import p160u4.InterfaceC2017k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements InterfaceC1959b {

    /* renamed from: w */
    public static final int[] f3650w = {R.attr.state_checked};

    /* renamed from: x */
    public static final int[] f3651x = {-16842910};

    /* renamed from: j */
    public final C1778j f3652j;

    /* renamed from: k */
    public final C1789u f3653k;

    /* renamed from: l */
    public final int f3654l;

    /* renamed from: m */
    public final int[] f3655m;

    /* renamed from: n */
    public C1093j f3656n;

    /* renamed from: o */
    public final ViewTreeObserverOnGlobalLayoutListenerC1145d f3657o;

    /* renamed from: p */
    public boolean f3658p;

    /* renamed from: q */
    public boolean f3659q;

    /* renamed from: r */
    public final int f3660r;

    /* renamed from: s */
    public final AbstractC0518b0 f3661s;

    /* renamed from: t */
    public final C1966i f3662t;

    /* renamed from: u */
    public final C0241u f3663u;

    /* renamed from: v */
    public final C2016j f3664v;

    public NavigationView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f3656n == null) {
            this.f3656n = new C1093j(getContext());
        }
        return this.f3656n;
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: a */
    public final void mo1870a() {
        Pair pairM1994h = m1994h();
        DrawerLayout drawerLayout = (DrawerLayout) pairM1994h.first;
        C1966i c1966i = this.f3662t;
        C0062b c0062b = c1966i.f7913f;
        c1966i.f7913f = null;
        if (c0062b == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.m785b(this, true);
            return;
        }
        int i7 = ((C0721c) pairM1994h.second).f4616a;
        int i8 = AbstractC2007a.f7999a;
        int i9 = 4;
        c1966i.m4484b(c0062b, i7, new C1200c(i9, drawerLayout, this), new C0829b(i9, drawerLayout));
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: b */
    public final void mo1871b(C0062b c0062b) {
        m1994h();
        this.f3662t.f7913f = c0062b;
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: c */
    public final void mo1872c(C0062b c0062b) {
        int i7 = ((C0721c) m1994h().second).f4616a;
        C1966i c1966i = this.f3662t;
        C0062b c0062b2 = c1966i.f7913f;
        c1966i.f7913f = c0062b;
        if (c0062b2 == null) {
            return;
        }
        c1966i.m4485c(i7, c0062b.f131c, c0062b.f132d == 0);
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: d */
    public final void mo1873d() {
        m1994h();
        this.f3662t.m4483a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC0518b0 abstractC0518b0 = this.f3661s;
        Path path = abstractC0518b0.f2892e;
        if (!abstractC0518b0.mo1736b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: e */
    public final void mo1973e(C1879e2 c1879e2) {
        C1789u c1789u = this.f3653k;
        c1789u.getClass();
        int iM4258d = c1879e2.m4258d();
        if (c1789u.f7651B != iM4258d) {
            c1789u.f7651B = iM4258d;
            int i7 = (c1789u.f7656d.getChildCount() <= 0 && c1789u.f7678z) ? c1789u.f7651B : 0;
            NavigationMenuView navigationMenuView = c1789u.f7655c;
            navigationMenuView.setPadding(0, i7, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = c1789u.f7655c;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, c1879e2.m4255a());
        AbstractC1945z0.m4460b(c1789u.f7656d, c1879e2);
    }

    /* renamed from: f */
    public final ColorStateList m1992f(int i7) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i7, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM2981c = AbstractC1121d.m2981c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.sekolah.cbt.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i8 = typedValue.data;
        int defaultColor = colorStateListM2981c.getDefaultColor();
        int[] iArr = f3650w;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = f3651x;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListM2981c.getColorForState(iArr3, defaultColor), i8, defaultColor});
    }

    /* renamed from: g */
    public final InsetDrawable m1993g(C0241u c0241u, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        C0529j c0529j = new C0529j(C0535p.m1770a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).m1768a());
        c0529j.m1758m(colorStateList);
        return new InsetDrawable((Drawable) c0529j, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    public C1966i getBackHelper() {
        return this.f3662t;
    }

    public MenuItem getCheckedItem() {
        return this.f3653k.f7659g.f7642b;
    }

    public int getDividerInsetEnd() {
        return this.f3653k.f7674v;
    }

    public int getDividerInsetStart() {
        return this.f3653k.f7673u;
    }

    public int getHeaderCount() {
        return this.f3653k.f7656d.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f3653k.f7667o;
    }

    public int getItemHorizontalPadding() {
        return this.f3653k.f7669q;
    }

    public int getItemIconPadding() {
        return this.f3653k.f7671s;
    }

    public ColorStateList getItemIconTintList() {
        return this.f3653k.f7666n;
    }

    public int getItemMaxLines() {
        return this.f3653k.f7650A;
    }

    public ColorStateList getItemTextColor() {
        return this.f3653k.f7665m;
    }

    public int getItemVerticalPadding() {
        return this.f3653k.f7670r;
    }

    public Menu getMenu() {
        return this.f3652j;
    }

    public int getSubheaderInsetEnd() {
        return this.f3653k.f7676x;
    }

    public int getSubheaderInsetStart() {
        return this.f3653k.f7675w;
    }

    /* renamed from: h */
    public final Pair m1994h() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof C0721c)) {
            return new Pair((DrawerLayout) parent, (C0721c) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.widget.FrameLayout, t4.b] */
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C1960c c1960c;
        ArrayList arrayList;
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            C0241u c0241u = this.f3663u;
            if (((C1960c) c0241u.f1449d) != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                C2016j c2016j = this.f3664v;
                if (c2016j != null && (arrayList = drawerLayout.f1388v) != null) {
                    arrayList.remove(c2016j);
                }
                if (c2016j != null) {
                    if (drawerLayout.f1388v == null) {
                        drawerLayout.f1388v = new ArrayList();
                    }
                    drawerLayout.f1388v.add(c2016j);
                }
                if (!DrawerLayout.m782j(this) || (c1960c = (C1960c) c0241u.f1449d) == 0) {
                    return;
                }
                c1960c.m4477b((FrameLayout) c0241u.f1450e, (FrameLayout) c0241u.f1451f, true);
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f3657o);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            C2016j c2016j = this.f3664v;
            if (c2016j == null || (arrayList = drawerLayout.f1388v) == null) {
                return;
            }
            arrayList.remove(c2016j);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int i9 = this.f3654l;
        if (mode == Integer.MIN_VALUE) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), i9), 1073741824);
        } else if (mode == 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        super.onMeasure(i7, i8);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2018l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2018l c2018l = (C2018l) parcelable;
        super.onRestoreInstanceState(c2018l.f90c);
        this.f3652j.m3037t(c2018l.f8011e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2018l c2018l = new C2018l(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c2018l.f8011e = bundle;
        this.f3652j.m3039v(bundle);
        return c2018l;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        int i11;
        super.onSizeChanged(i7, i8, i9, i10);
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof C0721c) && (i11 = this.f3660r) > 0 && (getBackground() instanceof C0529j)) {
            int i12 = ((C0721c) getLayoutParams()).f4616a;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            boolean z6 = Gravity.getAbsoluteGravity(i12, AbstractC1893i0.m4298d(this)) == 3;
            C0529j c0529j = (C0529j) getBackground();
            C0533n c0533nM1776g = c0529j.f2921c.f2902a.m1776g();
            c0533nM1776g.m1769b(i11);
            if (z6) {
                c0533nM1776g.f2951e = new C0515a(0.0f);
                c0533nM1776g.f2954h = new C0515a(0.0f);
            } else {
                c0533nM1776g.f2952f = new C0515a(0.0f);
                c0533nM1776g.f2953g = new C0515a(0.0f);
            }
            C0535p c0535pM1768a = c0533nM1776g.m1768a();
            c0529j.setShapeAppearanceModel(c0535pM1768a);
            AbstractC0518b0 abstractC0518b0 = this.f3661s;
            abstractC0518b0.f2890c = c0535pM1768a;
            abstractC0518b0.m1737c();
            abstractC0518b0.mo1735a(this);
            abstractC0518b0.f2891d = new RectF(0.0f, 0.0f, i7, i8);
            abstractC0518b0.m1737c();
            abstractC0518b0.mo1735a(this);
            abstractC0518b0.f2889b = true;
            abstractC0518b0.mo1735a(this);
        }
    }

    public void setBottomInsetScrimEnabled(boolean z6) {
        this.f3659q = z6;
    }

    public void setCheckedItem(int i7) {
        MenuItem menuItemFindItem = this.f3652j.findItem(i7);
        if (menuItemFindItem != null) {
            this.f3653k.f7659g.m4098b((C1159o) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7674v = i7;
        c1789u.mo2999j(false);
    }

    public void setDividerInsetStart(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7673u = i7;
        c1789u.mo2999j(false);
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        AbstractC0000a.m24l0(this, f7);
    }

    public void setForceCompatClippingEnabled(boolean z6) {
        AbstractC0518b0 abstractC0518b0 = this.f3661s;
        if (z6 != abstractC0518b0.f2888a) {
            abstractC0518b0.f2888a = z6;
            abstractC0518b0.mo1735a(this);
        }
    }

    public void setItemBackground(Drawable drawable) {
        C1789u c1789u = this.f3653k;
        c1789u.f7667o = drawable;
        c1789u.mo2999j(false);
    }

    public void setItemBackgroundResource(int i7) {
        setItemBackground(AbstractC1119b.m2974b(getContext(), i7));
    }

    public void setItemHorizontalPadding(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7669q = i7;
        c1789u.mo2999j(false);
    }

    public void setItemHorizontalPaddingResource(int i7) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i7);
        C1789u c1789u = this.f3653k;
        c1789u.f7669q = dimensionPixelSize;
        c1789u.mo2999j(false);
    }

    public void setItemIconPadding(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7671s = i7;
        c1789u.mo2999j(false);
    }

    public void setItemIconPaddingResource(int i7) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i7);
        C1789u c1789u = this.f3653k;
        c1789u.f7671s = dimensionPixelSize;
        c1789u.mo2999j(false);
    }

    public void setItemIconSize(int i7) {
        C1789u c1789u = this.f3653k;
        if (c1789u.f7672t != i7) {
            c1789u.f7672t = i7;
            c1789u.f7677y = true;
            c1789u.mo2999j(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        C1789u c1789u = this.f3653k;
        c1789u.f7666n = colorStateList;
        c1789u.mo2999j(false);
    }

    public void setItemMaxLines(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7650A = i7;
        c1789u.mo2999j(false);
    }

    public void setItemTextAppearance(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7663k = i7;
        c1789u.mo2999j(false);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z6) {
        C1789u c1789u = this.f3653k;
        c1789u.f7664l = z6;
        c1789u.mo2999j(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        C1789u c1789u = this.f3653k;
        c1789u.f7665m = colorStateList;
        c1789u.mo2999j(false);
    }

    public void setItemVerticalPadding(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7670r = i7;
        c1789u.mo2999j(false);
    }

    public void setItemVerticalPaddingResource(int i7) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i7);
        C1789u c1789u = this.f3653k;
        c1789u.f7670r = dimensionPixelSize;
        c1789u.mo2999j(false);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i7) {
        super.setOverScrollMode(i7);
        C1789u c1789u = this.f3653k;
        if (c1789u != null) {
            c1789u.f7653D = i7;
            NavigationMenuView navigationMenuView = c1789u.f7655c;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i7);
            }
        }
    }

    public void setSubheaderInsetEnd(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7676x = i7;
        c1789u.mo2999j(false);
    }

    public void setSubheaderInsetStart(int i7) {
        C1789u c1789u = this.f3653k;
        c1789u.f7675w = i7;
        c1789u.mo2999j(false);
    }

    public void setTopInsetScrimEnabled(boolean z6) {
        this.f3658p = z6;
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.navigationViewStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x017b A[PHI: r10
  0x017b: PHI (r10v3 android.graphics.drawable.Drawable) = 
  (r10v2 android.graphics.drawable.Drawable)
  (r10v7 android.graphics.drawable.Drawable)
  (r10v2 android.graphics.drawable.Drawable)
 binds: [B:50:0x013d, B:56:0x0163, B:54:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NavigationView(android.content.Context r19, android.util.AttributeSet r20, int r21) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f3652j.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f3653k.f7659g.m4098b((C1159o) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    public void setNavigationItemSelectedListener(InterfaceC2017k interfaceC2017k) {
    }
}
