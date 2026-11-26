package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p015b5.C0520c0;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p029d4.C0725b;
import p048g.AbstractC0836a;
import p069i4.C1009b;
import p069i4.C1010c;
import p069i4.C1012e;
import p069i4.InterfaceC1011d;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1121d;
import p098m2.AbstractC1429c;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p136r2.AbstractC1742g;
import p136r2.AbstractC1743h;
import p136r2.AbstractC1744i;
import p136r2.C1737b;
import p138r4.AbstractC1769e0;
import p138r4.C1760a;
import p138r4.C1763b0;
import p138r4.InterfaceC1772g;
import p138r4.InterfaceC1774h;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p158u2.C1993m;
import p173w3.AbstractC2085a;
import p178x3.C2160e;
import p179x4.C2166d;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements InterfaceC1011d, InterfaceC0516a0, InterfaceC1774h {

    /* renamed from: g */
    public C1012e f3337g;

    /* renamed from: h */
    public InsetDrawable f3338h;

    /* renamed from: i */
    public RippleDrawable f3339i;

    /* renamed from: j */
    public View.OnClickListener f3340j;

    /* renamed from: k */
    public CompoundButton.OnCheckedChangeListener f3341k;

    /* renamed from: l */
    public InterfaceC1772g f3342l;

    /* renamed from: m */
    public boolean f3343m;

    /* renamed from: n */
    public boolean f3344n;

    /* renamed from: o */
    public boolean f3345o;

    /* renamed from: p */
    public boolean f3346p;

    /* renamed from: q */
    public boolean f3347q;

    /* renamed from: r */
    public int f3348r;

    /* renamed from: s */
    public int f3349s;

    /* renamed from: t */
    public CharSequence f3350t;

    /* renamed from: u */
    public final C1010c f3351u;

    /* renamed from: v */
    public boolean f3352v;

    /* renamed from: w */
    public final Rect f3353w;

    /* renamed from: x */
    public final RectF f3354x;

    /* renamed from: y */
    public final C1009b f3355y;

    /* renamed from: z */
    public static final Rect f3336z = new Rect();

    /* renamed from: A */
    public static final int[] f3334A = {R.attr.state_selected};

    /* renamed from: B */
    public static final int[] f3335B = {R.attr.state_checkable};

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f3354x;
        rectF.setEmpty();
        if (m1926d() && this.f3340j != null) {
            C1012e c1012e = this.f3337g;
            Rect bounds = c1012e.getBounds();
            rectF.setEmpty();
            if (c1012e.m2835b0()) {
                float f7 = c1012e.f5666g0 + c1012e.f5665f0 + c1012e.f5651R + c1012e.f5664e0 + c1012e.f5663d0;
                if (AbstractC1429c.m3426a(c1012e) == 0) {
                    float f8 = bounds.right;
                    rectF.right = f8;
                    rectF.left = f8 - f7;
                } else {
                    float f9 = bounds.left;
                    rectF.left = f9;
                    rectF.right = f9 + f7;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i7 = (int) closeIconTouchBounds.left;
        int i8 = (int) closeIconTouchBounds.top;
        int i9 = (int) closeIconTouchBounds.right;
        int i10 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f3353w;
        rect.set(i7, i8, i9, i10);
        return rect;
    }

    private C2166d getTextAppearance() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5673n0.f7546g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z6) {
        if (this.f3345o != z6) {
            this.f3345o = z6;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z6) {
        if (this.f3344n != z6) {
            this.f3344n = z6;
            refreshDrawableState();
        }
    }

    /* renamed from: c */
    public final void m1925c(int i7) {
        this.f3349s = i7;
        if (!this.f3347q) {
            InsetDrawable insetDrawable = this.f3338h;
            if (insetDrawable == null) {
                m1928f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f3338h = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m1928f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i7 - ((int) this.f3337g.f5630C));
        int iMax2 = Math.max(0, i7 - this.f3337g.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f3338h;
            if (insetDrawable2 == null) {
                m1928f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f3338h = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m1928f();
                    return;
                }
                return;
            }
        }
        int i8 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i9 = iMax > 0 ? iMax / 2 : 0;
        if (this.f3338h != null) {
            Rect rect = new Rect();
            this.f3338h.getPadding(rect);
            if (rect.top == i9 && rect.bottom == i9 && rect.left == i8 && rect.right == i8) {
                m1928f();
                return;
            }
        }
        if (getMinHeight() != i7) {
            setMinHeight(i7);
        }
        if (getMinWidth() != i7) {
            setMinWidth(i7);
        }
        this.f3338h = new InsetDrawable((Drawable) this.f3337g, i8, i9, i8, i9);
        m1928f();
    }

    /* renamed from: d */
    public final boolean m1926d() {
        C1012e c1012e = this.f3337g;
        if (c1012e == null) {
            return false;
        }
        Drawable drawable = c1012e.f5648O;
        return (drawable != null ? AbstractC0836a.m2493h0(drawable) : null) != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f3352v ? super.dispatchHoverEvent(motionEvent) : this.f3351u.m1700q(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.f3352v
            if (r0 != 0) goto L9
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        L9:
            i4.c r0 = r9.f3351u
            r0.getClass()
            int r1 = r10.getAction()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1
            r4 = 0
            if (r1 == r3) goto L84
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L6e
            r5 = 66
            if (r1 == r5) goto L57
            switch(r1) {
                case 19: goto L29;
                case 20: goto L29;
                case 21: goto L29;
                case 22: goto L29;
                case 23: goto L57;
                default: goto L28;
            }
        L28:
            goto L84
        L29:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L84
            r7 = 19
            if (r1 == r7) goto L41
            r7 = 21
            if (r1 == r7) goto L3e
            r7 = 22
            if (r1 == r7) goto L43
            r5 = 130(0x82, float:1.82E-43)
            goto L43
        L3e:
            r5 = 17
            goto L43
        L41:
            r5 = 33
        L43:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r4
        L49:
            if (r4 >= r1) goto L55
            boolean r8 = r0.m1704u(r5, r6)
            if (r8 == 0) goto L55
            int r4 = r4 + 1
            r7 = r3
            goto L49
        L55:
            r4 = r7
            goto L84
        L57:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L84
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L84
            int r1 = r0.f2831n
            if (r1 == r2) goto L6c
            r4 = 16
            r0.mo1706w(r1, r4, r6)
        L6c:
            r4 = r3
            goto L84
        L6e:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L7a
            r1 = 2
            boolean r4 = r0.m1704u(r1, r6)
            goto L84
        L7a:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L84
            boolean r4 = r0.m1704u(r3, r6)
        L84:
            if (r4 == 0) goto L8b
            int r0 = r0.f2831n
            if (r0 == r2) goto L8b
            return r3
        L8b:
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i7;
        super.drawableStateChanged();
        C1012e c1012e = this.f3337g;
        boolean zM2812E = false;
        if (c1012e != null && C1012e.m2808C(c1012e.f5648O)) {
            C1012e c1012e2 = this.f3337g;
            ?? IsEnabled = isEnabled();
            int i8 = IsEnabled;
            if (this.f3346p) {
                i8 = IsEnabled + 1;
            }
            int i9 = i8;
            if (this.f3345o) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (this.f3344n) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (isChecked()) {
                i11 = i10 + 1;
            }
            int[] iArr = new int[i11];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i7 = 1;
            } else {
                i7 = 0;
            }
            if (this.f3346p) {
                iArr[i7] = 16842908;
                i7++;
            }
            if (this.f3345o) {
                iArr[i7] = 16843623;
                i7++;
            }
            if (this.f3344n) {
                iArr[i7] = 16842919;
                i7++;
            }
            if (isChecked()) {
                iArr[i7] = 16842913;
            }
            if (!Arrays.equals(c1012e2.f5629B0, iArr)) {
                c1012e2.f5629B0 = iArr;
                if (c1012e2.m2835b0()) {
                    zM2812E = c1012e2.m2812E(c1012e2.getState(), iArr);
                }
            }
        }
        if (zM2812E) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m1927e() {
        C1012e c1012e;
        if (!m1926d() || (c1012e = this.f3337g) == null || !c1012e.f5647N || this.f3340j == null) {
            AbstractC1945z0.m4474p(this, null);
            this.f3352v = false;
        } else {
            AbstractC1945z0.m4474p(this, this.f3351u);
            this.f3352v = true;
        }
    }

    /* renamed from: f */
    public final void m1928f() {
        this.f3339i = new RippleDrawable(AbstractC2207a.m4884c(this.f3337g.f5638G), getBackgroundDrawable(), null);
        this.f3337g.getClass();
        RippleDrawable rippleDrawable = this.f3339i;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, rippleDrawable);
        m1929g();
    }

    /* renamed from: g */
    public final void m1929g() {
        C1012e c1012e;
        if (TextUtils.isEmpty(getText()) || (c1012e = this.f3337g) == null) {
            return;
        }
        int iM2839z = (int) (c1012e.m2839z() + c1012e.f5666g0 + c1012e.f5663d0);
        C1012e c1012e2 = this.f3337g;
        int iM2838y = (int) (c1012e2.m2838y() + c1012e2.f5659Z + c1012e2.f5662c0);
        if (this.f3338h != null) {
            Rect rect = new Rect();
            this.f3338h.getPadding(rect);
            iM2838y += rect.left;
            iM2839z += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1893i0.m4305k(this, iM2838y, paddingTop, iM2839z, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f3350t)) {
            return this.f3350t;
        }
        C1012e c1012e = this.f3337g;
        if (c1012e == null || !c1012e.f5653T) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).f3359j.f7537d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f3338h;
        return insetDrawable == null ? this.f3337g : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5655V;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5656W;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5628B;
        }
        return null;
    }

    public float getChipCornerRadius() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return Math.max(0.0f, c1012e.m2810A());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f3337g;
    }

    public float getChipEndPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5666g0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        C1012e c1012e = this.f3337g;
        if (c1012e == null || (drawable = c1012e.f5643J) == null) {
            return null;
        }
        return AbstractC0836a.m2493h0(drawable);
    }

    public float getChipIconSize() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5645L;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5644K;
        }
        return null;
    }

    public float getChipMinHeight() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5630C;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5659Z;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5634E;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5636F;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        C1012e c1012e = this.f3337g;
        if (c1012e == null || (drawable = c1012e.f5648O) == null) {
            return null;
        }
        return AbstractC0836a.m2493h0(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5652S;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5665f0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5651R;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5664e0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5650Q;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5635E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f3352v) {
            C1010c c1010c = this.f3351u;
            if (c1010c.f2831n == 1 || c1010c.f2830m == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C2160e getHideMotionSpec() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5658Y;
        }
        return null;
    }

    public float getIconEndPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5661b0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5660a0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5638G;
        }
        return null;
    }

    public C0535p getShapeAppearanceModel() {
        return this.f3337g.f2921c.f2902a;
    }

    public C2160e getShowMotionSpec() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5657X;
        }
        return null;
    }

    public float getTextEndPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5663d0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            return c1012e.f5662c0;
        }
        return 0.0f;
    }

    /* renamed from: h */
    public final void m1930h() {
        TextPaint paint = getPaint();
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            paint.drawableState = c1012e.getState();
        }
        C2166d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m4821e(getContext(), paint, this.f3355y);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m30p0(this, this.f3337g);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3334A);
        }
        C1012e c1012e = this.f3337g;
        if (c1012e != null && c1012e.f5653T) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3335B);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z6, int i7, Rect rect) {
        super.onFocusChanged(z6, i7, rect);
        if (this.f3352v) {
            C1010c c1010c = this.f3351u;
            int i8 = c1010c.f2831n;
            if (i8 != Integer.MIN_VALUE) {
                c1010c.m1697n(i8);
            }
            if (z6) {
                c1010c.m1704u(i7, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i7;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        C1012e c1012e = this.f3337g;
        int i8 = 0;
        accessibilityNodeInfo.setCheckable(c1012e != null && c1012e.f5653T);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f3534e) {
                int i9 = 0;
                while (true) {
                    if (i8 >= chipGroup.getChildCount()) {
                        i9 = -1;
                        break;
                    }
                    View childAt = chipGroup.getChildAt(i8);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i8).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    i8++;
                }
                i7 = i9;
            } else {
                i7 = -1;
            }
            Object tag = getTag(com.sekolah.cbt.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) C1993m.m4531a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i7, 1, false, isChecked()).f7993a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i7) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i7);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        if (this.f3348r != i7) {
            this.f3348r = i7;
            m1929g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f3344n
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.f3344n
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.f3340j
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f3352v
            if (r0 == 0) goto L43
            i4.c r0 = r5.f3351u
            r0.m1696B(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f3350t = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3339i) {
            super.setBackground(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3339i) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z6) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2813F(z6);
        }
    }

    public void setCheckableResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2813F(c1012e.f5667h0.getResources().getBoolean(i7));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null) {
            this.f3343m = z6;
        } else if (c1012e.f5653T) {
            super.setChecked(z6);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2814G(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z6) {
        setCheckedIconVisible(z6);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i7) {
        setCheckedIconVisible(i7);
    }

    public void setCheckedIconResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2814G(AbstractC0836a.m2463H(c1012e.f5667h0, i7));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2815H(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2815H(AbstractC1121d.m2981c(c1012e.f5667h0, i7));
        }
    }

    public void setCheckedIconVisible(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2816I(c1012e.f5667h0.getResources().getBoolean(i7));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5628B == colorStateList) {
            return;
        }
        c1012e.f5628B = colorStateList;
        c1012e.onStateChange(c1012e.getState());
    }

    public void setChipBackgroundColorResource(int i7) {
        ColorStateList colorStateListM2981c;
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5628B == (colorStateListM2981c = AbstractC1121d.m2981c(c1012e.f5667h0, i7))) {
            return;
        }
        c1012e.f5628B = colorStateListM2981c;
        c1012e.onStateChange(c1012e.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2817J(f7);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2817J(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setChipDrawable(C1012e c1012e) {
        C1012e c1012e2 = this.f3337g;
        if (c1012e2 != c1012e) {
            if (c1012e2 != null) {
                c1012e2.f5633D0 = new WeakReference(null);
            }
            this.f3337g = c1012e;
            c1012e.f5637F0 = false;
            c1012e.f5633D0 = new WeakReference(this);
            m1925c(this.f3349s);
        }
    }

    public void setChipEndPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5666g0 == f7) {
            return;
        }
        c1012e.f5666g0 = f7;
        c1012e.invalidateSelf();
        c1012e.m2811D();
    }

    public void setChipEndPaddingResource(int i7) throws Resources.NotFoundException {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float dimension = c1012e.f5667h0.getResources().getDimension(i7);
            if (c1012e.f5666g0 != dimension) {
                c1012e.f5666g0 = dimension;
                c1012e.invalidateSelf();
                c1012e.m2811D();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2818K(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z6) {
        setChipIconVisible(z6);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i7) {
        setChipIconVisible(i7);
    }

    public void setChipIconResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2818K(AbstractC0836a.m2463H(c1012e.f5667h0, i7));
        }
    }

    public void setChipIconSize(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2819L(f7);
        }
    }

    public void setChipIconSizeResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2819L(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2820M(colorStateList);
        }
    }

    public void setChipIconTintResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2820M(AbstractC1121d.m2981c(c1012e.f5667h0, i7));
        }
    }

    public void setChipIconVisible(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2821N(c1012e.f5667h0.getResources().getBoolean(i7));
        }
    }

    public void setChipMinHeight(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5630C == f7) {
            return;
        }
        c1012e.f5630C = f7;
        c1012e.invalidateSelf();
        c1012e.m2811D();
    }

    public void setChipMinHeightResource(int i7) throws Resources.NotFoundException {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float dimension = c1012e.f5667h0.getResources().getDimension(i7);
            if (c1012e.f5630C != dimension) {
                c1012e.f5630C = dimension;
                c1012e.invalidateSelf();
                c1012e.m2811D();
            }
        }
    }

    public void setChipStartPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5659Z == f7) {
            return;
        }
        c1012e.f5659Z = f7;
        c1012e.invalidateSelf();
        c1012e.m2811D();
    }

    public void setChipStartPaddingResource(int i7) throws Resources.NotFoundException {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float dimension = c1012e.f5667h0.getResources().getDimension(i7);
            if (c1012e.f5659Z != dimension) {
                c1012e.f5659Z = dimension;
                c1012e.invalidateSelf();
                c1012e.m2811D();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2822O(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2822O(AbstractC1121d.m2981c(c1012e.f5667h0, i7));
        }
    }

    public void setChipStrokeWidth(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2823P(f7);
        }
    }

    public void setChipStrokeWidthResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2823P(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i7) {
        setText(getResources().getString(i7));
    }

    public void setCloseIcon(Drawable drawable) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2824Q(drawable);
        }
        m1927e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5652S == charSequence) {
            return;
        }
        String str = C1737b.f7438b;
        Locale locale = Locale.getDefault();
        int i7 = AbstractC1744i.f7452a;
        C1737b c1737b = AbstractC1743h.m4045a(locale) == 1 ? C1737b.f7441e : C1737b.f7440d;
        c1737b.getClass();
        C0725b c0725b = AbstractC1742g.f7448a;
        c1012e.f5652S = c1737b.m4041c(charSequence);
        c1012e.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z6) {
        setCloseIconVisible(z6);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i7) {
        setCloseIconVisible(i7);
    }

    public void setCloseIconEndPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2825R(f7);
        }
    }

    public void setCloseIconEndPaddingResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2825R(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2824Q(AbstractC0836a.m2463H(c1012e.f5667h0, i7));
        }
        m1927e();
    }

    public void setCloseIconSize(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2826S(f7);
        }
    }

    public void setCloseIconSizeResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2826S(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconStartPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2827T(f7);
        }
    }

    public void setCloseIconStartPaddingResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2827T(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2828U(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2828U(AbstractC1121d.m2981c(c1012e.f5667h0, i7));
        }
    }

    public void setCloseIconVisible(int i7) {
        setCloseIconVisible(getResources().getBoolean(i7));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i8, i9, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i7, i8, i9, i10);
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m1757l(f7);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f3337g == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5635E0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z6) {
        this.f3347q = z6;
        m1925c(this.f3349s);
    }

    @Override // android.widget.TextView
    public void setGravity(int i7) {
        if (i7 != 8388627) {
            return;
        }
        super.setGravity(i7);
    }

    public void setHideMotionSpec(C2160e c2160e) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5658Y = c2160e;
        }
    }

    public void setHideMotionSpecResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5658Y = C2160e.m4808b(c1012e.f5667h0, i7);
        }
    }

    public void setIconEndPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2830W(f7);
        }
    }

    public void setIconEndPaddingResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2830W(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    public void setIconStartPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2831X(f7);
        }
    }

    public void setIconStartPaddingResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2831X(c1012e.f5667h0.getResources().getDimension(i7));
        }
    }

    @Override // p138r4.InterfaceC1774h
    public void setInternalOnCheckedChangeListener(InterfaceC1772g interfaceC1772g) {
        this.f3342l = interfaceC1772g;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        if (this.f3337g == null) {
            return;
        }
        super.setLayoutDirection(i7);
    }

    @Override // android.widget.TextView
    public void setLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i7) {
        super.setMaxWidth(i7);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5639G0 = i7;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i7);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f3341k = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f3340j = onClickListener;
        m1927e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2832Y(colorStateList);
        }
        this.f3337g.getClass();
        m1928f();
    }

    public void setRippleColorResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2832Y(AbstractC1121d.m2981c(c1012e.f5667h0, i7));
            this.f3337g.getClass();
            m1928f();
        }
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        this.f3337g.setShapeAppearanceModel(c0535p);
    }

    public void setShowMotionSpec(C2160e c2160e) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5657X = c2160e;
        }
    }

    public void setShowMotionSpecResource(int i7) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5657X = C2160e.m4808b(c1012e.f5667h0, i7);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z6) {
        if (!z6) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z6);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        super.setText(c1012e.f5637F0 ? null : charSequence, bufferType);
        C1012e c1012e2 = this.f3337g;
        if (c1012e2 == null || TextUtils.equals(c1012e2.f5640H, charSequence)) {
            return;
        }
        c1012e2.f5640H = charSequence;
        c1012e2.f5673n0.f7544e = true;
        c1012e2.invalidateSelf();
        c1012e2.m2811D();
    }

    public void setTextAppearance(C2166d c2166d) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.f5673n0.m4058c(c2166d, c1012e.f5667h0);
        }
        m1930h();
    }

    public void setTextAppearanceResource(int i7) {
        setTextAppearance(getContext(), i7);
    }

    public void setTextEndPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5663d0 == f7) {
            return;
        }
        c1012e.f5663d0 = f7;
        c1012e.invalidateSelf();
        c1012e.m2811D();
    }

    public void setTextEndPaddingResource(int i7) throws Resources.NotFoundException {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float dimension = c1012e.f5667h0.getResources().getDimension(i7);
            if (c1012e.f5663d0 != dimension) {
                c1012e.f5663d0 = dimension;
                c1012e.invalidateSelf();
                c1012e.m2811D();
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i7, float f7) {
        super.setTextSize(i7, f7);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float fApplyDimension = TypedValue.applyDimension(i7, f7, getResources().getDisplayMetrics());
            C1763b0 c1763b0 = c1012e.f5673n0;
            C2166d c2166d = c1763b0.f7546g;
            if (c2166d != null) {
                c2166d.f8764k = fApplyDimension;
                c1763b0.f7540a.setTextSize(fApplyDimension);
                c1012e.mo1746a();
            }
        }
        m1930h();
    }

    public void setTextStartPadding(float f7) {
        C1012e c1012e = this.f3337g;
        if (c1012e == null || c1012e.f5662c0 == f7) {
            return;
        }
        c1012e.f5662c0 = f7;
        c1012e.invalidateSelf();
        c1012e.m2811D();
    }

    public void setTextStartPaddingResource(int i7) throws Resources.NotFoundException {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            float dimension = c1012e.f5667h0.getResources().getDimension(i7);
            if (c1012e.f5662c0 != dimension) {
                c1012e.f5662c0 = dimension;
                c1012e.invalidateSelf();
                c1012e.m2811D();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z6) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2829V(z6);
        }
        m1927e();
    }

    public Chip(Context context, AttributeSet attributeSet, int i7) {
        int resourceId;
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i7);
        this.f3353w = new Rect();
        this.f3354x = new RectF();
        this.f3355y = new C1009b(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        C1012e c1012e = new C1012e(context2, attributeSet, i7);
        Context context3 = c1012e.f5667h0;
        int[] iArr = AbstractC2085a.f8275j;
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context3, attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        c1012e.f5641H0 = typedArrayM4092m.hasValue(37);
        Context context4 = c1012e.f5667h0;
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context4, typedArrayM4092m, 24);
        if (c1012e.f5626A != colorStateListM3792v) {
            c1012e.f5626A = colorStateListM3792v;
            c1012e.onStateChange(c1012e.getState());
        }
        ColorStateList colorStateListM3792v2 = AbstractC1593j.m3792v(context4, typedArrayM4092m, 11);
        if (c1012e.f5628B != colorStateListM3792v2) {
            c1012e.f5628B = colorStateListM3792v2;
            c1012e.onStateChange(c1012e.getState());
        }
        float dimension = typedArrayM4092m.getDimension(19, 0.0f);
        if (c1012e.f5630C != dimension) {
            c1012e.f5630C = dimension;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        if (typedArrayM4092m.hasValue(12)) {
            c1012e.m2817J(typedArrayM4092m.getDimension(12, 0.0f));
        }
        c1012e.m2822O(AbstractC1593j.m3792v(context4, typedArrayM4092m, 22));
        c1012e.m2823P(typedArrayM4092m.getDimension(23, 0.0f));
        c1012e.m2832Y(AbstractC1593j.m3792v(context4, typedArrayM4092m, 36));
        CharSequence text = typedArrayM4092m.getText(5);
        text = text == null ? HttpUrl.FRAGMENT_ENCODE_SET : text;
        boolean zEquals = TextUtils.equals(c1012e.f5640H, text);
        C1763b0 c1763b0 = c1012e.f5673n0;
        if (!zEquals) {
            c1012e.f5640H = text;
            c1763b0.f7544e = true;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        C2166d c2166d = (!typedArrayM4092m.hasValue(0) || (resourceId = typedArrayM4092m.getResourceId(0, 0)) == 0) ? null : new C2166d(context4, resourceId);
        c2166d.f8764k = typedArrayM4092m.getDimension(1, c2166d.f8764k);
        c1763b0.m4058c(c2166d, context4);
        int i8 = typedArrayM4092m.getInt(3, 0);
        int i9 = 2;
        if (i8 == 1) {
            c1012e.f5635E0 = TextUtils.TruncateAt.START;
        } else if (i8 == 2) {
            c1012e.f5635E0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i8 == 3) {
            c1012e.f5635E0 = TextUtils.TruncateAt.END;
        }
        c1012e.m2821N(typedArrayM4092m.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            c1012e.m2821N(typedArrayM4092m.getBoolean(15, false));
        }
        c1012e.m2818K(AbstractC1593j.m3796z(context4, typedArrayM4092m, 14));
        if (typedArrayM4092m.hasValue(17)) {
            c1012e.m2820M(AbstractC1593j.m3792v(context4, typedArrayM4092m, 17));
        }
        c1012e.m2819L(typedArrayM4092m.getDimension(16, -1.0f));
        c1012e.m2829V(typedArrayM4092m.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            c1012e.m2829V(typedArrayM4092m.getBoolean(26, false));
        }
        c1012e.m2824Q(AbstractC1593j.m3796z(context4, typedArrayM4092m, 25));
        c1012e.m2828U(AbstractC1593j.m3792v(context4, typedArrayM4092m, 30));
        c1012e.m2826S(typedArrayM4092m.getDimension(28, 0.0f));
        c1012e.m2813F(typedArrayM4092m.getBoolean(6, false));
        c1012e.m2816I(typedArrayM4092m.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            c1012e.m2816I(typedArrayM4092m.getBoolean(8, false));
        }
        c1012e.m2814G(AbstractC1593j.m3796z(context4, typedArrayM4092m, 7));
        if (typedArrayM4092m.hasValue(9)) {
            c1012e.m2815H(AbstractC1593j.m3792v(context4, typedArrayM4092m, 9));
        }
        c1012e.f5657X = C2160e.m4807a(context4, typedArrayM4092m, 39);
        c1012e.f5658Y = C2160e.m4807a(context4, typedArrayM4092m, 33);
        float dimension2 = typedArrayM4092m.getDimension(21, 0.0f);
        if (c1012e.f5659Z != dimension2) {
            c1012e.f5659Z = dimension2;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        c1012e.m2831X(typedArrayM4092m.getDimension(35, 0.0f));
        c1012e.m2830W(typedArrayM4092m.getDimension(34, 0.0f));
        float dimension3 = typedArrayM4092m.getDimension(41, 0.0f);
        if (c1012e.f5662c0 != dimension3) {
            c1012e.f5662c0 = dimension3;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        float dimension4 = typedArrayM4092m.getDimension(40, 0.0f);
        if (c1012e.f5663d0 != dimension4) {
            c1012e.f5663d0 = dimension4;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        c1012e.m2827T(typedArrayM4092m.getDimension(29, 0.0f));
        c1012e.m2825R(typedArrayM4092m.getDimension(27, 0.0f));
        float dimension5 = typedArrayM4092m.getDimension(13, 0.0f);
        if (c1012e.f5666g0 != dimension5) {
            c1012e.f5666g0 = dimension5;
            c1012e.invalidateSelf();
            c1012e.m2811D();
        }
        c1012e.f5639G0 = typedArrayM4092m.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayM4092m.recycle();
        AbstractC1769e0.m4082c(context2, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action);
        this.f3347q = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f3349s = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(AbstractC1769e0.m4086g(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(c1012e);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        c1012e.m1757l(AbstractC1909n0.m4346i(this));
        AbstractC1769e0.m4082c(context2, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f3351u = new C1010c(this, this);
        m1927e();
        if (!zHasValue) {
            setOutlineProvider(new C0520c0(i9, this));
        }
        setChecked(this.f3343m);
        setText(c1012e.f5640H);
        setEllipsize(c1012e.f5635E0);
        m1930h();
        if (!this.f3337g.f5637F0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m1929g();
        if (this.f3347q) {
            setMinHeight(this.f3349s);
        }
        this.f3348r = AbstractC1893i0.m4298d(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i4.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                Chip chip = this.f5620a;
                InterfaceC1772g interfaceC1772g = chip.f3342l;
                if (interfaceC1772g != null) {
                    C1760a c1760a = (C1760a) ((C1732b) interfaceC1772g).f7427d;
                    if (!z6 ? c1760a.m4055e(chip, c1760a.f7538e) : c1760a.m4051a(chip)) {
                        c1760a.m4054d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f3341k;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z6);
                }
            }
        });
    }

    public void setCheckedIconVisible(boolean z6) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2816I(z6);
        }
    }

    public void setChipIconVisible(boolean z6) {
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            c1012e.m2821N(z6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            Context context2 = c1012e.f5667h0;
            c1012e.f5673n0.m4058c(new C2166d(context2, i7), context2);
        }
        m1930h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i7) {
        super.setTextAppearance(i7);
        C1012e c1012e = this.f3337g;
        if (c1012e != null) {
            Context context = c1012e.f5667h0;
            c1012e.f5673n0.m4058c(new C2166d(context, i7), context);
        }
        m1930h();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i7) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
