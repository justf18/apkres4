package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.AbstractC0068h;
import androidx.activity.RunnableC0071k;
import androidx.emoji2.text.C0241u;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p072j.C1093j;
import p080k.C1159o;
import p080k.InterfaceC1155k;
import p080k.InterfaceC1169y;
import p080k.MenuC1157m;
import p087l.AbstractC1309r3;
import p087l.C1239d3;
import p087l.C1249f3;
import p087l.C1254g3;
import p087l.C1263i2;
import p087l.C1264i3;
import p087l.C1270k;
import p087l.C1274k3;
import p087l.InterfaceC1242e1;
import p087l.InterfaceC1259h3;
import p087l.RunnableC1234c3;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;
import p151t2.C1914p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    public CharSequence f494A;

    /* renamed from: B */
    public ColorStateList f495B;

    /* renamed from: C */
    public ColorStateList f496C;

    /* renamed from: D */
    public boolean f497D;

    /* renamed from: E */
    public boolean f498E;

    /* renamed from: F */
    public final ArrayList f499F;

    /* renamed from: G */
    public final ArrayList f500G;

    /* renamed from: H */
    public final int[] f501H;

    /* renamed from: I */
    public final C1914p f502I;

    /* renamed from: J */
    public ArrayList f503J;

    /* renamed from: K */
    public InterfaceC1259h3 f504K;

    /* renamed from: L */
    public final C1239d3 f505L;

    /* renamed from: M */
    public C1274k3 f506M;

    /* renamed from: N */
    public C1270k f507N;

    /* renamed from: O */
    public C1249f3 f508O;

    /* renamed from: P */
    public InterfaceC1169y f509P;

    /* renamed from: Q */
    public InterfaceC1155k f510Q;

    /* renamed from: R */
    public boolean f511R;

    /* renamed from: S */
    public OnBackInvokedCallback f512S;

    /* renamed from: T */
    public OnBackInvokedDispatcher f513T;

    /* renamed from: U */
    public boolean f514U;

    /* renamed from: V */
    public final RunnableC0071k f515V;

    /* renamed from: c */
    public ActionMenuView f516c;

    /* renamed from: d */
    public AppCompatTextView f517d;

    /* renamed from: e */
    public AppCompatTextView f518e;

    /* renamed from: f */
    public AppCompatImageButton f519f;

    /* renamed from: g */
    public AppCompatImageView f520g;

    /* renamed from: h */
    public final Drawable f521h;

    /* renamed from: i */
    public final CharSequence f522i;

    /* renamed from: j */
    public AppCompatImageButton f523j;

    /* renamed from: k */
    public View f524k;

    /* renamed from: l */
    public Context f525l;

    /* renamed from: m */
    public int f526m;

    /* renamed from: n */
    public int f527n;

    /* renamed from: o */
    public int f528o;

    /* renamed from: p */
    public final int f529p;

    /* renamed from: q */
    public final int f530q;

    /* renamed from: r */
    public int f531r;

    /* renamed from: s */
    public int f532s;

    /* renamed from: t */
    public int f533t;

    /* renamed from: u */
    public int f534u;

    /* renamed from: v */
    public C1263i2 f535v;

    /* renamed from: w */
    public int f536w;

    /* renamed from: x */
    public int f537x;

    /* renamed from: y */
    public final int f538y;

    /* renamed from: z */
    public CharSequence f539z;

    public Toolbar(Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i7 = 0; i7 < menu.size(); i7++) {
            arrayList.add(menu.getItem(i7));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C1093j(getContext());
    }

    /* renamed from: h */
    public static C1254g3 m246h() {
        C1254g3 c1254g3 = new C1254g3(-2, -2);
        c1254g3.f6262b = 0;
        c1254g3.f6261a = 8388627;
        return c1254g3;
    }

    /* renamed from: i */
    public static C1254g3 m247i(ViewGroup.LayoutParams layoutParams) {
        boolean z6 = layoutParams instanceof C1254g3;
        if (z6) {
            C1254g3 c1254g3 = (C1254g3) layoutParams;
            C1254g3 c1254g32 = new C1254g3(c1254g3);
            c1254g32.f6262b = 0;
            c1254g32.f6262b = c1254g3.f6262b;
            return c1254g32;
        }
        if (z6) {
            C1254g3 c1254g33 = new C1254g3((C1254g3) layoutParams);
            c1254g33.f6262b = 0;
            return c1254g33;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C1254g3 c1254g34 = new C1254g3(layoutParams);
            c1254g34.f6262b = 0;
            return c1254g34;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C1254g3 c1254g35 = new C1254g3(marginLayoutParams);
        c1254g35.f6262b = 0;
        ((ViewGroup.MarginLayoutParams) c1254g35).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c1254g35).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c1254g35).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c1254g35).bottomMargin = marginLayoutParams.bottomMargin;
        return c1254g35;
    }

    /* renamed from: k */
    public static int m248k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return AbstractC1905m.m4325b(marginLayoutParams) + AbstractC1905m.m4326c(marginLayoutParams);
    }

    /* renamed from: l */
    public static int m249l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public final void m250a(int i7, ArrayList arrayList) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = AbstractC1893i0.m4298d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(this));
        arrayList.clear();
        if (!z6) {
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                C1254g3 c1254g3 = (C1254g3) childAt.getLayoutParams();
                if (c1254g3.f6262b == 0 && m266u(childAt)) {
                    int i9 = c1254g3.f6261a;
                    WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                    int iM4298d = AbstractC1893i0.m4298d(this);
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i9, iM4298d) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = iM4298d == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt2 = getChildAt(i10);
            C1254g3 c1254g32 = (C1254g3) childAt2.getLayoutParams();
            if (c1254g32.f6262b == 0 && m266u(childAt2)) {
                int i11 = c1254g32.f6261a;
                WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                int iM4298d2 = AbstractC1893i0.m4298d(this);
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i11, iM4298d2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = iM4298d2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m251b(View view, boolean z6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1254g3 c1254g3M246h = layoutParams == null ? m246h() : !checkLayoutParams(layoutParams) ? m247i(layoutParams) : (C1254g3) layoutParams;
        c1254g3M246h.f6262b = 1;
        if (!z6 || this.f524k == null) {
            addView(view, c1254g3M246h);
        } else {
            view.setLayoutParams(c1254g3M246h);
            this.f500G.add(view);
        }
    }

    /* renamed from: c */
    public final void m252c() {
        if (this.f523j == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f523j = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f521h);
            this.f523j.setContentDescription(this.f522i);
            C1254g3 c1254g3M246h = m246h();
            c1254g3M246h.f6261a = (this.f529p & 112) | 8388611;
            c1254g3M246h.f6262b = 2;
            this.f523j.setLayoutParams(c1254g3M246h);
            this.f523j.setOnClickListener(new ViewOnClickListenerC0588l(3, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1254g3);
    }

    /* renamed from: d */
    public final void m253d() {
        if (this.f535v == null) {
            C1263i2 c1263i2 = new C1263i2();
            c1263i2.f6274a = 0;
            c1263i2.f6275b = 0;
            c1263i2.f6276c = Integer.MIN_VALUE;
            c1263i2.f6277d = Integer.MIN_VALUE;
            c1263i2.f6278e = 0;
            c1263i2.f6279f = 0;
            c1263i2.f6280g = false;
            c1263i2.f6281h = false;
            this.f535v = c1263i2;
        }
    }

    /* renamed from: e */
    public final void m254e() {
        m255f();
        ActionMenuView actionMenuView = this.f516c;
        if (actionMenuView.f289r == null) {
            MenuC1157m menuC1157m = (MenuC1157m) actionMenuView.getMenu();
            if (this.f508O == null) {
                this.f508O = new C1249f3(this);
            }
            this.f516c.setExpandedActionViewsExclusive(true);
            menuC1157m.m3027b(this.f508O, this.f525l);
            m268w();
        }
    }

    /* renamed from: f */
    public final void m255f() {
        if (this.f516c == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f516c = actionMenuView;
            actionMenuView.setPopupTheme(this.f526m);
            this.f516c.setOnMenuItemClickListener(this.f505L);
            this.f516c.setMenuCallbacks(this.f509P, new C1239d3(this));
            C1254g3 c1254g3M246h = m246h();
            c1254g3M246h.f6261a = (this.f529p & 112) | 8388613;
            this.f516c.setLayoutParams(c1254g3M246h);
            m251b(this.f516c, false);
        }
    }

    /* renamed from: g */
    public final void m256g() {
        if (this.f519f == null) {
            this.f519f = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            C1254g3 c1254g3M246h = m246h();
            c1254g3M246h.f6261a = (this.f529p & 112) | 8388611;
            this.f519f.setLayoutParams(c1254g3M246h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m246h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m247i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f523j;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f523j;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1263i2 c1263i2 = this.f535v;
        if (c1263i2 != null) {
            return c1263i2.f6280g ? c1263i2.f6274a : c1263i2.f6275b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i7 = this.f537x;
        return i7 != Integer.MIN_VALUE ? i7 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1263i2 c1263i2 = this.f535v;
        if (c1263i2 != null) {
            return c1263i2.f6274a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1263i2 c1263i2 = this.f535v;
        if (c1263i2 != null) {
            return c1263i2.f6275b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1263i2 c1263i2 = this.f535v;
        if (c1263i2 != null) {
            return c1263i2.f6280g ? c1263i2.f6275b : c1263i2.f6274a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i7 = this.f536w;
        return i7 != Integer.MIN_VALUE ? i7 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC1157m menuC1157m;
        ActionMenuView actionMenuView = this.f516c;
        return (actionMenuView == null || (menuC1157m = actionMenuView.f289r) == null || !menuC1157m.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f537x, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f536w, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f520g;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f520g;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m254e();
        return this.f516c.getMenu();
    }

    public View getNavButtonView() {
        return this.f519f;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f519f;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.f519f;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public C1270k getOuterActionMenuPresenter() {
        return this.f507N;
    }

    public Drawable getOverflowIcon() {
        m254e();
        return this.f516c.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f525l;
    }

    public int getPopupTheme() {
        return this.f526m;
    }

    public CharSequence getSubtitle() {
        return this.f494A;
    }

    public final TextView getSubtitleTextView() {
        return this.f518e;
    }

    public CharSequence getTitle() {
        return this.f539z;
    }

    public int getTitleMarginBottom() {
        return this.f534u;
    }

    public int getTitleMarginEnd() {
        return this.f532s;
    }

    public int getTitleMarginStart() {
        return this.f531r;
    }

    public int getTitleMarginTop() {
        return this.f533t;
    }

    public final TextView getTitleTextView() {
        return this.f517d;
    }

    public InterfaceC1242e1 getWrapper() {
        if (this.f506M == null) {
            this.f506M = new C1274k3(this, true);
        }
        return this.f506M;
    }

    /* renamed from: j */
    public final int m257j(int i7, View view) {
        C1254g3 c1254g3 = (C1254g3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = i7 > 0 ? (measuredHeight - i7) / 2 : 0;
        int i9 = c1254g3.f6261a & 112;
        if (i9 != 16 && i9 != 48 && i9 != 80) {
            i9 = this.f538y & 112;
        }
        if (i9 == 48) {
            return getPaddingTop() - i8;
        }
        if (i9 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c1254g3).bottomMargin) - i8;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i10 = ((ViewGroup.MarginLayoutParams) c1254g3).topMargin;
        if (iMax < i10) {
            iMax = i10;
        } else {
            int i11 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i12 = ((ViewGroup.MarginLayoutParams) c1254g3).bottomMargin;
            if (i11 < i12) {
                iMax = Math.max(0, iMax - (i12 - i11));
            }
        }
        return paddingTop + iMax;
    }

    /* renamed from: m */
    public void mo258m(int i7) {
        getMenuInflater().inflate(i7, getMenu());
    }

    /* renamed from: n */
    public final void m259n() {
        ArrayList arrayList = this.f503J;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = this.f502I.f7845b.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f503J = currentMenuItems2;
    }

    /* renamed from: o */
    public final boolean m260o(View view) {
        return view.getParent() == this || this.f500G.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m268w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f515V);
        m268w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f498E = false;
        }
        if (!this.f498E) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f498E = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f498E = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i8) {
        int iM248k;
        int iMax;
        int iCombineMeasuredStates;
        int iM248k2;
        int iM249l;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zM3219a = AbstractC1309r3.m3219a(this);
        int i9 = !zM3219a ? 1 : 0;
        int i10 = 0;
        if (m266u(this.f519f)) {
            m265t(this.f519f, i7, 0, i8, this.f530q);
            iM248k = m248k(this.f519f) + this.f519f.getMeasuredWidth();
            iMax = Math.max(0, m249l(this.f519f) + this.f519f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f519f.getMeasuredState());
        } else {
            iM248k = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m266u(this.f523j)) {
            m265t(this.f523j, i7, 0, i8, this.f530q);
            iM248k = m248k(this.f523j) + this.f523j.getMeasuredWidth();
            iMax = Math.max(iMax, m249l(this.f523j) + this.f523j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f523j.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM248k);
        int iMax4 = Math.max(0, currentContentInsetStart - iM248k);
        int[] iArr = this.f501H;
        iArr[zM3219a ? 1 : 0] = iMax4;
        if (m266u(this.f516c)) {
            m265t(this.f516c, i7, iMax3, i8, this.f530q);
            iM248k2 = m248k(this.f516c) + this.f516c.getMeasuredWidth();
            iMax = Math.max(iMax, m249l(this.f516c) + this.f516c.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f516c.getMeasuredState());
        } else {
            iM248k2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM248k2);
        iArr[i9] = Math.max(0, currentContentInsetEnd - iM248k2);
        if (m266u(this.f524k)) {
            iMax5 += m264s(this.f524k, i7, iMax5, i8, 0, iArr);
            iMax = Math.max(iMax, m249l(this.f524k) + this.f524k.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f524k.getMeasuredState());
        }
        if (m266u(this.f520g)) {
            iMax5 += m264s(this.f520g, i7, iMax5, i8, 0, iArr);
            iMax = Math.max(iMax, m249l(this.f520g) + this.f520g.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f520g.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C1254g3) childAt.getLayoutParams()).f6262b == 0 && m266u(childAt)) {
                iMax5 += m264s(childAt, i7, iMax5, i8, 0, iArr);
                int iMax6 = Math.max(iMax, m249l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i12 = iMax5;
        int i13 = this.f533t + this.f534u;
        int i14 = this.f531r + this.f532s;
        if (m266u(this.f517d)) {
            m264s(this.f517d, i7, i12 + i14, i8, i13, iArr);
            int iM248k3 = m248k(this.f517d) + this.f517d.getMeasuredWidth();
            iM249l = m249l(this.f517d) + this.f517d.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f517d.getMeasuredState());
            iMax2 = iM248k3;
        } else {
            iM249l = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m266u(this.f518e)) {
            iMax2 = Math.max(iMax2, m264s(this.f518e, i7, i12 + i14, i8, i13 + iM249l, iArr));
            iM249l += m249l(this.f518e) + this.f518e.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f518e.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iM249l);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i12 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i7, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i8, iCombineMeasuredStates2 << 16);
        if (!this.f511R) {
            i10 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            if (m266u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i10 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i10);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C1264i3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1264i3 c1264i3 = (C1264i3) parcelable;
        super.onRestoreInstanceState(c1264i3.f90c);
        ActionMenuView actionMenuView = this.f516c;
        MenuC1157m menuC1157m = actionMenuView != null ? actionMenuView.f289r : null;
        int i7 = c1264i3.f6282e;
        if (i7 != 0 && this.f508O != null && menuC1157m != null && (menuItemFindItem = menuC1157m.findItem(i7)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c1264i3.f6283f) {
            RunnableC0071k runnableC0071k = this.f515V;
            removeCallbacks(runnableC0071k);
            post(runnableC0071k);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        m253d();
        C1263i2 c1263i2 = this.f535v;
        boolean z6 = i7 == 1;
        if (z6 == c1263i2.f6280g) {
            return;
        }
        c1263i2.f6280g = z6;
        if (!c1263i2.f6281h) {
            c1263i2.f6274a = c1263i2.f6278e;
            c1263i2.f6275b = c1263i2.f6279f;
            return;
        }
        if (z6) {
            int i8 = c1263i2.f6277d;
            if (i8 == Integer.MIN_VALUE) {
                i8 = c1263i2.f6278e;
            }
            c1263i2.f6274a = i8;
            int i9 = c1263i2.f6276c;
            if (i9 == Integer.MIN_VALUE) {
                i9 = c1263i2.f6279f;
            }
            c1263i2.f6275b = i9;
            return;
        }
        int i10 = c1263i2.f6276c;
        if (i10 == Integer.MIN_VALUE) {
            i10 = c1263i2.f6278e;
        }
        c1263i2.f6274a = i10;
        int i11 = c1263i2.f6277d;
        if (i11 == Integer.MIN_VALUE) {
            i11 = c1263i2.f6279f;
        }
        c1263i2.f6275b = i11;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1159o c1159o;
        C1264i3 c1264i3 = new C1264i3(super.onSaveInstanceState());
        C1249f3 c1249f3 = this.f508O;
        if (c1249f3 != null && (c1159o = c1249f3.f6246d) != null) {
            c1264i3.f6282e = c1159o.f6028a;
        }
        c1264i3.f6283f = m261p();
        return c1264i3;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f497D = false;
        }
        if (!this.f497D) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f497D = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f497D = false;
        return true;
    }

    /* renamed from: p */
    public final boolean m261p() {
        C1270k c1270k;
        ActionMenuView actionMenuView = this.f516c;
        return (actionMenuView == null || (c1270k = actionMenuView.f293v) == null || !c1270k.m3189h()) ? false : true;
    }

    /* renamed from: q */
    public final int m262q(View view, int i7, int i8, int[] iArr) {
        C1254g3 c1254g3 = (C1254g3) view.getLayoutParams();
        int i9 = ((ViewGroup.MarginLayoutParams) c1254g3).leftMargin - iArr[0];
        int iMax = Math.max(0, i9) + i7;
        iArr[0] = Math.max(0, -i9);
        int iM257j = m257j(i8, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM257j, iMax + measuredWidth, view.getMeasuredHeight() + iM257j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c1254g3).rightMargin + iMax;
    }

    /* renamed from: r */
    public final int m263r(View view, int i7, int i8, int[] iArr) {
        C1254g3 c1254g3 = (C1254g3) view.getLayoutParams();
        int i9 = ((ViewGroup.MarginLayoutParams) c1254g3).rightMargin - iArr[1];
        int iMax = i7 - Math.max(0, i9);
        iArr[1] = Math.max(0, -i9);
        int iM257j = m257j(i8, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM257j, iMax, view.getMeasuredHeight() + iM257j);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c1254g3).leftMargin);
    }

    /* renamed from: s */
    public final int m264s(View view, int i7, int i8, int i9, int i10, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i11 = marginLayoutParams.leftMargin - iArr[0];
        int i12 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i12) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i11);
        iArr[1] = Math.max(0, -i12);
        view.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + iMax + i8, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i9, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i10, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z6) {
        if (this.f514U != z6) {
            this.f514U = z6;
            m268w();
        }
    }

    public void setCollapseContentDescription(int i7) {
        setCollapseContentDescription(i7 != 0 ? getContext().getText(i7) : null);
    }

    public void setCollapseIcon(int i7) {
        setCollapseIcon(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setCollapsible(boolean z6) {
        this.f511R = z6;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i7) {
        if (i7 < 0) {
            i7 = Integer.MIN_VALUE;
        }
        if (i7 != this.f537x) {
            this.f537x = i7;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i7) {
        if (i7 < 0) {
            i7 = Integer.MIN_VALUE;
        }
        if (i7 != this.f536w) {
            this.f536w = i7;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i7, int i8) {
        m253d();
        C1263i2 c1263i2 = this.f535v;
        c1263i2.f6281h = false;
        if (i7 != Integer.MIN_VALUE) {
            c1263i2.f6278e = i7;
            c1263i2.f6274a = i7;
        }
        if (i8 != Integer.MIN_VALUE) {
            c1263i2.f6279f = i8;
            c1263i2.f6275b = i8;
        }
    }

    public void setContentInsetsRelative(int i7, int i8) {
        m253d();
        this.f535v.m3185a(i7, i8);
    }

    public void setLogo(int i7) {
        setLogo(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setLogoDescription(int i7) {
        setLogoDescription(getContext().getText(i7));
    }

    public void setMenu(MenuC1157m menuC1157m, C1270k c1270k) {
        if (menuC1157m == null && this.f516c == null) {
            return;
        }
        m255f();
        MenuC1157m menuC1157m2 = this.f516c.f289r;
        if (menuC1157m2 == menuC1157m) {
            return;
        }
        if (menuC1157m2 != null) {
            menuC1157m2.m3035r(this.f507N);
            menuC1157m2.m3035r(this.f508O);
        }
        if (this.f508O == null) {
            this.f508O = new C1249f3(this);
        }
        c1270k.f6315t = true;
        if (menuC1157m != null) {
            menuC1157m.m3027b(c1270k, this.f525l);
            menuC1157m.m3027b(this.f508O, this.f525l);
        } else {
            c1270k.mo3023k(this.f525l, null);
            this.f508O.mo3023k(this.f525l, null);
            c1270k.mo2999j(true);
            this.f508O.mo2999j(true);
        }
        this.f516c.setPopupTheme(this.f526m);
        this.f516c.setPresenter(c1270k);
        this.f507N = c1270k;
        m268w();
    }

    public void setMenuCallbacks(InterfaceC1169y interfaceC1169y, InterfaceC1155k interfaceC1155k) {
        this.f509P = interfaceC1169y;
        this.f510Q = interfaceC1155k;
        ActionMenuView actionMenuView = this.f516c;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(interfaceC1169y, interfaceC1155k);
        }
    }

    public void setNavigationContentDescription(int i7) {
        setNavigationContentDescription(i7 != 0 ? getContext().getText(i7) : null);
    }

    public void setNavigationIcon(int i7) {
        setNavigationIcon(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m256g();
        this.f519f.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC1259h3 interfaceC1259h3) {
        this.f504K = interfaceC1259h3;
    }

    public void setOverflowIcon(Drawable drawable) {
        m254e();
        this.f516c.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i7) {
        if (this.f526m != i7) {
            this.f526m = i7;
            if (i7 == 0) {
                this.f525l = getContext();
            } else {
                this.f525l = new ContextThemeWrapper(getContext(), i7);
            }
        }
    }

    public void setSubtitle(int i7) {
        setSubtitle(getContext().getText(i7));
    }

    public void setSubtitleTextAppearance(Context context, int i7) {
        this.f528o = i7;
        AppCompatTextView appCompatTextView = this.f518e;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(context, i7);
        }
    }

    public void setSubtitleTextColor(int i7) {
        setSubtitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setTitle(int i7) {
        setTitle(getContext().getText(i7));
    }

    public void setTitleMargin(int i7, int i8, int i9, int i10) {
        this.f531r = i7;
        this.f533t = i8;
        this.f532s = i9;
        this.f534u = i10;
        requestLayout();
    }

    public void setTitleMarginBottom(int i7) {
        this.f534u = i7;
        requestLayout();
    }

    public void setTitleMarginEnd(int i7) {
        this.f532s = i7;
        requestLayout();
    }

    public void setTitleMarginStart(int i7) {
        this.f531r = i7;
        requestLayout();
    }

    public void setTitleMarginTop(int i7) {
        this.f533t = i7;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i7) {
        this.f527n = i7;
        AppCompatTextView appCompatTextView = this.f517d;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(context, i7);
        }
    }

    public void setTitleTextColor(int i7) {
        setTitleTextColor(ColorStateList.valueOf(i7));
    }

    /* renamed from: t */
    public final void m265t(View view, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i8, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i9, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: u */
    public final boolean m266u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: v */
    public final boolean m267v() {
        C1270k c1270k;
        ActionMenuView actionMenuView = this.f516c;
        return (actionMenuView == null || (c1270k = actionMenuView.f293v) == null || !c1270k.m3190n()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m268w() {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L4f
            android.window.OnBackInvokedDispatcher r0 = p087l.AbstractC1244e3.m3156a(r4)
            l.f3 r1 = r4.f508O
            r2 = 0
            if (r1 == 0) goto L23
            k.o r1 = r1.f6246d
            if (r1 == 0) goto L23
            if (r0 == 0) goto L23
            java.util.WeakHashMap r1 = p151t2.AbstractC1945z0.f7889a
            boolean r1 = p151t2.AbstractC1900k0.m4315b(r4)
            if (r1 == 0) goto L23
            boolean r1 = r4.f514U
            if (r1 == 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = r2
        L24:
            if (r1 == 0) goto L41
            android.window.OnBackInvokedDispatcher r3 = r4.f513T
            if (r3 != 0) goto L41
            android.window.OnBackInvokedCallback r1 = r4.f512S
            if (r1 != 0) goto L39
            l.c3 r1 = new l.c3
            r1.<init>(r4, r2)
            android.window.OnBackInvokedCallback r1 = p087l.AbstractC1244e3.m3157b(r1)
            r4.f512S = r1
        L39:
            android.window.OnBackInvokedCallback r1 = r4.f512S
            p087l.AbstractC1244e3.m3158c(r0, r1)
            r4.f513T = r0
            return
        L41:
            if (r1 != 0) goto L4f
            android.window.OnBackInvokedDispatcher r0 = r4.f513T
            if (r0 == 0) goto L4f
            android.window.OnBackInvokedCallback r1 = r4.f512S
            p087l.AbstractC1244e3.m3159d(r0, r1)
            r0 = 0
            r4.f513T = r0
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.m268w():void");
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C1254g3 c1254g3 = new C1254g3(context, attributeSet);
        c1254g3.f6261a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4712b);
        c1254g3.f6261a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c1254g3.f6262b = 0;
        return c1254g3;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m252c();
        }
        AppCompatImageButton appCompatImageButton = this.f523j;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m252c();
            this.f523j.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.f523j;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.f521h);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f520g == null) {
                this.f520g = new AppCompatImageView(getContext());
            }
            if (!m260o(this.f520g)) {
                m251b(this.f520g, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f520g;
            if (appCompatImageView != null && m260o(appCompatImageView)) {
                removeView(this.f520g);
                this.f500G.remove(this.f520g);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f520g;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f520g == null) {
            this.f520g = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f520g;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m256g();
        }
        AppCompatImageButton appCompatImageButton = this.f519f;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            AbstractC0836a.m2483c0(this.f519f, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m256g();
            if (!m260o(this.f519f)) {
                m251b(this.f519f, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.f519f;
            if (appCompatImageButton != null && m260o(appCompatImageButton)) {
                removeView(this.f519f);
                this.f500G.remove(this.f519f);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.f519f;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f518e;
            if (appCompatTextView != null && m260o(appCompatTextView)) {
                removeView(this.f518e);
                this.f500G.remove(this.f518e);
            }
        } else {
            if (this.f518e == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f518e = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f518e.setEllipsize(TextUtils.TruncateAt.END);
                int i7 = this.f528o;
                if (i7 != 0) {
                    this.f518e.setTextAppearance(context, i7);
                }
                ColorStateList colorStateList = this.f496C;
                if (colorStateList != null) {
                    this.f518e.setTextColor(colorStateList);
                }
            }
            if (!m260o(this.f518e)) {
                m251b(this.f518e, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f518e;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f494A = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f496C = colorStateList;
        AppCompatTextView appCompatTextView = this.f518e;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f517d;
            if (appCompatTextView != null && m260o(appCompatTextView)) {
                removeView(this.f517d);
                this.f500G.remove(this.f517d);
            }
        } else {
            if (this.f517d == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f517d = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f517d.setEllipsize(TextUtils.TruncateAt.END);
                int i7 = this.f527n;
                if (i7 != 0) {
                    this.f517d.setTextAppearance(context, i7);
                }
                ColorStateList colorStateList = this.f495B;
                if (colorStateList != null) {
                    this.f517d.setTextColor(colorStateList);
                }
            }
            if (!m260o(this.f517d)) {
                m251b(this.f517d, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f517d;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f539z = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f495B = colorStateList;
        AppCompatTextView appCompatTextView = this.f517d;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f538y = 8388627;
        this.f499F = new ArrayList();
        this.f500G = new ArrayList();
        this.f501H = new int[2];
        this.f502I = new C1914p(new RunnableC1234c3(this, 1));
        this.f503J = new ArrayList();
        this.f505L = new C1239d3(this);
        this.f515V = new RunnableC0071k(7, this);
        Context context2 = getContext();
        int[] iArr = AbstractC0735a.f4707A;
        C0241u c0241uM845P = C0241u.m845P(context2, attributeSet, iArr, i7);
        AbstractC1945z0.m4473o(this, context, iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        this.f527n = typedArray.getResourceId(28, 0);
        this.f528o = typedArray.getResourceId(19, 0);
        this.f538y = typedArray.getInteger(0, 8388627);
        this.f529p = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f534u = dimensionPixelOffset;
        this.f533t = dimensionPixelOffset;
        this.f532s = dimensionPixelOffset;
        this.f531r = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f531r = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f532s = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f533t = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f534u = dimensionPixelOffset5;
        }
        this.f530q = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m253d();
        C1263i2 c1263i2 = this.f535v;
        c1263i2.f6281h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1263i2.f6278e = dimensionPixelSize;
            c1263i2.f6274a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1263i2.f6279f = dimensionPixelSize2;
            c1263i2.f6275b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c1263i2.m3185a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f536w = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f537x = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f521h = c0241uM845P.m847A(4);
        this.f522i = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f525l = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM847A = c0241uM845P.m847A(16);
        if (drawableM847A != null) {
            setNavigationIcon(drawableM847A);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM847A2 = c0241uM845P.m847A(11);
        if (drawableM847A2 != null) {
            setLogo(drawableM847A2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c0241uM845P.m888z(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c0241uM845P.m888z(20));
        }
        if (typedArray.hasValue(14)) {
            mo258m(typedArray.getResourceId(14, 0));
        }
        c0241uM845P.m863S();
    }
}
