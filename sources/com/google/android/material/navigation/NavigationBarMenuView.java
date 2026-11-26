package com.google.android.material.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import java.util.HashSet;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p015b5.C0535p;
import p016c.C0546a;
import p075j2.AbstractC1121d;
import p080k.C1159o;
import p080k.InterfaceC1142b0;
import p080k.MenuC1157m;
import p121p1.AbstractC1593j;
import p130q3.C1705a;
import p138r4.C1765c0;
import p144s2.C1843d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p160u4.C2012f;
import p178x3.AbstractC2156a;
import p191z3.C2304a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements InterfaceC1142b0 {

    /* renamed from: H */
    public static final int[] f3612H = {R.attr.state_checked};

    /* renamed from: I */
    public static final int[] f3613I = {-16842910};

    /* renamed from: A */
    public int f3614A;

    /* renamed from: B */
    public int f3615B;

    /* renamed from: C */
    public C0535p f3616C;

    /* renamed from: D */
    public boolean f3617D;

    /* renamed from: E */
    public ColorStateList f3618E;

    /* renamed from: F */
    public C2012f f3619F;

    /* renamed from: G */
    public MenuC1157m f3620G;

    /* renamed from: c */
    public final C1705a f3621c;

    /* renamed from: d */
    public final ViewOnClickListenerC0588l f3622d;

    /* renamed from: e */
    public final C1843d f3623e;

    /* renamed from: f */
    public final SparseArray f3624f;

    /* renamed from: g */
    public int f3625g;

    /* renamed from: h */
    public NavigationBarItemView[] f3626h;

    /* renamed from: i */
    public int f3627i;

    /* renamed from: j */
    public int f3628j;

    /* renamed from: k */
    public ColorStateList f3629k;

    /* renamed from: l */
    public int f3630l;

    /* renamed from: m */
    public ColorStateList f3631m;

    /* renamed from: n */
    public final ColorStateList f3632n;

    /* renamed from: o */
    public int f3633o;

    /* renamed from: p */
    public int f3634p;

    /* renamed from: q */
    public boolean f3635q;

    /* renamed from: r */
    public Drawable f3636r;

    /* renamed from: s */
    public ColorStateList f3637s;

    /* renamed from: t */
    public int f3638t;

    /* renamed from: u */
    public final SparseArray f3639u;

    /* renamed from: v */
    public int f3640v;

    /* renamed from: w */
    public int f3641w;

    /* renamed from: x */
    public int f3642x;

    /* renamed from: y */
    public boolean f3643y;

    /* renamed from: z */
    public int f3644z;

    public NavigationBarMenuView(Context context) {
        super(context);
        int i7 = 5;
        this.f3623e = new C1843d(5);
        this.f3624f = new SparseArray(5);
        this.f3627i = 0;
        this.f3628j = 0;
        this.f3639u = new SparseArray(5);
        this.f3640v = -1;
        this.f3641w = -1;
        this.f3642x = -1;
        this.f3617D = false;
        this.f3632n = m1990b();
        if (isInEditMode()) {
            this.f3621c = null;
        } else {
            C1705a c1705a = new C1705a();
            this.f3621c = c1705a;
            c1705a.m3978I(0);
            c1705a.mo3987x(AbstractC1593j.m3771e0(getContext(), com.sekolah.cbt.R.attr.motionDurationMedium4, getResources().getInteger(com.sekolah.cbt.R.integer.material_motion_duration_long_1)));
            c1705a.mo3989z(AbstractC1593j.m3772f0(getContext(), com.sekolah.cbt.R.attr.motionEasingStandard, AbstractC2156a.f8731b));
            c1705a.m3975F(new C1765c0());
        }
        this.f3622d = new ViewOnClickListenerC0588l(i7, this);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 1);
    }

    /* renamed from: f */
    public static boolean m1988f(int i7, int i8) {
        return i7 == -1 ? i8 > 3 : i7 == 0;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f3623e.mo4192a();
        return navigationBarItemView == null ? mo1851e(getContext()) : navigationBarItemView;
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        C2304a c2304a;
        int id = navigationBarItemView.getId();
        if (id == -1 || (c2304a = (C2304a) this.f3639u.get(id)) == null) {
            return;
        }
        navigationBarItemView.setBadge(c2304a);
    }

    /* renamed from: a */
    public final void m1989a() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f3623e.mo4194c(navigationBarItemView);
                    ImageView imageView = navigationBarItemView.f3601p;
                    if (navigationBarItemView.f3587H != null) {
                        if (imageView != null) {
                            navigationBarItemView.setClipChildren(true);
                            navigationBarItemView.setClipToPadding(true);
                            C2304a c2304a = navigationBarItemView.f3587H;
                            if (c2304a != null) {
                                if (c2304a.m5075d() != null) {
                                    c2304a.m5075d().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(c2304a);
                                }
                            }
                        }
                        navigationBarItemView.f3587H = null;
                    }
                    navigationBarItemView.f3607v = null;
                    navigationBarItemView.f3581B = 0.0f;
                    navigationBarItemView.f3588c = false;
                }
            }
        }
        if (this.f3620G.f6003f.size() == 0) {
            this.f3627i = 0;
            this.f3628j = 0;
            this.f3626h = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < this.f3620G.f6003f.size(); i7++) {
            hashSet.add(Integer.valueOf(this.f3620G.getItem(i7).getItemId()));
        }
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f3639u;
            if (i8 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i8);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i8++;
        }
        this.f3626h = new NavigationBarItemView[this.f3620G.f6003f.size()];
        boolean zM1988f = m1988f(this.f3625g, this.f3620G.m3032l().size());
        for (int i9 = 0; i9 < this.f3620G.f6003f.size(); i9++) {
            this.f3619F.f8007d = true;
            this.f3620G.getItem(i9).setCheckable(true);
            this.f3619F.f8007d = false;
            NavigationBarItemView newItem = getNewItem();
            this.f3626h[i9] = newItem;
            newItem.setIconTintList(this.f3629k);
            newItem.setIconSize(this.f3630l);
            newItem.setTextColor(this.f3632n);
            newItem.setTextAppearanceInactive(this.f3633o);
            newItem.setTextAppearanceActive(this.f3634p);
            newItem.setTextAppearanceActiveBoldEnabled(this.f3635q);
            newItem.setTextColor(this.f3631m);
            int i10 = this.f3640v;
            if (i10 != -1) {
                newItem.setItemPaddingTop(i10);
            }
            int i11 = this.f3641w;
            if (i11 != -1) {
                newItem.setItemPaddingBottom(i11);
            }
            int i12 = this.f3642x;
            if (i12 != -1) {
                newItem.setActiveIndicatorLabelPadding(i12);
            }
            newItem.setActiveIndicatorWidth(this.f3644z);
            newItem.setActiveIndicatorHeight(this.f3614A);
            newItem.setActiveIndicatorMarginHorizontal(this.f3615B);
            newItem.setActiveIndicatorDrawable(m1991d());
            newItem.setActiveIndicatorResizeable(this.f3617D);
            newItem.setActiveIndicatorEnabled(this.f3643y);
            Drawable drawable = this.f3636r;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f3638t);
            }
            newItem.setItemRippleColor(this.f3637s);
            newItem.setShifting(zM1988f);
            newItem.setLabelVisibilityMode(this.f3625g);
            C1159o c1159o = (C1159o) this.f3620G.getItem(i9);
            newItem.mo183b(c1159o);
            newItem.setItemPosition(i9);
            int i13 = c1159o.f6028a;
            newItem.setOnTouchListener((View.OnTouchListener) this.f3624f.get(i13));
            newItem.setOnClickListener(this.f3622d);
            int i14 = this.f3627i;
            if (i14 != 0 && i13 == i14) {
                this.f3628j = i9;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f3620G.f6003f.size() - 1, this.f3628j);
        this.f3628j = iMin;
        this.f3620G.getItem(iMin).setChecked(true);
    }

    /* renamed from: b */
    public final ColorStateList m1990b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM2981c = AbstractC1121d.m2981c(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.sekolah.cbt.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i7 = typedValue.data;
        int defaultColor = colorStateListM2981c.getDefaultColor();
        int[] iArr = f3612H;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = f3613I;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListM2981c.getColorForState(iArr3, defaultColor), i7, defaultColor});
    }

    @Override // p080k.InterfaceC1142b0
    /* renamed from: c */
    public final void mo188c(MenuC1157m menuC1157m) {
        this.f3620G = menuC1157m;
    }

    /* renamed from: d */
    public final C0529j m1991d() {
        if (this.f3616C == null || this.f3618E == null) {
            return null;
        }
        C0529j c0529j = new C0529j(this.f3616C);
        c0529j.m1758m(this.f3618E);
        return c0529j;
    }

    /* renamed from: e */
    public abstract NavigationBarItemView mo1851e(Context context);

    public int getActiveIndicatorLabelPadding() {
        return this.f3642x;
    }

    public SparseArray<C2304a> getBadgeDrawables() {
        return this.f3639u;
    }

    public ColorStateList getIconTintList() {
        return this.f3629k;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f3618E;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f3643y;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f3614A;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f3615B;
    }

    public C0535p getItemActiveIndicatorShapeAppearance() {
        return this.f3616C;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f3644z;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f3636r : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f3638t;
    }

    public int getItemIconSize() {
        return this.f3630l;
    }

    public int getItemPaddingBottom() {
        return this.f3641w;
    }

    public int getItemPaddingTop() {
        return this.f3640v;
    }

    public ColorStateList getItemRippleColor() {
        return this.f3637s;
    }

    public int getItemTextAppearanceActive() {
        return this.f3634p;
    }

    public int getItemTextAppearanceInactive() {
        return this.f3633o;
    }

    public ColorStateList getItemTextColor() {
        return this.f3631m;
    }

    public int getLabelVisibilityMode() {
        return this.f3625g;
    }

    public MenuC1157m getMenu() {
        return this.f3620G;
    }

    public int getSelectedItemId() {
        return this.f3627i;
    }

    public int getSelectedItemPosition() {
        return this.f3628j;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(1, this.f3620G.m3032l().size(), 1).f3012a);
    }

    public void setActiveIndicatorLabelPadding(int i7) {
        this.f3642x = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorLabelPadding(i7);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f3629k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f3618E = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m1991d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z6) {
        this.f3643y = z6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z6);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i7) {
        this.f3614A = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i7);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i7) {
        this.f3615B = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i7);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z6) {
        this.f3617D = z6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z6);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(C0535p c0535p) {
        this.f3616C = c0535p;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m1991d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i7) {
        this.f3644z = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i7);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f3636r = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i7) {
        this.f3638t = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i7);
            }
        }
    }

    public void setItemIconSize(int i7) {
        this.f3630l = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i7);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i7, View.OnTouchListener onTouchListener) {
        SparseArray sparseArray = this.f3624f;
        if (onTouchListener == null) {
            sparseArray.remove(i7);
        } else {
            sparseArray.put(i7, onTouchListener);
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView.getItemData().f6028a == i7) {
                    navigationBarItemView.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i7) {
        this.f3641w = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i7);
            }
        }
    }

    public void setItemPaddingTop(int i7) {
        this.f3640v = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i7);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f3637s = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i7) throws Resources.NotFoundException {
        this.f3634p = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i7);
                ColorStateList colorStateList = this.f3631m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z6) throws Resources.NotFoundException {
        this.f3635q = z6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActiveBoldEnabled(z6);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i7) throws Resources.NotFoundException {
        this.f3633o = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i7);
                ColorStateList colorStateList = this.f3631m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f3631m = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f3626h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i7) {
        this.f3625g = i7;
    }

    public void setPresenter(C2012f c2012f) {
        this.f3619F = c2012f;
    }
}
