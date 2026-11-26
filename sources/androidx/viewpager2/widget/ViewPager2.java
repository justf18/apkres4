package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.emoji2.text.C0245y;
import androidx.emoji2.text.RunnableC0230j;
import androidx.recyclerview.widget.AbstractC0356f0;
import androidx.recyclerview.widget.AbstractC0374l0;
import androidx.recyclerview.widget.AbstractC0386p0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p016c.C0546a;
import p134r.C1732b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p159u3.AbstractC2006a;
import p166v3.C2031b;
import p166v3.C2032c;
import p166v3.C2033d;
import p166v3.C2034e;
import p166v3.C2035f;
import p166v3.C2036g;
import p166v3.C2037h;
import p166v3.C2041l;
import p166v3.C2042m;
import p166v3.C2043n;
import p166v3.InterfaceC2040k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: c */
    public final Rect f2292c;

    /* renamed from: d */
    public final Rect f2293d;

    /* renamed from: e */
    public final C2035f f2294e;

    /* renamed from: f */
    public int f2295f;

    /* renamed from: g */
    public boolean f2296g;

    /* renamed from: h */
    public final C2034e f2297h;

    /* renamed from: i */
    public C2037h f2298i;

    /* renamed from: j */
    public int f2299j;

    /* renamed from: k */
    public Parcelable f2300k;

    /* renamed from: l */
    public C2042m f2301l;

    /* renamed from: m */
    public C2041l f2302m;

    /* renamed from: n */
    public C2033d f2303n;

    /* renamed from: o */
    public C2035f f2304o;

    /* renamed from: p */
    public C1732b f2305p;

    /* renamed from: q */
    public C2031b f2306q;

    /* renamed from: r */
    public AbstractC0374l0 f2307r;

    /* renamed from: s */
    public boolean f2308s;

    /* renamed from: t */
    public boolean f2309t;

    /* renamed from: u */
    public int f2310u;

    /* renamed from: v */
    public C0245y f2311v;

    public ViewPager2(Context context) {
        super(context);
        this.f2292c = new Rect();
        this.f2293d = new Rect();
        this.f2294e = new C2035f();
        this.f2296g = false;
        this.f2297h = new C2034e(0, this);
        this.f2299j = -1;
        this.f2307r = null;
        this.f2308s = false;
        this.f2309t = true;
        this.f2310u = -1;
        m1412a(context, null);
    }

    /* renamed from: a */
    public final void m1412a(Context context, AttributeSet attributeSet) {
        this.f2311v = new C0245y(this);
        C2042m c2042m = new C2042m(this, context);
        this.f2301l = c2042m;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        c2042m.setId(AbstractC1893i0.m4295a());
        this.f2301l.setDescendantFocusability(131072);
        C2037h c2037h = new C2037h(this);
        this.f2298i = c2037h;
        this.f2301l.setLayoutManager(c2037h);
        int i7 = 1;
        this.f2301l.setScrollingTouchSlop(1);
        int[] iArr = AbstractC2006a.f7998a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        int i8 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f2301l.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            C2042m c2042m2 = this.f2301l;
            C2036g c2036g = new C2036g();
            if (c2042m2.f1844C == null) {
                c2042m2.f1844C = new ArrayList();
            }
            c2042m2.f1844C.add(c2036g);
            C2033d c2033d = new C2033d(this);
            this.f2303n = c2033d;
            this.f2305p = new C1732b(12, c2033d);
            C2041l c2041l = new C2041l(this);
            this.f2302m = c2041l;
            c2041l.m1253a(this.f2301l);
            this.f2301l.m1176h(this.f2303n);
            C2035f c2035f = new C2035f();
            this.f2304o = c2035f;
            this.f2303n.f8070a = c2035f;
            C2035f c2035f2 = new C2035f(this, i8);
            C2035f c2035f3 = new C2035f(this, i7);
            ((ArrayList) c2035f.f8085b).add(c2035f2);
            ((ArrayList) this.f2304o.f8085b).add(c2035f3);
            C0245y c0245y = this.f2311v;
            C2042m c2042m3 = this.f2301l;
            c0245y.getClass();
            AbstractC1889h0.m4288s(c2042m3, 2);
            c0245y.f1465e = new C2034e(i7, c0245y);
            ViewPager2 viewPager2 = (ViewPager2) c0245y.f1466f;
            if (AbstractC1889h0.m4272c(viewPager2) == 0) {
                AbstractC1889h0.m4288s(viewPager2, 1);
            }
            ((ArrayList) this.f2304o.f8085b).add(this.f2294e);
            C2031b c2031b = new C2031b();
            this.f2306q = c2031b;
            ((ArrayList) this.f2304o.f8085b).add(c2031b);
            C2042m c2042m4 = this.f2301l;
            attachViewToParent(c2042m4, 0, c2042m4.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m1413b() {
        AbstractC0356f0 adapter;
        if (this.f2299j == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f2300k != null) {
            this.f2300k = null;
        }
        int iMax = Math.max(0, Math.min(this.f2299j, adapter.getItemCount() - 1));
        this.f2295f = iMax;
        this.f2299j = -1;
        this.f2301l.m1169b0(iMax);
        this.f2311v.m894c();
    }

    /* renamed from: c */
    public final void m1414c(int i7, boolean z6) {
        AbstractC0386p0 abstractC0386p0;
        C2035f c2035f;
        AbstractC0356f0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f2299j != -1) {
                this.f2299j = Math.max(i7, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i7, 0), adapter.getItemCount() - 1);
        int i8 = this.f2295f;
        if (iMin == i8 && this.f2303n.f8075f == 0) {
            return;
        }
        if (iMin == i8 && z6) {
            return;
        }
        double d7 = i8;
        this.f2295f = iMin;
        this.f2311v.m894c();
        C2033d c2033d = this.f2303n;
        if (c2033d.f8075f != 0) {
            c2033d.m4605e();
            C2032c c2032c = c2033d.f8076g;
            d7 = c2032c.f8067a + c2032c.f8068b;
        }
        C2033d c2033d2 = this.f2303n;
        c2033d2.getClass();
        c2033d2.f8074e = z6 ? 2 : 3;
        boolean z7 = c2033d2.f8078i != iMin;
        c2033d2.f8078i = iMin;
        c2033d2.m4603c(2);
        if (z7 && (c2035f = c2033d2.f8070a) != null) {
            c2035f.mo4602c(iMin);
        }
        if (!z6) {
            this.f2301l.m1169b0(iMin);
            return;
        }
        double d8 = iMin;
        if (Math.abs(d8 - d7) > 3.0d) {
            this.f2301l.m1169b0(d8 > d7 ? iMin - 3 : iMin + 3);
            C2042m c2042m = this.f2301l;
            c2042m.post(new RunnableC0230j(iMin, c2042m));
        } else {
            C2042m c2042m2 = this.f2301l;
            if (c2042m2.f1909x || (abstractC0386p0 = c2042m2.f1891o) == null) {
                return;
            }
            abstractC0386p0.mo1136x0(c2042m2, iMin);
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return this.f2301l.canScrollHorizontally(i7);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        return this.f2301l.canScrollVertically(i7);
    }

    /* renamed from: d */
    public final void m1415d() {
        C2041l c2041l = this.f2302m;
        if (c2041l == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo1255e = c2041l.mo1255e(this.f2298i);
        if (viewMo1255e == null) {
            return;
        }
        this.f2298i.getClass();
        int iM1337F = AbstractC0386p0.m1337F(viewMo1255e);
        if (iM1337F != this.f2295f && getScrollState() == 0) {
            this.f2304o.mo4602c(iM1337F);
        }
        this.f2296g = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof C2043n) {
            int i7 = ((C2043n) parcelable).f8091c;
            sparseArray.put(this.f2301l.getId(), sparseArray.get(i7));
            sparseArray.remove(i7);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m1413b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f2311v.getClass();
        this.f2311v.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public AbstractC0356f0 getAdapter() {
        return this.f2301l.getAdapter();
    }

    public int getCurrentItem() {
        return this.f2295f;
    }

    public int getItemDecorationCount() {
        return this.f2301l.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2310u;
    }

    public int getOrientation() {
        return this.f2298i.f1828p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        C2042m c2042m = this.f2301l;
        if (getOrientation() == 0) {
            height = c2042m.getWidth() - c2042m.getPaddingLeft();
            paddingBottom = c2042m.getPaddingRight();
        } else {
            height = c2042m.getHeight() - c2042m.getPaddingTop();
            paddingBottom = c2042m.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2303n.f8075f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f2311v.f1466f;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 0;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C0546a.m1788a(itemCount, itemCount2, 0).f3012a);
        AbstractC0356f0 adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.f2309t) {
            return;
        }
        if (viewPager2.f2295f > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.f2295f < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int measuredWidth = this.f2301l.getMeasuredWidth();
        int measuredHeight = this.f2301l.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f2292c;
        rect.left = paddingLeft;
        rect.right = (i9 - i7) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i10 - i8) - getPaddingBottom();
        Rect rect2 = this.f2293d;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f2301l.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f2296g) {
            m1415d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        measureChild(this.f2301l, i7, i8);
        int measuredWidth = this.f2301l.getMeasuredWidth();
        int measuredHeight = this.f2301l.getMeasuredHeight();
        int measuredState = this.f2301l.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i7, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i8, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2043n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2043n c2043n = (C2043n) parcelable;
        super.onRestoreInstanceState(c2043n.getSuperState());
        this.f2299j = c2043n.f8092d;
        this.f2300k = c2043n.f8093e;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C2043n c2043n = new C2043n(super.onSaveInstanceState());
        c2043n.f8091c = this.f2301l.getId();
        int i7 = this.f2299j;
        if (i7 == -1) {
            i7 = this.f2295f;
        }
        c2043n.f8092d = i7;
        Parcelable parcelable = this.f2300k;
        if (parcelable != null) {
            c2043n.f8093e = parcelable;
            return c2043n;
        }
        this.f2301l.getAdapter();
        return c2043n;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i7, Bundle bundle) {
        this.f2311v.getClass();
        if (i7 != 8192 && i7 != 4096) {
            return super.performAccessibilityAction(i7, bundle);
        }
        C0245y c0245y = this.f2311v;
        ViewPager2 viewPager2 = (ViewPager2) c0245y.f1466f;
        if (i7 != 8192 && i7 != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i7 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        ViewPager2 viewPager22 = (ViewPager2) c0245y.f1466f;
        if (viewPager22.f2309t) {
            viewPager22.m1414c(currentItem, true);
        }
        return true;
    }

    public void setAdapter(AbstractC0356f0 abstractC0356f0) {
        AbstractC0356f0 adapter = this.f2301l.getAdapter();
        C0245y c0245y = this.f2311v;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((C2034e) c0245y.f1465e);
        } else {
            c0245y.getClass();
        }
        C2034e c2034e = this.f2297h;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(c2034e);
        }
        this.f2301l.setAdapter(abstractC0356f0);
        this.f2295f = 0;
        m1413b();
        C0245y c0245y2 = this.f2311v;
        c0245y2.m894c();
        if (abstractC0356f0 != null) {
            abstractC0356f0.registerAdapterDataObserver((C2034e) c0245y2.f1465e);
        }
        if (abstractC0356f0 != null) {
            abstractC0356f0.registerAdapterDataObserver(c2034e);
        }
    }

    public void setCurrentItem(int i7) {
        setCurrentItem(i7, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        super.setLayoutDirection(i7);
        this.f2311v.m894c();
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1 && i7 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2310u = i7;
        this.f2301l.requestLayout();
    }

    public void setOrientation(int i7) {
        this.f2298i.m1120a1(i7);
        this.f2311v.m894c();
    }

    public void setPageTransformer(InterfaceC2040k interfaceC2040k) {
        if (interfaceC2040k != null) {
            if (!this.f2308s) {
                this.f2307r = this.f2301l.getItemAnimator();
                this.f2308s = true;
            }
            this.f2301l.setItemAnimator(null);
        } else if (this.f2308s) {
            this.f2301l.setItemAnimator(this.f2307r);
            this.f2307r = null;
            this.f2308s = false;
        }
        this.f2306q.getClass();
        if (interfaceC2040k == null) {
            return;
        }
        this.f2306q.getClass();
        this.f2306q.getClass();
    }

    public void setUserInputEnabled(boolean z6) {
        this.f2309t = z6;
        this.f2311v.m894c();
    }

    public void setCurrentItem(int i7, boolean z6) {
        Object obj = this.f2305p.f7427d;
        m1414c(i7, z6);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2292c = new Rect();
        this.f2293d = new Rect();
        this.f2294e = new C2035f();
        this.f2296g = false;
        this.f2297h = new C2034e(0, this);
        this.f2299j = -1;
        this.f2307r = null;
        this.f2308s = false;
        this.f2309t = true;
        this.f2310u = -1;
        m1412a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2292c = new Rect();
        this.f2293d = new Rect();
        this.f2294e = new C2035f();
        this.f2296g = false;
        this.f2297h = new C2034e(0, this);
        this.f2299j = -1;
        this.f2307r = null;
        this.f2308s = false;
        this.f2309t = true;
        this.f2310u = -1;
        m1412a(context, attributeSet);
    }
}
