package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.activity.RunnableC0071k;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.recyclerview.widget.C0385p;
import androidx.recyclerview.widget.InterpolatorC0350d0;
import com.google.android.material.datepicker.C0586j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import p075j2.AbstractC1119b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p152t3.AbstractC1947a;
import p152t3.C1952f;
import p152t3.C1953g;
import p152t3.C1957k;
import p152t3.InterfaceC1951e;
import p152t3.InterfaceC1954h;
import p152t3.InterfaceC1955i;
import p152t3.InterfaceC1956j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: M */
    public static final int[] f2253M = {R.attr.layout_gravity};

    /* renamed from: N */
    public static final InterpolatorC0350d0 f2254N = new InterpolatorC0350d0(2);

    /* renamed from: O */
    public static final C0385p f2255O = new C0385p(5);

    /* renamed from: A */
    public EdgeEffect f2256A;

    /* renamed from: B */
    public boolean f2257B;

    /* renamed from: C */
    public boolean f2258C;

    /* renamed from: D */
    public int f2259D;

    /* renamed from: E */
    public ArrayList f2260E;

    /* renamed from: F */
    public InterfaceC1955i f2261F;

    /* renamed from: G */
    public InterfaceC1955i f2262G;

    /* renamed from: H */
    public ArrayList f2263H;

    /* renamed from: I */
    public int f2264I;

    /* renamed from: J */
    public ArrayList f2265J;

    /* renamed from: K */
    public final RunnableC0071k f2266K;

    /* renamed from: L */
    public int f2267L;

    /* renamed from: c */
    public final ArrayList f2268c;

    /* renamed from: d */
    public final C1952f f2269d;

    /* renamed from: e */
    public final Rect f2270e;

    /* renamed from: f */
    public Scroller f2271f;

    /* renamed from: g */
    public int f2272g;

    /* renamed from: h */
    public Drawable f2273h;

    /* renamed from: i */
    public final float f2274i;

    /* renamed from: j */
    public final float f2275j;

    /* renamed from: k */
    public int f2276k;

    /* renamed from: l */
    public boolean f2277l;

    /* renamed from: m */
    public boolean f2278m;

    /* renamed from: n */
    public int f2279n;

    /* renamed from: o */
    public boolean f2280o;

    /* renamed from: p */
    public boolean f2281p;

    /* renamed from: q */
    public int f2282q;

    /* renamed from: r */
    public int f2283r;

    /* renamed from: s */
    public int f2284s;

    /* renamed from: t */
    public float f2285t;

    /* renamed from: u */
    public float f2286u;

    /* renamed from: v */
    public float f2287v;

    /* renamed from: w */
    public int f2288w;

    /* renamed from: x */
    public VelocityTracker f2289x;

    /* renamed from: y */
    public int f2290y;

    /* renamed from: z */
    public EdgeEffect f2291z;

    public ViewPager(Context context) {
        super(context);
        this.f2268c = new ArrayList();
        this.f2269d = new C1952f();
        this.f2270e = new Rect();
        this.f2274i = -3.4028235E38f;
        this.f2275j = Float.MAX_VALUE;
        this.f2279n = 1;
        this.f2288w = -1;
        this.f2257B = true;
        this.f2266K = new RunnableC0071k(8, this);
        this.f2267L = 0;
        m1407g();
    }

    /* renamed from: b */
    public static boolean m1401b(int i7, int i8, int i9, View view, boolean z6) {
        int i10;
        if (!(view instanceof ViewGroup)) {
            return z6 ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i11 = i8 + scrollX;
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && (i10 = i9 + scrollY) >= childAt.getTop() && i10 < childAt.getBottom() && m1401b(i7, i11 - childAt.getLeft(), i10 - childAt.getTop(), childAt, true)) {
                break;
            }
        }
        if (z6 || !view.canScrollHorizontally(-i7)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f2278m != z6) {
            this.f2278m = z6;
        }
    }

    /* renamed from: a */
    public final boolean m1402a(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
            }
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        boolean zRequestFocus = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.f2270e;
            if (i7 == 17) {
                int i8 = m1404d(viewFindNextFocus, rect).left;
                int i9 = m1404d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i8 < i9) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            } else if (i7 == 66) {
                int i10 = m1404d(viewFindNextFocus, rect).left;
                int i11 = m1404d(viewFindFocus, rect).left;
                if (viewFindFocus == null || i10 > i11) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                }
            }
        } else if (i7 != 17) {
        }
        if (zRequestFocus) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i7));
        }
        return zRequestFocus;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i7, int i8) {
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                if (getChildAt(i9).getVisibility() == 0) {
                    m1405e();
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i8 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (getChildAt(i7).getVisibility() == 0) {
                m1405e();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        C1953g c1953g = (C1953g) layoutParams;
        boolean z6 = c1953g.f7904a | (view.getClass().getAnnotation(InterfaceC1951e.class) != null);
        c1953g.f7904a = z6;
        if (!this.f2277l) {
            super.addView(view, i7, layoutParams);
        } else {
            if (z6) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            addViewInLayout(view, i7, layoutParams);
        }
    }

    /* renamed from: c */
    public final void m1403c(boolean z6) {
        int i7 = 0;
        boolean z7 = this.f2267L == 2;
        if (z7) {
            setScrollingCacheEnabled(false);
            if (!this.f2271f.isFinished()) {
                this.f2271f.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f2271f.getCurrX();
                int currY = this.f2271f.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m1409i(currX);
                    }
                }
            }
        }
        while (true) {
            ArrayList arrayList = this.f2268c;
            if (i7 >= arrayList.size()) {
                break;
            }
            ((C1952f) arrayList.get(i7)).getClass();
            i7++;
        }
        if (z7) {
            RunnableC0071k runnableC0071k = this.f2266K;
            if (!z6) {
                runnableC0071k.run();
            } else {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4282m(this, runnableC0071k);
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1953g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f2271f.isFinished() || !this.f2271f.computeScrollOffset()) {
            m1403c(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f2271f.getCurrX();
        int currY = this.f2271f.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m1409i(currX)) {
                this.f2271f.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4280k(this);
    }

    /* renamed from: d */
    public final Rect m1404d(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L56
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L3c
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L45
            r3 = 22
            if (r0 == r3) goto L36
            r3 = 61
            if (r0 == r3) goto L20
            goto L3c
        L20:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L2b
            boolean r6 = r5.m1402a(r4)
            goto L52
        L2b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L3c
            boolean r6 = r5.m1402a(r1)
            goto L52
        L36:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L3e
        L3c:
            r6 = r2
            goto L52
        L3e:
            r6 = 66
            boolean r6 = r5.m1402a(r6)
            goto L52
        L45:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L4c
            goto L3c
        L4c:
            r6 = 17
            boolean r6 = r5.m1402a(r6)
        L52:
            if (r6 == 0) goto L55
            goto L56
        L55:
            return r2
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (getChildAt(i7).getVisibility() == 0) {
                m1405e();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        boolean zDraw = false;
        if (getOverScrollMode() != 0) {
            this.f2291z.finish();
            this.f2256A.finish();
        } else {
            if (!this.f2291z.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f2274i * width);
                this.f2291z.setSize(height, width);
                zDraw = this.f2291z.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f2256A.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f2275j + 1.0f)) * width2);
                this.f2256A.setSize(height2, width2);
                zDraw |= this.f2256A.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2273h;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: e */
    public final void m1405e() {
        ArrayList arrayList = this.f2268c;
        if (arrayList.size() <= 0) {
            return;
        }
        ((C1952f) arrayList.get(0)).getClass();
        throw null;
    }

    /* renamed from: f */
    public final C1952f m1406f() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f2268c;
            if (i7 >= arrayList.size()) {
                return null;
            }
            C1952f c1952f = (C1952f) arrayList.get(i7);
            if (c1952f.f7902a == 0) {
                return c1952f;
            }
            i7++;
        }
    }

    /* renamed from: g */
    public final void m1407g() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f2271f = new Scroller(context, f2254N);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f2284s = viewConfiguration.getScaledPagingTouchSlop();
        viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2291z = new EdgeEffect(context);
        this.f2256A = new EdgeEffect(context);
        this.f2290y = (int) (2.0f * f7);
        this.f2282q = (int) (f7 * 16.0f);
        AbstractC1945z0.m4474p(this, new C0586j(5, this));
        if (AbstractC1889h0.m4272c(this) == 0) {
            AbstractC1889h0.m4288s(this, 1);
        }
        AbstractC1909n0.m4358u(this, new C0170o2(this));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1953g(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC1947a getAdapter() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i7, int i8) {
        if (this.f2264I == 2) {
            i8 = (i7 - 1) - i8;
        }
        ((C1953g) ((View) this.f2265J.get(i8)).getLayoutParams()).getClass();
        return 0;
    }

    public int getCurrentItem() {
        return 0;
    }

    public int getOffscreenPageLimit() {
        return this.f2279n;
    }

    public int getPageMargin() {
        return this.f2272g;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1408h(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r14 = r11.f2259D
            r0 = 0
            r1 = 1
            if (r14 <= 0) goto L6c
            int r14 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = r0
        L1b:
            if (r6 >= r5) goto L6c
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            t3.g r8 = (p152t3.C1953g) r8
            boolean r9 = r8.f7904a
            if (r9 != 0) goto L2c
            goto L69
        L2c:
            int r8 = r8.f7905b
            r8 = r8 & 7
            if (r8 == r1) goto L50
            r9 = 3
            if (r8 == r9) goto L4a
            r9 = 5
            if (r8 == r9) goto L3a
            r8 = r2
            goto L5d
        L3a:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
        L46:
            r10 = r8
            r8 = r2
            r2 = r10
            goto L5d
        L4a:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5d
        L50:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
            goto L46
        L5d:
            int r2 = r2 + r14
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L68
            r7.offsetLeftAndRight(r2)
        L68:
            r2 = r8
        L69:
            int r6 = r6 + 1
            goto L1b
        L6c:
            t3.i r14 = r11.f2261F
            if (r14 == 0) goto L73
            r14.mo2557b(r12, r13)
        L73:
            java.util.ArrayList r14 = r11.f2260E
            if (r14 == 0) goto L8d
            int r14 = r14.size()
        L7b:
            if (r0 >= r14) goto L8d
            java.util.ArrayList r2 = r11.f2260E
            java.lang.Object r2 = r2.get(r0)
            t3.i r2 = (p152t3.InterfaceC1955i) r2
            if (r2 == 0) goto L8a
            r2.mo2557b(r12, r13)
        L8a:
            int r0 = r0 + 1
            goto L7b
        L8d:
            t3.i r14 = r11.f2262G
            if (r14 == 0) goto L94
            r14.mo2557b(r12, r13)
        L94:
            r11.f2258C = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m1408h(int, float, int):void");
    }

    /* renamed from: i */
    public final boolean m1409i(int i7) {
        int i8;
        ArrayList arrayList = this.f2268c;
        if (arrayList.size() == 0) {
            if (!this.f2257B) {
                this.f2258C = false;
                m1408h(0, 0.0f, 0);
                if (!this.f2258C) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f7 = clientWidth > 0 ? this.f2272g / clientWidth : 0.0f;
        int i9 = -1;
        boolean z6 = true;
        float f8 = 0.0f;
        int i10 = 0;
        C1952f c1952f = null;
        while (i10 < arrayList.size()) {
            C1952f c1952f2 = (C1952f) arrayList.get(i10);
            if (!z6 && c1952f2.f7902a != (i8 = i9 + 1)) {
                C1952f c1952f3 = this.f2269d;
                c1952f3.f7903b = f8 + 0.0f + f7;
                c1952f3.f7902a = i8;
                throw null;
            }
            f8 = c1952f2.f7903b;
            float f9 = f8 + 0.0f + f7;
            if (!z6 && scrollX < f8) {
                break;
            }
            if (scrollX < f9 || i10 == arrayList.size() - 1) {
                c1952f = c1952f2;
                break;
            }
            i9 = c1952f2.f7902a;
            i10++;
            z6 = false;
            c1952f = c1952f2;
        }
        int clientWidth2 = getClientWidth();
        int i11 = this.f2272g;
        int i12 = clientWidth2 + i11;
        float f10 = clientWidth2;
        int i13 = c1952f.f7902a;
        float f11 = ((i7 / f10) - c1952f.f7903b) / (0.0f + (i11 / f10));
        this.f2258C = false;
        m1408h(i13, f11, (int) (i12 * f11));
        if (this.f2258C) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: j */
    public final void m1410j() {
        if (this.f2264I != 0) {
            ArrayList arrayList = this.f2265J;
            if (arrayList == null) {
                this.f2265J = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                this.f2265J.add(getChildAt(i7));
            }
            Collections.sort(this.f2265J, f2255O);
        }
    }

    /* renamed from: k */
    public final void m1411k(int i7, int i8, int i9, int i10) {
        if (i8 > 0 && !this.f2268c.isEmpty()) {
            if (!this.f2271f.isFinished()) {
                this.f2271f.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i8 - getPaddingLeft()) - getPaddingRight()) + i10)) * (((i7 - getPaddingLeft()) - getPaddingRight()) + i9)), getScrollY());
                return;
            }
        }
        C1952f c1952fM1406f = m1406f();
        int iMin = (int) ((c1952fM1406f != null ? Math.min(c1952fM1406f.f7903b, this.f2275j) : 0.0f) * ((i7 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m1403c(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2257B = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f2266K);
        Scroller scroller = this.f2271f;
        if (scroller != null && !scroller.isFinished()) {
            this.f2271f.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2272g <= 0 || this.f2273h == null) {
            return;
        }
        this.f2268c.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r13.f2281p != false) goto L84;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        C1953g c1953g;
        C1953g c1953g2;
        int i9;
        setMeasuredDimension(View.getDefaultSize(0, i7), View.getDefaultSize(0, i8));
        int measuredWidth = getMeasuredWidth();
        this.f2283r = Math.min(measuredWidth / 10, this.f2282q);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i10 = 0;
        while (true) {
            boolean z6 = true;
            int i11 = 1073741824;
            if (i10 >= childCount) {
                break;
            }
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8 && (c1953g2 = (C1953g) childAt.getLayoutParams()) != null && c1953g2.f7904a) {
                int i12 = c1953g2.f7905b;
                int i13 = i12 & 7;
                int i14 = i12 & 112;
                boolean z7 = i14 == 48 || i14 == 80;
                if (i13 != 3 && i13 != 5) {
                    z6 = false;
                }
                int i15 = Integer.MIN_VALUE;
                if (z7) {
                    i9 = Integer.MIN_VALUE;
                    i15 = 1073741824;
                } else {
                    i9 = z6 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i16 = ((ViewGroup.LayoutParams) c1953g2).width;
                if (i16 != -2) {
                    if (i16 == -1) {
                        i16 = paddingLeft;
                    }
                    i15 = 1073741824;
                } else {
                    i16 = paddingLeft;
                }
                int i17 = ((ViewGroup.LayoutParams) c1953g2).height;
                if (i17 == -2) {
                    i17 = measuredHeight;
                    i11 = i9;
                } else if (i17 == -1) {
                    i17 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i16, i15), View.MeasureSpec.makeMeasureSpec(i17, i11));
                if (z7) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z6) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i10++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f2276k = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f2277l = true;
        m1410j();
        this.f2277l = false;
        int childCount2 = getChildCount();
        for (int i18 = 0; i18 < childCount2; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8 && ((c1953g = (C1953g) childAt2.getLayoutParams()) == null || !c1953g.f7904a)) {
                c1953g.getClass();
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * 0.0f), 1073741824), this.f2276k);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        int i8;
        int i9;
        int i10;
        int childCount = getChildCount();
        if ((i7 & 2) != 0) {
            i9 = 1;
            i10 = childCount;
            i8 = 0;
        } else {
            i8 = childCount - 1;
            i9 = -1;
            i10 = -1;
        }
        while (i8 != i10) {
            if (getChildAt(i8).getVisibility() == 0) {
                m1405e();
            }
            i8 += i9;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C1957k) {
            super.onRestoreInstanceState(((C1957k) parcelable).f90c);
        } else {
            super.onRestoreInstanceState(parcelable);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1957k c1957k = new C1957k(super.onSaveInstanceState());
        c1957k.f7906e = 0;
        return c1957k;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 != i9) {
            int i11 = this.f2272g;
            m1411k(i7, i9, i11, i11);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            motionEvent.getEdgeFlags();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f2277l) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC1947a abstractC1947a) {
        ArrayList arrayList = this.f2263H;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f2263H.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((InterfaceC1954h) this.f2263H.get(i7)).mo2551c(this);
        }
    }

    public void setCurrentItem(int i7) {
        setScrollingCacheEnabled(false);
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1) {
            i7 = 1;
        }
        if (i7 != this.f2279n) {
            this.f2279n = i7;
            m1410j();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC1955i interfaceC1955i) {
        this.f2261F = interfaceC1955i;
    }

    public void setPageMargin(int i7) {
        int i8 = this.f2272g;
        this.f2272g = i7;
        int width = getWidth();
        m1411k(width, width, i7, i8);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f2273h = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z6, InterfaceC1956j interfaceC1956j) {
        setPageTransformer(z6, interfaceC1956j, 2);
    }

    public void setScrollState(int i7) {
        if (this.f2267L == i7) {
            return;
        }
        this.f2267L = i7;
        InterfaceC1955i interfaceC1955i = this.f2261F;
        if (interfaceC1955i != null) {
            interfaceC1955i.mo2556a(i7);
        }
        ArrayList arrayList = this.f2260E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                InterfaceC1955i interfaceC1955i2 = (InterfaceC1955i) this.f2260E.get(i8);
                if (interfaceC1955i2 != null) {
                    interfaceC1955i2.mo2556a(i7);
                }
            }
        }
        InterfaceC1955i interfaceC1955i3 = this.f2262G;
        if (interfaceC1955i3 != null) {
            interfaceC1955i3.mo2556a(i7);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2273h;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C1953g c1953g = new C1953g(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2253M);
        c1953g.f7905b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return c1953g;
    }

    public void setCurrentItem(int i7, boolean z6) {
        setScrollingCacheEnabled(false);
    }

    public void setPageTransformer(boolean z6, InterfaceC1956j interfaceC1956j, int i7) {
        boolean z7 = interfaceC1956j != null;
        setChildrenDrawingOrderEnabled(z7);
        if (z7) {
            this.f2264I = z6 ? 2 : 1;
        } else {
            this.f2264I = 0;
        }
        if (z7) {
            m1410j();
        }
    }

    public void setPageMarginDrawable(int i7) {
        setPageMarginDrawable(AbstractC1119b.m2974b(getContext(), i7));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2268c = new ArrayList();
        this.f2269d = new C1952f();
        this.f2270e = new Rect();
        this.f2274i = -3.4028235E38f;
        this.f2275j = Float.MAX_VALUE;
        this.f2279n = 1;
        this.f2288w = -1;
        this.f2257B = true;
        this.f2266K = new RunnableC0071k(8, this);
        this.f2267L = 0;
        m1407g();
    }
}
