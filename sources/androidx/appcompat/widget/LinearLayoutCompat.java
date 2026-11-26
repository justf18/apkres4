package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.emoji2.text.C0241u;
import p032e.AbstractC0735a;
import p087l.AbstractC1309r3;
import p087l.C1307r1;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: c */
    public boolean f377c;

    /* renamed from: d */
    public int f378d;

    /* renamed from: e */
    public int f379e;

    /* renamed from: f */
    public int f380f;

    /* renamed from: g */
    public int f381g;

    /* renamed from: h */
    public int f382h;

    /* renamed from: i */
    public float f383i;

    /* renamed from: j */
    public boolean f384j;

    /* renamed from: k */
    public int[] f385k;

    /* renamed from: l */
    public int[] f386l;

    /* renamed from: m */
    public Drawable f387m;

    /* renamed from: n */
    public int f388n;

    /* renamed from: o */
    public int f389o;

    /* renamed from: p */
    public int f390p;

    /* renamed from: q */
    public int f391q;

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1307r1;
    }

    /* renamed from: d */
    public final void m223d(Canvas canvas, int i7) {
        this.f387m.setBounds(getPaddingLeft() + this.f391q, i7, (getWidth() - getPaddingRight()) - this.f391q, this.f389o + i7);
        this.f387m.draw(canvas);
    }

    /* renamed from: e */
    public final void m224e(Canvas canvas, int i7) {
        this.f387m.setBounds(i7, getPaddingTop() + this.f391q, this.f388n + i7, (getHeight() - getPaddingBottom()) - this.f391q);
        this.f387m.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C1307r1 generateDefaultLayoutParams() {
        int i7 = this.f380f;
        if (i7 == 0) {
            return new C1307r1(-2, -2);
        }
        if (i7 == 1) {
            return new C1307r1(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1307r1 generateLayoutParams(AttributeSet attributeSet) {
        return new C1307r1(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i7;
        if (this.f378d < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i8 = this.f378d;
        if (childCount <= i8) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i8);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f378d == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f379e;
        if (this.f380f == 1 && (i7 = this.f381g & 112) != 48) {
            if (i7 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f382h) / 2;
            } else if (i7 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f382h;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C1307r1) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f378d;
    }

    public Drawable getDividerDrawable() {
        return this.f387m;
    }

    public int getDividerPadding() {
        return this.f391q;
    }

    public int getDividerWidth() {
        return this.f388n;
    }

    public int getGravity() {
        return this.f381g;
    }

    public int getOrientation() {
        return this.f380f;
    }

    public int getShowDividers() {
        return this.f390p;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f383i;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1307r1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1307r1(layoutParams);
    }

    /* renamed from: i */
    public final boolean m225i(int i7) {
        if (i7 == 0) {
            return (this.f390p & 1) != 0;
        }
        if (i7 == getChildCount()) {
            return (this.f390p & 4) != 0;
        }
        if ((this.f390p & 2) != 0) {
            for (int i8 = i7 - 1; i8 >= 0; i8--) {
                if (getChildAt(i8).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i7;
        if (this.f387m == null) {
            return;
        }
        int i8 = 0;
        if (this.f380f == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i8 < virtualChildCount) {
                View childAt = getChildAt(i8);
                if (childAt != null && childAt.getVisibility() != 8 && m225i(i8)) {
                    m223d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C1307r1) childAt.getLayoutParams())).topMargin) - this.f389o);
                }
                i8++;
            }
            if (m225i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                m223d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f389o : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C1307r1) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zM3219a = AbstractC1309r3.m3219a(this);
        while (i8 < virtualChildCount2) {
            View childAt3 = getChildAt(i8);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m225i(i8)) {
                C1307r1 c1307r1 = (C1307r1) childAt3.getLayoutParams();
                m224e(canvas, zM3219a ? childAt3.getRight() + ((LinearLayout.LayoutParams) c1307r1).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c1307r1).leftMargin) - this.f388n);
            }
            i8++;
        }
        if (m225i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C1307r1 c1307r12 = (C1307r1) childAt4.getLayoutParams();
                if (zM3219a) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c1307r12).leftMargin;
                    i7 = this.f388n;
                    right = left - i7;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c1307r12).rightMargin;
                }
            } else if (zM3219a) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i7 = this.f388n;
                right = left - i7;
            }
            m224e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z6) {
        this.f377c = z6;
    }

    public void setBaselineAlignedChildIndex(int i7) {
        if (i7 >= 0 && i7 < getChildCount()) {
            this.f378d = i7;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f387m) {
            return;
        }
        this.f387m = drawable;
        if (drawable != null) {
            this.f388n = drawable.getIntrinsicWidth();
            this.f389o = drawable.getIntrinsicHeight();
        } else {
            this.f388n = 0;
            this.f389o = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i7) {
        this.f391q = i7;
    }

    public void setGravity(int i7) {
        if (this.f381g != i7) {
            if ((8388615 & i7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            this.f381g = i7;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i7) {
        int i8 = i7 & 8388615;
        int i9 = this.f381g;
        if ((8388615 & i9) != i8) {
            this.f381g = i8 | ((-8388616) & i9);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z6) {
        this.f384j = z6;
    }

    public void setOrientation(int i7) {
        if (this.f380f != i7) {
            this.f380f = i7;
            requestLayout();
        }
    }

    public void setShowDividers(int i7) {
        if (i7 != this.f390p) {
            requestLayout();
        }
        this.f390p = i7;
    }

    public void setVerticalGravity(int i7) {
        int i8 = i7 & 112;
        int i9 = this.f381g;
        if ((i9 & 112) != i8) {
            this.f381g = i8 | (i9 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f7) {
        this.f383i = Math.max(0.0f, f7);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f377c = true;
        this.f378d = -1;
        this.f379e = 0;
        this.f381g = 8388659;
        int[] iArr = AbstractC0735a.f4726p;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        AbstractC1945z0.m4473o(this, context, iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        int i8 = typedArray.getInt(1, -1);
        if (i8 >= 0) {
            setOrientation(i8);
        }
        int i9 = typedArray.getInt(0, -1);
        if (i9 >= 0) {
            setGravity(i9);
        }
        boolean z6 = typedArray.getBoolean(2, true);
        if (!z6) {
            setBaselineAligned(z6);
        }
        this.f383i = typedArray.getFloat(4, -1.0f);
        this.f378d = typedArray.getInt(3, -1);
        this.f384j = typedArray.getBoolean(7, false);
        setDividerDrawable(c0241uM845P.m847A(5));
        this.f390p = typedArray.getInt(8, 0);
        this.f391q = typedArray.getDimensionPixelSize(6, 0);
        c0241uM845P.m863S();
    }
}
