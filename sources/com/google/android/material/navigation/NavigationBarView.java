package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.C0529j;
import p015b5.C0535p;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p072j.C1093j;
import p080k.InterfaceC1142b0;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p160u4.C2010d;
import p160u4.C2012f;
import p160u4.C2015i;
import p160u4.InterfaceC2013g;
import p160u4.InterfaceC2014h;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* renamed from: g */
    public static final /* synthetic */ int f3645g = 0;

    /* renamed from: c */
    public final C2010d f3646c;

    /* renamed from: d */
    public final NavigationBarMenuView f3647d;

    /* renamed from: e */
    public final C2012f f3648e;

    /* renamed from: f */
    public C1093j f3649f;

    public NavigationBarView(Context context, AttributeSet attributeSet, int i7, int i8) throws Resources.NotFoundException {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, i8), attributeSet, i7);
        C2012f c2012f = new C2012f();
        c2012f.f8007d = false;
        this.f3648e = c2012f;
        Context context2 = getContext();
        C0241u c0241uM4093n = AbstractC1769e0.m4093n(context2, attributeSet, AbstractC2085a.f8244N, i7, i8, 12, 10);
        C2010d c2010d = new C2010d(context2, getClass(), getMaxItemCount());
        this.f3646c = c2010d;
        NavigationBarMenuView navigationBarMenuViewMo1852a = mo1852a(context2);
        this.f3647d = navigationBarMenuViewMo1852a;
        c2012f.f8006c = navigationBarMenuViewMo1852a;
        c2012f.f8008e = 1;
        navigationBarMenuViewMo1852a.setPresenter(c2012f);
        c2010d.m3027b(c2012f, c2010d.f5998a);
        getContext();
        c2012f.f8006c.f3620G = c2010d;
        TypedArray typedArray = (TypedArray) c0241uM4093n.f1450e;
        if (typedArray.hasValue(6)) {
            navigationBarMenuViewMo1852a.setIconTintList(c0241uM4093n.m888z(6));
        } else {
            navigationBarMenuViewMo1852a.setIconTintList(navigationBarMenuViewMo1852a.m1990b());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(12)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(12, 0));
        }
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceActive(typedArray.getResourceId(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(11, true));
        if (typedArray.hasValue(13)) {
            setItemTextColor(c0241uM4093n.m888z(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM2462G = AbstractC0836a.m2462G(background);
        if (background == null || colorStateListM2462G != null) {
            C0529j c0529j = new C0529j(C0535p.m1773d(context2, attributeSet, i7, i8).m1768a());
            if (colorStateListM2462G != null) {
                c0529j.m1758m(colorStateListM2462G);
            }
            c0529j.m1756k(context2);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(this, c0529j);
        }
        if (typedArray.hasValue(8)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(8, 0));
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        AbstractC1428b.m3424h(getBackground().mutate(), AbstractC1593j.m3793w(context2, c0241uM4093n, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            navigationBarMenuViewMo1852a.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(AbstractC1593j.m3793w(context2, c0241uM4093n, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, AbstractC2085a.f8243M);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(C0535p.m1770a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0).m1768a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            c2012f.f8007d = true;
            getMenuInflater().inflate(resourceId3, c2010d);
            c2012f.f8007d = false;
            c2012f.mo2999j(true);
        }
        c0241uM4093n.m863S();
        addView(navigationBarMenuViewMo1852a);
        c2010d.f6002e = new C1732b(10, this);
    }

    private MenuInflater getMenuInflater() {
        if (this.f3649f == null) {
            this.f3649f = new C1093j(getContext());
        }
        return this.f3649f;
    }

    /* renamed from: a */
    public abstract NavigationBarMenuView mo1852a(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f3647d.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f3647d.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f3647d.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f3647d.getItemActiveIndicatorMarginHorizontal();
    }

    public C0535p getItemActiveIndicatorShapeAppearance() {
        return this.f3647d.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f3647d.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f3647d.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f3647d.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f3647d.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f3647d.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f3647d.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f3647d.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f3647d.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f3647d.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f3647d.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f3647d.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f3647d.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f3646c;
    }

    public InterfaceC1142b0 getMenuView() {
        return this.f3647d;
    }

    public C2012f getPresenter() {
        return this.f3648e;
    }

    public int getSelectedItemId() {
        return this.f3647d.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2015i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2015i c2015i = (C2015i) parcelable;
        super.onRestoreInstanceState(c2015i.f90c);
        this.f3646c.m3037t(c2015i.f8009e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2015i c2015i = new C2015i(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c2015i.f8009e = bundle;
        this.f3646c.m3039v(bundle);
        return c2015i;
    }

    public void setActiveIndicatorLabelPadding(int i7) {
        this.f3647d.setActiveIndicatorLabelPadding(i7);
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        AbstractC0000a.m24l0(this, f7);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f3647d.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z6) {
        this.f3647d.setItemActiveIndicatorEnabled(z6);
    }

    public void setItemActiveIndicatorHeight(int i7) {
        this.f3647d.setItemActiveIndicatorHeight(i7);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i7) {
        this.f3647d.setItemActiveIndicatorMarginHorizontal(i7);
    }

    public void setItemActiveIndicatorShapeAppearance(C0535p c0535p) {
        this.f3647d.setItemActiveIndicatorShapeAppearance(c0535p);
    }

    public void setItemActiveIndicatorWidth(int i7) {
        this.f3647d.setItemActiveIndicatorWidth(i7);
    }

    public void setItemBackground(Drawable drawable) {
        this.f3647d.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i7) {
        this.f3647d.setItemBackgroundRes(i7);
    }

    public void setItemIconSize(int i7) {
        this.f3647d.setItemIconSize(i7);
    }

    public void setItemIconSizeRes(int i7) {
        setItemIconSize(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f3647d.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i7, View.OnTouchListener onTouchListener) {
        this.f3647d.setItemOnTouchListener(i7, onTouchListener);
    }

    public void setItemPaddingBottom(int i7) {
        this.f3647d.setItemPaddingBottom(i7);
    }

    public void setItemPaddingTop(int i7) {
        this.f3647d.setItemPaddingTop(i7);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f3647d.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i7) throws Resources.NotFoundException {
        this.f3647d.setItemTextAppearanceActive(i7);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z6) throws Resources.NotFoundException {
        this.f3647d.setItemTextAppearanceActiveBoldEnabled(z6);
    }

    public void setItemTextAppearanceInactive(int i7) throws Resources.NotFoundException {
        this.f3647d.setItemTextAppearanceInactive(i7);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f3647d.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i7) {
        NavigationBarMenuView navigationBarMenuView = this.f3647d;
        if (navigationBarMenuView.getLabelVisibilityMode() != i7) {
            navigationBarMenuView.setLabelVisibilityMode(i7);
            this.f3648e.mo2999j(false);
        }
    }

    public void setSelectedItemId(int i7) {
        C2010d c2010d = this.f3646c;
        MenuItem menuItemFindItem = c2010d.findItem(i7);
        if (menuItemFindItem == null || c2010d.m3034q(menuItemFindItem, this.f3648e, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public void setOnItemReselectedListener(InterfaceC2013g interfaceC2013g) {
    }

    public void setOnItemSelectedListener(InterfaceC2014h interfaceC2014h) {
    }
}
