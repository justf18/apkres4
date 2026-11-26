package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.recyclerview.widget.C0371k0;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p005a4.C0047a;
import p040f.C0786n0;
import p048g.AbstractC0836a;
import p072j.C1095l;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p087l.C1240e;
import p087l.C1270k;
import p087l.C1274k3;
import p087l.InterfaceC1235d;
import p087l.InterfaceC1237d1;
import p087l.InterfaceC1242e1;
import p087l.RunnableC1230c;
import p090l2.C1353c;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1934v1;
import p151t2.AbstractC1945z0;
import p151t2.C1867b2;
import p151t2.C1879e2;
import p151t2.C1925s1;
import p151t2.C1928t1;
import p151t2.C1931u1;
import p151t2.InterfaceC1929u;
import p151t2.InterfaceC1932v;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1237d1, InterfaceC1929u, InterfaceC1932v {

    /* renamed from: D */
    public static final int[] f258D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: A */
    public final RunnableC1230c f259A;

    /* renamed from: B */
    public final RunnableC1230c f260B;

    /* renamed from: C */
    public final C0371k0 f261C;

    /* renamed from: c */
    public int f262c;

    /* renamed from: d */
    public int f263d;

    /* renamed from: e */
    public ContentFrameLayout f264e;

    /* renamed from: f */
    public ActionBarContainer f265f;

    /* renamed from: g */
    public InterfaceC1242e1 f266g;

    /* renamed from: h */
    public Drawable f267h;

    /* renamed from: i */
    public boolean f268i;

    /* renamed from: j */
    public boolean f269j;

    /* renamed from: k */
    public boolean f270k;

    /* renamed from: l */
    public boolean f271l;

    /* renamed from: m */
    public boolean f272m;

    /* renamed from: n */
    public int f273n;

    /* renamed from: o */
    public int f274o;

    /* renamed from: p */
    public final Rect f275p;

    /* renamed from: q */
    public final Rect f276q;

    /* renamed from: r */
    public final Rect f277r;

    /* renamed from: s */
    public C1879e2 f278s;

    /* renamed from: t */
    public C1879e2 f279t;

    /* renamed from: u */
    public C1879e2 f280u;

    /* renamed from: v */
    public C1879e2 f281v;

    /* renamed from: w */
    public InterfaceC1235d f282w;

    /* renamed from: x */
    public OverScroller f283x;

    /* renamed from: y */
    public ViewPropertyAnimator f284y;

    /* renamed from: z */
    public final C0047a f285z;

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public static boolean m199c(View view, Rect rect, boolean z6) {
        boolean z7;
        C1240e c1240e = (C1240e) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) c1240e).leftMargin;
        int i8 = rect.left;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) c1240e).leftMargin = i8;
            z7 = true;
        } else {
            z7 = false;
        }
        int i9 = ((ViewGroup.MarginLayoutParams) c1240e).topMargin;
        int i10 = rect.top;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) c1240e).topMargin = i10;
            z7 = true;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) c1240e).rightMargin;
        int i12 = rect.right;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) c1240e).rightMargin = i12;
            z7 = true;
        }
        if (z6) {
            int i13 = ((ViewGroup.MarginLayoutParams) c1240e).bottomMargin;
            int i14 = rect.bottom;
            if (i13 != i14) {
                ((ViewGroup.MarginLayoutParams) c1240e).bottomMargin = i14;
                return true;
            }
        }
        return z7;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: a */
    public final void mo200a(View view, View view2, int i7, int i8) {
        if (i8 == 0) {
            onNestedScrollAccepted(view, view2, i7);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1240e;
    }

    /* renamed from: d */
    public final void m202d() {
        removeCallbacks(this.f259A);
        removeCallbacks(this.f260B);
        ViewPropertyAnimator viewPropertyAnimator = this.f284y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f267h == null || this.f268i) {
            return;
        }
        if (this.f265f.getVisibility() == 0) {
            translationY = (int) (this.f265f.getTranslationY() + this.f265f.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f267h.setBounds(0, translationY, getWidth(), this.f267h.getIntrinsicHeight() + translationY);
        this.f267h.draw(canvas);
    }

    /* renamed from: e */
    public final void m203e(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f258D);
        this.f262c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f267h = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f268i = context.getApplicationInfo().targetSdkVersion < 19;
        this.f283x = new OverScroller(context);
    }

    /* renamed from: f */
    public final void m204f(int i7) {
        m209k();
        if (i7 == 2) {
            this.f266g.getClass();
        } else if (i7 == 5) {
            this.f266g.getClass();
        } else {
            if (i7 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: g */
    public final void mo205g(int i7, View view) {
        if (i7 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1240e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1240e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f265f;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0371k0 c0371k0 = this.f261C;
        return c0371k0.f2038b | c0371k0.f2037a;
    }

    public CharSequence getTitle() {
        m209k();
        return ((C1274k3) this.f266g).f6324a.getTitle();
    }

    @Override // p151t2.InterfaceC1932v
    /* renamed from: h */
    public final void mo206h(View view, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        mo207i(view, i7, i8, i9, i10, i11);
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: i */
    public final void mo207i(View view, int i7, int i8, int i9, int i10, int i11) {
        if (i11 == 0) {
            onNestedScroll(view, i7, i8, i9, i10);
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: j */
    public final boolean mo208j(View view, View view2, int i7, int i8) {
        return i8 == 0 && onStartNestedScroll(view, view2, i7);
    }

    /* renamed from: k */
    public final void m209k() {
        InterfaceC1242e1 wrapper;
        if (this.f264e == null) {
            this.f264e = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f265f = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC1242e1) {
                wrapper = (InterfaceC1242e1) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f266g = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m209k();
        C1879e2 c1879e2M4254h = C1879e2.m4254h(this, windowInsets);
        boolean zM199c = m199c(this.f265f, new Rect(c1879e2M4254h.m4256b(), c1879e2M4254h.m4258d(), c1879e2M4254h.m4257c(), c1879e2M4254h.m4255a()), false);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        Rect rect = this.f275p;
        AbstractC1909n0.m4339b(this, c1879e2M4254h, rect);
        int i7 = rect.left;
        int i8 = rect.top;
        int i9 = rect.right;
        int i10 = rect.bottom;
        C1867b2 c1867b2 = c1879e2M4254h.f7805a;
        C1879e2 c1879e2Mo4229l = c1867b2.mo4229l(i7, i8, i9, i10);
        this.f278s = c1879e2Mo4229l;
        boolean z6 = true;
        if (!this.f279t.equals(c1879e2Mo4229l)) {
            this.f279t = this.f278s;
            zM199c = true;
        }
        Rect rect2 = this.f276q;
        if (rect2.equals(rect)) {
            z6 = zM199c;
        } else {
            rect2.set(rect);
        }
        if (z6) {
            requestLayout();
        }
        return c1867b2.mo4220a().f7805a.mo4222c().f7805a.mo4221b().m4260g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m203e(getContext());
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m202d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C1240e c1240e = (C1240e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = ((ViewGroup.MarginLayoutParams) c1240e).leftMargin + paddingLeft;
                int i13 = ((ViewGroup.MarginLayoutParams) c1240e).topMargin + paddingTop;
                childAt.layout(i12, i13, measuredWidth + i12, measuredHeight + i13);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int measuredHeight;
        m209k();
        measureChildWithMargins(this.f265f, i7, 0, i8, 0);
        C1240e c1240e = (C1240e) this.f265f.getLayoutParams();
        int iMax = Math.max(0, this.f265f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1240e).leftMargin + ((ViewGroup.MarginLayoutParams) c1240e).rightMargin);
        int iMax2 = Math.max(0, this.f265f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1240e).topMargin + ((ViewGroup.MarginLayoutParams) c1240e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f265f.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = (AbstractC1889h0.m4276g(this) & 256) != 0;
        if (z6) {
            measuredHeight = this.f262c;
            if (this.f270k && this.f265f.getTabContainer() != null) {
                measuredHeight += this.f262c;
            }
        } else {
            measuredHeight = this.f265f.getVisibility() != 8 ? this.f265f.getMeasuredHeight() : 0;
        }
        Rect rect = this.f275p;
        Rect rect2 = this.f277r;
        rect2.set(rect);
        C1879e2 c1879e2 = this.f278s;
        this.f280u = c1879e2;
        if (this.f269j || z6) {
            C1353c c1353cM3332b = C1353c.m3332b(c1879e2.m4256b(), this.f280u.m4258d() + measuredHeight, this.f280u.m4257c(), this.f280u.m4255a());
            C1879e2 c1879e22 = this.f280u;
            int i9 = Build.VERSION.SDK_INT;
            AbstractC1934v1 c1931u1 = i9 >= 30 ? new C1931u1(c1879e22) : i9 >= 29 ? new C1928t1(c1879e22) : new C1925s1(c1879e22);
            c1931u1.mo4422g(c1353cM3332b);
            this.f280u = c1931u1.mo4420b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f280u = c1879e2.f7805a.mo4229l(0, measuredHeight, 0, 0);
        }
        m199c(this.f264e, rect2, true);
        if (!this.f281v.equals(this.f280u)) {
            C1879e2 c1879e23 = this.f280u;
            this.f281v = c1879e23;
            AbstractC1945z0.m4460b(this.f264e, c1879e23);
        }
        measureChildWithMargins(this.f264e, i7, 0, i8, 0);
        C1240e c1240e2 = (C1240e) this.f264e.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f264e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1240e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1240e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f264e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1240e2).topMargin + ((ViewGroup.MarginLayoutParams) c1240e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f264e.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i7, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f7, float f8, boolean z6) {
        if (!this.f271l || !z6) {
            return false;
        }
        this.f283x.fling(0, 0, 0, (int) f8, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f283x.getFinalY() > this.f265f.getHeight()) {
            m202d();
            this.f260B.run();
        } else {
            m202d();
            this.f259A.run();
        }
        this.f272m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f7, float f8) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i8, int i9, int i10) {
        int i11 = this.f273n + i8;
        this.f273n = i11;
        setActionBarHideOffset(i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        C0786n0 c0786n0;
        C1095l c1095l;
        this.f261C.f2037a = i7;
        this.f273n = getActionBarHideOffset();
        m202d();
        InterfaceC1235d interfaceC1235d = this.f282w;
        if (interfaceC1235d == null || (c1095l = (c0786n0 = (C0786n0) interfaceC1235d).f4949s) == null) {
            return;
        }
        c1095l.m2963a();
        c0786n0.f4949s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        if ((i7 & 2) == 0 || this.f265f.getVisibility() != 0) {
            return false;
        }
        return this.f271l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f271l || this.f272m) {
            return;
        }
        if (this.f273n <= this.f265f.getHeight()) {
            m202d();
            postDelayed(this.f259A, 600L);
        } else {
            m202d();
            postDelayed(this.f260B, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i7) {
        super.onWindowSystemUiVisibilityChanged(i7);
        m209k();
        int i8 = this.f274o ^ i7;
        this.f274o = i7;
        boolean z6 = (i7 & 4) == 0;
        boolean z7 = (i7 & 256) != 0;
        InterfaceC1235d interfaceC1235d = this.f282w;
        if (interfaceC1235d != null) {
            C0786n0 c0786n0 = (C0786n0) interfaceC1235d;
            c0786n0.f4945o = !z7;
            if (z6 || !z7) {
                if (c0786n0.f4946p) {
                    c0786n0.f4946p = false;
                    c0786n0.m2375s(true);
                }
            } else if (!c0786n0.f4946p) {
                c0786n0.f4946p = true;
                c0786n0.m2375s(true);
            }
        }
        if ((i8 & 256) == 0 || this.f282w == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        this.f263d = i7;
        InterfaceC1235d interfaceC1235d = this.f282w;
        if (interfaceC1235d != null) {
            ((C0786n0) interfaceC1235d).f4944n = i7;
        }
    }

    public void setActionBarHideOffset(int i7) {
        m202d();
        this.f265f.setTranslationY(-Math.max(0, Math.min(i7, this.f265f.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1235d interfaceC1235d) {
        this.f282w = interfaceC1235d;
        if (getWindowToken() != null) {
            ((C0786n0) this.f282w).f4944n = this.f263d;
            int i7 = this.f274o;
            if (i7 != 0) {
                onWindowSystemUiVisibilityChanged(i7);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1903l0.m4323c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z6) {
        this.f270k = z6;
    }

    public void setHideOnContentScrollEnabled(boolean z6) {
        if (z6 != this.f271l) {
            this.f271l = z6;
            if (z6) {
                return;
            }
            m202d();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i7) {
        m209k();
        C1274k3 c1274k3 = (C1274k3) this.f266g;
        c1274k3.f6327d = i7 != 0 ? AbstractC0836a.m2463H(c1274k3.f6324a.getContext(), i7) : null;
        c1274k3.m3195c();
    }

    public void setLogo(int i7) {
        m209k();
        C1274k3 c1274k3 = (C1274k3) this.f266g;
        c1274k3.f6328e = i7 != 0 ? AbstractC0836a.m2463H(c1274k3.f6324a.getContext(), i7) : null;
        c1274k3.m3195c();
    }

    @Override // p087l.InterfaceC1237d1
    public void setMenu(Menu menu, InterfaceC1169y interfaceC1169y) {
        m209k();
        C1274k3 c1274k3 = (C1274k3) this.f266g;
        Toolbar toolbar = c1274k3.f6324a;
        if (c1274k3.f6336m == null) {
            C1270k c1270k = new C1270k(toolbar.getContext());
            c1274k3.f6336m = c1270k;
            c1270k.f6306k = R.id.action_menu_presenter;
        }
        C1270k c1270k2 = c1274k3.f6336m;
        c1270k2.f6302g = interfaceC1169y;
        toolbar.setMenu((MenuC1157m) menu, c1270k2);
    }

    @Override // p087l.InterfaceC1237d1
    public void setMenuPrepared() {
        m209k();
        ((C1274k3) this.f266g).f6335l = true;
    }

    public void setOverlayMode(boolean z6) {
        this.f269j = z6;
        this.f268i = z6 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    @Override // p087l.InterfaceC1237d1
    public void setWindowCallback(Window.Callback callback) {
        m209k();
        ((C1274k3) this.f266g).f6334k = callback;
    }

    @Override // p087l.InterfaceC1237d1
    public void setWindowTitle(CharSequence charSequence) {
        m209k();
        C1274k3 c1274k3 = (C1274k3) this.f266g;
        if (c1274k3.f6330g) {
            return;
        }
        Toolbar toolbar = c1274k3.f6324a;
        c1274k3.f6331h = charSequence;
        if ((c1274k3.f6325b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c1274k3.f6330g) {
                AbstractC1945z0.m4475q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f263d = 0;
        this.f275p = new Rect();
        this.f276q = new Rect();
        this.f277r = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C1879e2 c1879e2 = C1879e2.f7804b;
        this.f278s = c1879e2;
        this.f279t = c1879e2;
        this.f280u = c1879e2;
        this.f281v = c1879e2;
        this.f285z = new C0047a(6, this);
        this.f259A = new RunnableC1230c(this, 0);
        this.f260B = new RunnableC1230c(this, 1);
        m203e(context);
        this.f261C = new C0371k0();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1240e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m209k();
        C1274k3 c1274k3 = (C1274k3) this.f266g;
        c1274k3.f6327d = drawable;
        c1274k3.m3195c();
    }

    public void setShowingForActionMode(boolean z6) {
    }

    public void setUiOptions(int i7) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i8, int[] iArr) {
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: b */
    public final void mo201b(View view, int i7, int i8, int[] iArr, int i9) {
    }
}
