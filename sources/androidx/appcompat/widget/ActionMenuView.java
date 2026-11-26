package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p001a0.C0001a;
import p015b5.C0525f;
import p080k.C1159o;
import p080k.InterfaceC1142b0;
import p080k.InterfaceC1155k;
import p080k.InterfaceC1156l;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p087l.AbstractC1309r3;
import p087l.C1245f;
import p087l.C1260i;
import p087l.C1270k;
import p087l.C1280m;
import p087l.C1307r1;
import p087l.InterfaceC1275l;
import p087l.InterfaceC1285n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements InterfaceC1156l, InterfaceC1142b0 {

    /* renamed from: A */
    public final int f286A;

    /* renamed from: B */
    public final int f287B;

    /* renamed from: C */
    public InterfaceC1285n f288C;

    /* renamed from: r */
    public MenuC1157m f289r;

    /* renamed from: s */
    public Context f290s;

    /* renamed from: t */
    public int f291t;

    /* renamed from: u */
    public boolean f292u;

    /* renamed from: v */
    public C1270k f293v;

    /* renamed from: w */
    public InterfaceC1169y f294w;

    /* renamed from: x */
    public InterfaceC1155k f295x;

    /* renamed from: y */
    public boolean f296y;

    /* renamed from: z */
    public int f297z;

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* renamed from: j */
    public static C1280m m210j() {
        C1280m c1280m = new C1280m(-2, -2);
        c1280m.f6343a = false;
        ((LinearLayout.LayoutParams) c1280m).gravity = 16;
        return c1280m;
    }

    /* renamed from: k */
    public static C1280m m211k(ViewGroup.LayoutParams layoutParams) {
        C1280m c1280m;
        if (layoutParams == null) {
            return m210j();
        }
        if (layoutParams instanceof C1280m) {
            C1280m c1280m2 = (C1280m) layoutParams;
            c1280m = new C1280m(c1280m2);
            c1280m.f6343a = c1280m2.f6343a;
        } else {
            c1280m = new C1280m(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c1280m).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1280m).gravity = 16;
        }
        return c1280m;
    }

    @Override // p080k.InterfaceC1156l
    /* renamed from: a */
    public final boolean mo187a(C1159o c1159o) {
        return this.f289r.m3034q(c1159o, null, 0);
    }

    @Override // p080k.InterfaceC1142b0
    /* renamed from: c */
    public final void mo188c(MenuC1157m menuC1157m) {
        this.f289r = menuC1157m;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1280m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C1307r1 generateDefaultLayoutParams() {
        return m210j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: g */
    public final C1307r1 generateLayoutParams(AttributeSet attributeSet) {
        return new C1280m(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m210j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m211k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f289r == null) {
            Context context = getContext();
            MenuC1157m menuC1157m = new MenuC1157m(context);
            this.f289r = menuC1157m;
            menuC1157m.f6002e = new C0001a(19, this);
            C1270k c1270k = new C1270k(context);
            this.f293v = c1270k;
            c1270k.f6310o = true;
            c1270k.f6311p = true;
            InterfaceC1169y c0525f = this.f294w;
            if (c0525f == null) {
                c0525f = new C0525f(26);
            }
            c1270k.f6302g = c0525f;
            this.f289r.m3027b(c1270k, this.f290s);
            C1270k c1270k2 = this.f293v;
            c1270k2.f6305j = this;
            this.f289r = c1270k2.f6300e;
        }
        return this.f289r;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1270k c1270k = this.f293v;
        C1260i c1260i = c1270k.f6307l;
        if (c1260i != null) {
            return c1260i.getDrawable();
        }
        if (c1270k.f6309n) {
            return c1270k.f6308m;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f291t;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ C1307r1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m211k(layoutParams);
    }

    /* renamed from: l */
    public final boolean m215l(int i7) {
        boolean zMo182a = false;
        if (i7 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i7 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i7);
        if (i7 < getChildCount() && (childAt instanceof InterfaceC1275l)) {
            zMo182a = ((InterfaceC1275l) childAt).mo182a();
        }
        return (i7 <= 0 || !(childAt2 instanceof InterfaceC1275l)) ? zMo182a : ((InterfaceC1275l) childAt2).mo184c() | zMo182a;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1270k c1270k = this.f293v;
        if (c1270k != null) {
            c1270k.mo2999j(false);
            if (this.f293v.m3189h()) {
                this.f293v.m3188e();
                this.f293v.m3190n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1270k c1270k = this.f293v;
        if (c1270k != null) {
            c1270k.m3188e();
            C1245f c1245f = c1270k.f6318w;
            if (c1245f == null || !c1245f.m3055b()) {
                return;
            }
            c1245f.f6073i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int width;
        int paddingLeft;
        if (!this.f296y) {
            super.onLayout(z6, i7, i8, i9, i10);
            return;
        }
        int childCount = getChildCount();
        int i11 = (i10 - i8) / 2;
        int dividerWidth = getDividerWidth();
        int i12 = i9 - i7;
        int paddingRight = (i12 - getPaddingRight()) - getPaddingLeft();
        boolean zM3219a = AbstractC1309r3.m3219a(this);
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C1280m c1280m = (C1280m) childAt.getLayoutParams();
                if (c1280m.f6343a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m215l(i15)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM3219a) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c1280m).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1280m).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i16 = i11 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i16, width, measuredHeight + i16);
                    paddingRight -= measuredWidth;
                    i13 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1280m).leftMargin) + ((LinearLayout.LayoutParams) c1280m).rightMargin;
                    m215l(i15);
                    i14++;
                }
            }
        }
        if (childCount == 1 && i13 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i17 = (i12 / 2) - (measuredWidth2 / 2);
            int i18 = i11 - (measuredHeight2 / 2);
            childAt2.layout(i17, i18, measuredWidth2 + i17, measuredHeight2 + i18);
            return;
        }
        int i19 = i14 - (i13 ^ 1);
        int iMax = Math.max(0, i19 > 0 ? paddingRight / i19 : 0);
        if (zM3219a) {
            int width2 = getWidth() - getPaddingRight();
            for (int i20 = 0; i20 < childCount; i20++) {
                View childAt3 = getChildAt(i20);
                C1280m c1280m2 = (C1280m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1280m2.f6343a) {
                    int i21 = width2 - ((LinearLayout.LayoutParams) c1280m2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i22 = i11 - (measuredHeight3 / 2);
                    childAt3.layout(i21 - measuredWidth3, i22, i21, measuredHeight3 + i22);
                    width2 = i21 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1280m2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt4 = getChildAt(i23);
            C1280m c1280m3 = (C1280m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1280m3.f6343a) {
                int i24 = paddingLeft2 + ((LinearLayout.LayoutParams) c1280m3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i25 = i11 - (measuredHeight4 / 2);
                childAt4.layout(i24, i25, i24 + measuredWidth4, measuredHeight4 + i25);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c1280m3).rightMargin + iMax + i24;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9;
        int i10;
        ?? r11;
        int i11;
        int i12;
        MenuC1157m menuC1157m;
        boolean z6 = this.f296y;
        boolean z7 = View.MeasureSpec.getMode(i7) == 1073741824;
        this.f296y = z7;
        if (z6 != z7) {
            this.f297z = 0;
        }
        int size = View.MeasureSpec.getSize(i7);
        if (this.f296y && (menuC1157m = this.f289r) != null && size != this.f297z) {
            this.f297z = size;
            menuC1157m.mo3033p(true);
        }
        int childCount = getChildCount();
        if (!this.f296y || childCount <= 0) {
            for (int i13 = 0; i13 < childCount; i13++) {
                C1280m c1280m = (C1280m) getChildAt(i13).getLayoutParams();
                ((LinearLayout.LayoutParams) c1280m).rightMargin = 0;
                ((LinearLayout.LayoutParams) c1280m).leftMargin = 0;
            }
            super.onMeasure(i7, i8);
            return;
        }
        int mode = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i7);
        int size3 = View.MeasureSpec.getSize(i8);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, paddingBottom, -2);
        int i14 = size2 - paddingRight;
        int i15 = this.f286A;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = (i17 / i16) + i15;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i19 = 0;
        int iMax2 = 0;
        int i20 = 0;
        boolean z8 = false;
        int i21 = 0;
        long j7 = 0;
        while (true) {
            i9 = this.f287B;
            if (i20 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i20);
            int i22 = size3;
            int i23 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i11 = i18;
            } else {
                boolean z9 = childAt instanceof ActionMenuItemView;
                i19++;
                if (z9) {
                    childAt.setPadding(i9, 0, i9, 0);
                }
                C1280m c1280m2 = (C1280m) childAt.getLayoutParams();
                c1280m2.f6348f = false;
                c1280m2.f6345c = 0;
                c1280m2.f6344b = 0;
                c1280m2.f6346d = false;
                ((LinearLayout.LayoutParams) c1280m2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c1280m2).rightMargin = 0;
                c1280m2.f6347e = z9 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i24 = c1280m2.f6343a ? 1 : i16;
                C1280m c1280m3 = (C1280m) childAt.getLayoutParams();
                int i25 = i16;
                i11 = i18;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i23, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z9 ? (ActionMenuItemView) childAt : null;
                boolean z10 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z11 = z10;
                if (i24 <= 0 || (z10 && i24 < 2)) {
                    i12 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i11 * i24, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i12 = measuredWidth / i11;
                    if (measuredWidth % i11 != 0) {
                        i12++;
                    }
                    if (z11 && i12 < 2) {
                        i12 = 2;
                    }
                }
                c1280m3.f6346d = !c1280m3.f6343a && z11;
                c1280m3.f6344b = i12;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i11, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i12);
                if (c1280m2.f6346d) {
                    i21++;
                }
                if (c1280m2.f6343a) {
                    z8 = true;
                }
                i16 = i25 - i12;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i12 == 1) {
                    j7 |= 1 << i20;
                }
            }
            i20++;
            size3 = i22;
            paddingBottom = i23;
            i18 = i11;
        }
        int i26 = size3;
        int i27 = i16;
        int i28 = i18;
        boolean z12 = z8 && i19 == 2;
        int i29 = i27;
        boolean z13 = false;
        while (i21 > 0 && i29 > 0) {
            int i30 = Integer.MAX_VALUE;
            long j8 = 0;
            int i31 = 0;
            int i32 = 0;
            while (i32 < childCount2) {
                int i33 = iMax;
                C1280m c1280m4 = (C1280m) getChildAt(i32).getLayoutParams();
                boolean z14 = z12;
                if (c1280m4.f6346d) {
                    int i34 = c1280m4.f6344b;
                    if (i34 < i30) {
                        j8 = 1 << i32;
                        i30 = i34;
                        i31 = 1;
                    } else if (i34 == i30) {
                        j8 |= 1 << i32;
                        i31++;
                    }
                }
                i32++;
                z12 = z14;
                iMax = i33;
            }
            i10 = iMax;
            boolean z15 = z12;
            j7 |= j8;
            if (i31 > i29) {
                break;
            }
            int i35 = i30 + 1;
            int i36 = 0;
            while (i36 < childCount2) {
                View childAt2 = getChildAt(i36);
                C1280m c1280m5 = (C1280m) childAt2.getLayoutParams();
                boolean z16 = z8;
                long j9 = 1 << i36;
                if ((j8 & j9) != 0) {
                    if (z15 && c1280m5.f6347e) {
                        r11 = 1;
                        r11 = 1;
                        if (i29 == 1) {
                            childAt2.setPadding(i9 + i28, 0, i9, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c1280m5.f6344b += r11;
                    c1280m5.f6348f = r11;
                    i29--;
                } else if (c1280m5.f6344b == i35) {
                    j7 |= j9;
                }
                i36++;
                z8 = z16;
            }
            z12 = z15;
            iMax = i10;
            z13 = true;
        }
        i10 = iMax;
        boolean z17 = !z8 && i19 == 1;
        if (i29 > 0 && j7 != 0 && (i29 < i19 - 1 || z17 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j7);
            if (!z17) {
                if ((j7 & 1) != 0 && !((C1280m) getChildAt(0).getLayoutParams()).f6347e) {
                    fBitCount -= 0.5f;
                }
                int i37 = childCount2 - 1;
                if ((j7 & (1 << i37)) != 0 && !((C1280m) getChildAt(i37).getLayoutParams()).f6347e) {
                    fBitCount -= 0.5f;
                }
            }
            int i38 = fBitCount > 0.0f ? (int) ((i29 * i28) / fBitCount) : 0;
            boolean z18 = z13;
            for (int i39 = 0; i39 < childCount2; i39++) {
                if ((j7 & (1 << i39)) != 0) {
                    View childAt3 = getChildAt(i39);
                    C1280m c1280m6 = (C1280m) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1280m6.f6345c = i38;
                        c1280m6.f6348f = true;
                        if (i39 == 0 && !c1280m6.f6347e) {
                            ((LinearLayout.LayoutParams) c1280m6).leftMargin = (-i38) / 2;
                        }
                        z18 = true;
                    } else if (c1280m6.f6343a) {
                        c1280m6.f6345c = i38;
                        c1280m6.f6348f = true;
                        ((LinearLayout.LayoutParams) c1280m6).rightMargin = (-i38) / 2;
                        z18 = true;
                    } else {
                        if (i39 != 0) {
                            ((LinearLayout.LayoutParams) c1280m6).leftMargin = i38 / 2;
                        }
                        if (i39 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c1280m6).rightMargin = i38 / 2;
                        }
                    }
                }
            }
            z13 = z18;
        }
        if (z13) {
            for (int i40 = 0; i40 < childCount2; i40++) {
                View childAt4 = getChildAt(i40);
                C1280m c1280m7 = (C1280m) childAt4.getLayoutParams();
                if (c1280m7.f6348f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1280m7.f6344b * i28) + c1280m7.f6345c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i14, mode != 1073741824 ? i10 : i26);
    }

    public void setExpandedActionViewsExclusive(boolean z6) {
        this.f293v.f6315t = z6;
    }

    public void setMenuCallbacks(InterfaceC1169y interfaceC1169y, InterfaceC1155k interfaceC1155k) {
        this.f294w = interfaceC1169y;
        this.f295x = interfaceC1155k;
    }

    public void setOnMenuItemClickListener(InterfaceC1285n interfaceC1285n) {
        this.f288C = interfaceC1285n;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1270k c1270k = this.f293v;
        C1260i c1260i = c1270k.f6307l;
        if (c1260i != null) {
            c1260i.setImageDrawable(drawable);
        } else {
            c1270k.f6309n = true;
            c1270k.f6308m = drawable;
        }
    }

    public void setOverflowReserved(boolean z6) {
        this.f292u = z6;
    }

    public void setPopupTheme(int i7) {
        if (this.f291t != i7) {
            this.f291t = i7;
            if (i7 == 0) {
                this.f290s = getContext();
            } else {
                this.f290s = new ContextThemeWrapper(getContext(), i7);
            }
        }
    }

    public void setPresenter(C1270k c1270k) {
        this.f293v = c1270k;
        c1270k.f6305j = this;
        this.f289r = c1270k.f6300e;
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f286A = (int) (56.0f * f7);
        this.f287B = (int) (f7 * 4.0f);
        this.f290s = context;
        this.f291t = 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1280m(getContext(), attributeSet);
    }
}
