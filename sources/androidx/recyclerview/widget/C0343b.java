package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p087l.AbstractC1257h1;
import p087l.C1224a3;
import p087l.C1322v;
import p144s2.C1842c;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
public final class C0343b {

    /* renamed from: a */
    public int f1940a;

    /* renamed from: b */
    public final Object f1941b;

    /* renamed from: c */
    public final Object f1942c;

    /* renamed from: d */
    public Object f1943d;

    /* renamed from: e */
    public Object f1944e;

    /* renamed from: f */
    public Object f1945f;

    public C0343b(View view) {
        this.f1940a = -1;
        this.f1941b = view;
        this.f1942c = C1322v.m3248a();
    }

    /* renamed from: a */
    public void m1230a() {
        View view = (View) this.f1941b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C1224a3) this.f1943d) != null) {
                if (((C1224a3) this.f1945f) == null) {
                    this.f1945f = new C1224a3();
                }
                C1224a3 c1224a3 = (C1224a3) this.f1945f;
                c1224a3.f6204a = null;
                c1224a3.f6207d = false;
                c1224a3.f6205b = null;
                c1224a3.f6206c = false;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                ColorStateList colorStateListM4344g = AbstractC1909n0.m4344g(view);
                if (colorStateListM4344g != null) {
                    c1224a3.f6207d = true;
                    c1224a3.f6204a = colorStateListM4344g;
                }
                PorterDuff.Mode modeM4345h = AbstractC1909n0.m4345h(view);
                if (modeM4345h != null) {
                    c1224a3.f6206c = true;
                    c1224a3.f6205b = modeM4345h;
                }
                if (c1224a3.f6207d || c1224a3.f6206c) {
                    C1322v.m3251e(background, c1224a3, view.getDrawableState());
                    return;
                }
            }
            C1224a3 c1224a32 = (C1224a3) this.f1944e;
            if (c1224a32 != null) {
                C1322v.m3251e(background, c1224a32, view.getDrawableState());
                return;
            }
            C1224a3 c1224a33 = (C1224a3) this.f1943d;
            if (c1224a33 != null) {
                C1322v.m3251e(background, c1224a33, view.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    public boolean m1231b(int i7) {
        ArrayList arrayList = (ArrayList) this.f1943d;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0340a c0340a = (C0340a) arrayList.get(i8);
            int i9 = c0340a.f1934a;
            if (i9 != 8) {
                if (i9 == 1) {
                    int i10 = c0340a.f1935b;
                    int i11 = c0340a.f1937d + i10;
                    while (i10 < i11) {
                        if (m1236g(i10, i8 + 1) == i7) {
                            return true;
                        }
                        i10++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m1236g(c0340a.f1937d, i8 + 1) == i7) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m1232c() {
        ArrayList arrayList = (ArrayList) this.f1943d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((C0353e0) this.f1944e).m1271a((C0340a) arrayList.get(i7));
        }
        m1246q(arrayList);
        this.f1940a = 0;
    }

    /* renamed from: d */
    public void m1233d() {
        C0353e0 c0353e0 = (C0353e0) this.f1944e;
        m1232c();
        ArrayList arrayList = (ArrayList) this.f1942c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0340a c0340a = (C0340a) arrayList.get(i7);
            int i8 = c0340a.f1934a;
            if (i8 == 1) {
                c0353e0.m1271a(c0340a);
                c0353e0.m1274d(c0340a.f1935b, c0340a.f1937d);
            } else if (i8 == 2) {
                c0353e0.m1271a(c0340a);
                int i9 = c0340a.f1935b;
                int i10 = c0340a.f1937d;
                RecyclerView recyclerView = c0353e0.f1984a;
                recyclerView.m1157P(i9, i10, true);
                recyclerView.f1884k0 = true;
                recyclerView.f1878h0.f1952c += i10;
            } else if (i8 == 4) {
                c0353e0.m1271a(c0340a);
                c0353e0.m1273c(c0340a.f1935b, c0340a.f1937d, c0340a.f1936c);
            } else if (i8 == 8) {
                c0353e0.m1271a(c0340a);
                c0353e0.m1275e(c0340a.f1935b, c0340a.f1937d);
            }
        }
        m1246q(arrayList);
        this.f1940a = 0;
    }

    /* renamed from: e */
    public void m1234e(C0340a c0340a) {
        int i7;
        C1842c c1842c = (C1842c) this.f1941b;
        int i8 = c0340a.f1934a;
        if (i8 == 1 || i8 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM1250u = m1250u(c0340a.f1935b, i8);
        int i9 = c0340a.f1935b;
        int i10 = c0340a.f1934a;
        if (i10 == 2) {
            i7 = 0;
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c0340a);
            }
            i7 = 1;
        }
        int i11 = 1;
        for (int i12 = 1; i12 < c0340a.f1937d; i12++) {
            int iM1250u2 = m1250u((i7 * i12) + c0340a.f1935b, c0340a.f1934a);
            int i13 = c0340a.f1934a;
            if (i13 == 2 ? iM1250u2 != iM1250u : !(i13 == 4 && iM1250u2 == iM1250u + 1)) {
                C0340a c0340aM1241l = m1241l(c0340a.f1936c, i13, iM1250u, i11);
                m1235f(c0340aM1241l, i9);
                c0340aM1241l.f1936c = null;
                c1842c.mo4194c(c0340aM1241l);
                if (c0340a.f1934a == 4) {
                    i9 += i11;
                }
                i11 = 1;
                iM1250u = iM1250u2;
            } else {
                i11++;
            }
        }
        Object obj = c0340a.f1936c;
        c0340a.f1936c = null;
        c1842c.mo4194c(c0340a);
        if (i11 > 0) {
            C0340a c0340aM1241l2 = m1241l(obj, c0340a.f1934a, iM1250u, i11);
            m1235f(c0340aM1241l2, i9);
            c0340aM1241l2.f1936c = null;
            c1842c.mo4194c(c0340aM1241l2);
        }
    }

    /* renamed from: f */
    public void m1235f(C0340a c0340a, int i7) {
        C0353e0 c0353e0 = (C0353e0) this.f1944e;
        c0353e0.m1271a(c0340a);
        int i8 = c0340a.f1934a;
        if (i8 != 2) {
            if (i8 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c0353e0.m1273c(i7, c0340a.f1937d, c0340a.f1936c);
        } else {
            int i9 = c0340a.f1937d;
            RecyclerView recyclerView = c0353e0.f1984a;
            recyclerView.m1157P(i7, i9, true);
            recyclerView.f1884k0 = true;
            recyclerView.f1878h0.f1952c += i9;
        }
    }

    /* renamed from: g */
    public int m1236g(int i7, int i8) {
        ArrayList arrayList = (ArrayList) this.f1943d;
        int size = arrayList.size();
        while (i8 < size) {
            C0340a c0340a = (C0340a) arrayList.get(i8);
            int i9 = c0340a.f1934a;
            if (i9 == 8) {
                int i10 = c0340a.f1935b;
                if (i10 == i7) {
                    i7 = c0340a.f1937d;
                } else {
                    if (i10 < i7) {
                        i7--;
                    }
                    if (c0340a.f1937d <= i7) {
                        i7++;
                    }
                }
            } else {
                int i11 = c0340a.f1935b;
                if (i11 > i7) {
                    continue;
                } else if (i9 == 2) {
                    int i12 = c0340a.f1937d;
                    if (i7 < i11 + i12) {
                        return -1;
                    }
                    i7 -= i12;
                } else if (i9 == 1) {
                    i7 += c0340a.f1937d;
                }
            }
            i8++;
        }
        return i7;
    }

    /* renamed from: h */
    public ColorStateList m1237h() {
        C1224a3 c1224a3 = (C1224a3) this.f1944e;
        if (c1224a3 != null) {
            return c1224a3.f6204a;
        }
        return null;
    }

    /* renamed from: i */
    public PorterDuff.Mode m1238i() {
        C1224a3 c1224a3 = (C1224a3) this.f1944e;
        if (c1224a3 != null) {
            return c1224a3.f6205b;
        }
        return null;
    }

    /* renamed from: j */
    public boolean m1239j() {
        return ((ArrayList) this.f1942c).size() > 0;
    }

    /* renamed from: k */
    public void m1240k(AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListM3179f;
        View view = (View) this.f1941b;
        Context context = view.getContext();
        int[] iArr = AbstractC0735a.f4709C;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        View view2 = (View) this.f1941b;
        AbstractC1945z0.m4473o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        try {
            if (typedArray.hasValue(0)) {
                this.f1940a = typedArray.getResourceId(0, -1);
                C1322v c1322v = (C1322v) this.f1942c;
                Context context2 = view.getContext();
                int i8 = this.f1940a;
                synchronized (c1322v) {
                    colorStateListM3179f = c1322v.f6452a.m3179f(context2, i8);
                }
                if (colorStateListM3179f != null) {
                    m1247r(colorStateListM3179f);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC1909n0.m4354q(view, c0241uM845P.m888z(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC1909n0.m4355r(view, AbstractC1257h1.m3183c(typedArray.getInt(2, -1), null));
            }
            c0241uM845P.m863S();
        } catch (Throwable th) {
            c0241uM845P.m863S();
            throw th;
        }
    }

    /* renamed from: l */
    public C0340a m1241l(Object obj, int i7, int i8, int i9) {
        C0340a c0340a = (C0340a) ((C1842c) this.f1941b).mo4192a();
        if (c0340a != null) {
            c0340a.f1934a = i7;
            c0340a.f1935b = i8;
            c0340a.f1937d = i9;
            c0340a.f1936c = obj;
            return c0340a;
        }
        C0340a c0340a2 = new C0340a();
        c0340a2.f1934a = i7;
        c0340a2.f1935b = i8;
        c0340a2.f1937d = i9;
        c0340a2.f1936c = obj;
        return c0340a2;
    }

    /* renamed from: m */
    public void m1242m() {
        this.f1940a = -1;
        m1247r(null);
        m1230a();
    }

    /* renamed from: n */
    public void m1243n(int i7) {
        ColorStateList colorStateListM3179f;
        this.f1940a = i7;
        C1322v c1322v = (C1322v) this.f1942c;
        if (c1322v != null) {
            Context context = ((View) this.f1941b).getContext();
            synchronized (c1322v) {
                colorStateListM3179f = c1322v.f6452a.m3179f(context, i7);
            }
        } else {
            colorStateListM3179f = null;
        }
        m1247r(colorStateListM3179f);
        m1230a();
    }

    /* renamed from: o */
    public void m1244o(C0340a c0340a) {
        C0353e0 c0353e0 = (C0353e0) this.f1944e;
        ((ArrayList) this.f1943d).add(c0340a);
        int i7 = c0340a.f1934a;
        if (i7 == 1) {
            c0353e0.m1274d(c0340a.f1935b, c0340a.f1937d);
            return;
        }
        if (i7 == 2) {
            int i8 = c0340a.f1935b;
            int i9 = c0340a.f1937d;
            RecyclerView recyclerView = c0353e0.f1984a;
            recyclerView.m1157P(i8, i9, false);
            recyclerView.f1884k0 = true;
            return;
        }
        if (i7 == 4) {
            c0353e0.m1273c(c0340a.f1935b, c0340a.f1937d, c0340a.f1936c);
        } else if (i7 == 8) {
            c0353e0.m1275e(c0340a.f1935b, c0340a.f1937d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c0340a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0111  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1245p() {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0343b.m1245p():void");
    }

    /* renamed from: q */
    public void m1246q(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0340a c0340a = (C0340a) arrayList.get(i7);
            c0340a.f1936c = null;
            ((C1842c) this.f1941b).mo4194c(c0340a);
        }
        arrayList.clear();
    }

    /* renamed from: r */
    public void m1247r(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C1224a3) this.f1943d) == null) {
                this.f1943d = new C1224a3();
            }
            C1224a3 c1224a3 = (C1224a3) this.f1943d;
            c1224a3.f6204a = colorStateList;
            c1224a3.f6207d = true;
        } else {
            this.f1943d = null;
        }
        m1230a();
    }

    /* renamed from: s */
    public void m1248s(ColorStateList colorStateList) {
        if (((C1224a3) this.f1944e) == null) {
            this.f1944e = new C1224a3();
        }
        C1224a3 c1224a3 = (C1224a3) this.f1944e;
        c1224a3.f6204a = colorStateList;
        c1224a3.f6207d = true;
        m1230a();
    }

    /* renamed from: t */
    public void m1249t(PorterDuff.Mode mode) {
        if (((C1224a3) this.f1944e) == null) {
            this.f1944e = new C1224a3();
        }
        C1224a3 c1224a3 = (C1224a3) this.f1944e;
        c1224a3.f6205b = mode;
        c1224a3.f6206c = true;
        m1230a();
    }

    /* renamed from: u */
    public int m1250u(int i7, int i8) {
        int i9;
        int i10;
        C1842c c1842c = (C1842c) this.f1941b;
        ArrayList arrayList = (ArrayList) this.f1943d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0340a c0340a = (C0340a) arrayList.get(size);
            int i11 = c0340a.f1934a;
            if (i11 == 8) {
                int i12 = c0340a.f1935b;
                int i13 = c0340a.f1937d;
                if (i12 < i13) {
                    i10 = i12;
                    i9 = i13;
                } else {
                    i9 = i12;
                    i10 = i13;
                }
                if (i7 < i10 || i7 > i9) {
                    if (i7 < i12) {
                        if (i8 == 1) {
                            c0340a.f1935b = i12 + 1;
                            c0340a.f1937d = i13 + 1;
                        } else if (i8 == 2) {
                            c0340a.f1935b = i12 - 1;
                            c0340a.f1937d = i13 - 1;
                        }
                    }
                } else if (i10 == i12) {
                    if (i8 == 1) {
                        c0340a.f1937d = i13 + 1;
                    } else if (i8 == 2) {
                        c0340a.f1937d = i13 - 1;
                    }
                    i7++;
                } else {
                    if (i8 == 1) {
                        c0340a.f1935b = i12 + 1;
                    } else if (i8 == 2) {
                        c0340a.f1935b = i12 - 1;
                    }
                    i7--;
                }
            } else {
                int i14 = c0340a.f1935b;
                if (i14 <= i7) {
                    if (i11 == 1) {
                        i7 -= c0340a.f1937d;
                    } else if (i11 == 2) {
                        i7 += c0340a.f1937d;
                    }
                } else if (i8 == 1) {
                    c0340a.f1935b = i14 + 1;
                } else if (i8 == 2) {
                    c0340a.f1935b = i14 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0340a c0340a2 = (C0340a) arrayList.get(size2);
            if (c0340a2.f1934a == 8) {
                int i15 = c0340a2.f1937d;
                if (i15 == c0340a2.f1935b || i15 < 0) {
                    arrayList.remove(size2);
                    c0340a2.f1936c = null;
                    c1842c.mo4194c(c0340a2);
                }
            } else if (c0340a2.f1937d <= 0) {
                arrayList.remove(size2);
                c0340a2.f1936c = null;
                c1842c.mo4194c(c0340a2);
            }
        }
        return i7;
    }

    public C0343b(C0353e0 c0353e0) {
        this.f1941b = new C1842c(30);
        this.f1942c = new ArrayList();
        this.f1943d = new ArrayList();
        this.f1940a = 0;
        this.f1944e = c0353e0;
        this.f1945f = new C0380n0(2, this);
    }
}
