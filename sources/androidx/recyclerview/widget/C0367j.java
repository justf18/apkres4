package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
public final class C0367j extends AbstractC0374l0 {

    /* renamed from: s */
    public static TimeInterpolator f2021s;

    /* renamed from: g */
    public boolean f2022g;

    /* renamed from: h */
    public ArrayList f2023h;

    /* renamed from: i */
    public ArrayList f2024i;

    /* renamed from: j */
    public ArrayList f2025j;

    /* renamed from: k */
    public ArrayList f2026k;

    /* renamed from: l */
    public ArrayList f2027l;

    /* renamed from: m */
    public ArrayList f2028m;

    /* renamed from: n */
    public ArrayList f2029n;

    /* renamed from: o */
    public ArrayList f2030o;

    /* renamed from: p */
    public ArrayList f2031p;

    /* renamed from: q */
    public ArrayList f2032q;

    /* renamed from: r */
    public ArrayList f2033r;

    /* renamed from: h */
    public static void m1301h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC0354e1) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0374l0
    /* renamed from: a */
    public final boolean mo1302a(AbstractC0354e1 abstractC0354e1, AbstractC0354e1 abstractC0354e12, C0371k0 c0371k0, C0371k0 c0371k02) {
        int i7;
        int i8;
        int i9 = c0371k0.f2037a;
        int i10 = c0371k0.f2038b;
        if (abstractC0354e12.shouldIgnore()) {
            int i11 = c0371k0.f2037a;
            i8 = c0371k0.f2038b;
            i7 = i11;
        } else {
            i7 = c0371k02.f2037a;
            i8 = c0371k02.f2038b;
        }
        if (abstractC0354e1 == abstractC0354e12) {
            return m1306g(abstractC0354e1, i9, i10, i7, i8);
        }
        float translationX = abstractC0354e1.itemView.getTranslationX();
        float translationY = abstractC0354e1.itemView.getTranslationY();
        float alpha = abstractC0354e1.itemView.getAlpha();
        m1310l(abstractC0354e1);
        abstractC0354e1.itemView.setTranslationX(translationX);
        abstractC0354e1.itemView.setTranslationY(translationY);
        abstractC0354e1.itemView.setAlpha(alpha);
        m1310l(abstractC0354e12);
        abstractC0354e12.itemView.setTranslationX(-((int) ((i7 - i9) - translationX)));
        abstractC0354e12.itemView.setTranslationY(-((int) ((i8 - i10) - translationY)));
        abstractC0354e12.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.f2026k;
        C0361h c0361h = new C0361h();
        c0361h.f2001a = abstractC0354e1;
        c0361h.f2002b = abstractC0354e12;
        c0361h.f2003c = i9;
        c0361h.f2004d = i10;
        c0361h.f2005e = i7;
        c0361h.f2006f = i8;
        arrayList.add(c0361h);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0374l0
    /* renamed from: d */
    public final void mo1303d(AbstractC0354e1 abstractC0354e1) {
        ArrayList arrayList = this.f2027l;
        ArrayList arrayList2 = this.f2028m;
        ArrayList arrayList3 = this.f2029n;
        View view = abstractC0354e1.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.f2025j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0364i) arrayList4.get(size)).f2009a == abstractC0354e1) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m1313c(abstractC0354e1);
                arrayList4.remove(size);
            }
        }
        m1308j(this.f2026k, abstractC0354e1);
        if (this.f2023h.remove(abstractC0354e1)) {
            view.setAlpha(1.0f);
            m1313c(abstractC0354e1);
        }
        if (this.f2024i.remove(abstractC0354e1)) {
            view.setAlpha(1.0f);
            m1313c(abstractC0354e1);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            m1308j(arrayList5, abstractC0354e1);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C0364i) arrayList6.get(size4)).f2009a == abstractC0354e1) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m1313c(abstractC0354e1);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(abstractC0354e1)) {
                view.setAlpha(1.0f);
                m1313c(abstractC0354e1);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f2032q.remove(abstractC0354e1);
        this.f2030o.remove(abstractC0354e1);
        this.f2033r.remove(abstractC0354e1);
        this.f2031p.remove(abstractC0354e1);
        m1307i();
    }

    @Override // androidx.recyclerview.widget.AbstractC0374l0
    /* renamed from: e */
    public final void mo1304e() {
        ArrayList arrayList = this.f2029n;
        ArrayList arrayList2 = this.f2027l;
        ArrayList arrayList3 = this.f2028m;
        ArrayList arrayList4 = this.f2026k;
        ArrayList arrayList5 = this.f2024i;
        ArrayList arrayList6 = this.f2023h;
        ArrayList arrayList7 = this.f2025j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0364i c0364i = (C0364i) arrayList7.get(size);
            View view = c0364i.f2009a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m1313c(c0364i.f2009a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            m1313c((AbstractC0354e1) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList5.get(size3);
            abstractC0354e1.itemView.setAlpha(1.0f);
            m1313c(abstractC0354e1);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0361h c0361h = (C0361h) arrayList4.get(size4);
            AbstractC0354e1 abstractC0354e12 = c0361h.f2001a;
            if (abstractC0354e12 != null) {
                m1309k(c0361h, abstractC0354e12);
            }
            AbstractC0354e1 abstractC0354e13 = c0361h.f2002b;
            if (abstractC0354e13 != null) {
                m1309k(c0361h, abstractC0354e13);
            }
        }
        arrayList4.clear();
        if (mo1305f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    C0364i c0364i2 = (C0364i) arrayList8.get(size6);
                    View view2 = c0364i2.f2009a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m1313c(c0364i2.f2009a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    AbstractC0354e1 abstractC0354e14 = (AbstractC0354e1) arrayList9.get(size8);
                    abstractC0354e14.itemView.setAlpha(1.0f);
                    m1313c(abstractC0354e14);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0361h c0361h2 = (C0361h) arrayList10.get(size10);
                    AbstractC0354e1 abstractC0354e15 = c0361h2.f2001a;
                    if (abstractC0354e15 != null) {
                        m1309k(c0361h2, abstractC0354e15);
                    }
                    AbstractC0354e1 abstractC0354e16 = c0361h2.f2002b;
                    if (abstractC0354e16 != null) {
                        m1309k(c0361h2, abstractC0354e16);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            m1301h(this.f2032q);
            m1301h(this.f2031p);
            m1301h(this.f2030o);
            m1301h(this.f2033r);
            ArrayList arrayList11 = this.f2045b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0374l0
    /* renamed from: f */
    public final boolean mo1305f() {
        return (this.f2024i.isEmpty() && this.f2026k.isEmpty() && this.f2025j.isEmpty() && this.f2023h.isEmpty() && this.f2031p.isEmpty() && this.f2032q.isEmpty() && this.f2030o.isEmpty() && this.f2033r.isEmpty() && this.f2028m.isEmpty() && this.f2027l.isEmpty() && this.f2029n.isEmpty()) ? false : true;
    }

    /* renamed from: g */
    public final boolean m1306g(AbstractC0354e1 abstractC0354e1, int i7, int i8, int i9, int i10) {
        View view = abstractC0354e1.itemView;
        int translationX = i7 + ((int) view.getTranslationX());
        int translationY = i8 + ((int) abstractC0354e1.itemView.getTranslationY());
        m1310l(abstractC0354e1);
        int i11 = i9 - translationX;
        int i12 = i10 - translationY;
        if (i11 == 0 && i12 == 0) {
            m1313c(abstractC0354e1);
            return false;
        }
        if (i11 != 0) {
            view.setTranslationX(-i11);
        }
        if (i12 != 0) {
            view.setTranslationY(-i12);
        }
        ArrayList arrayList = this.f2025j;
        C0364i c0364i = new C0364i();
        c0364i.f2009a = abstractC0354e1;
        c0364i.f2010b = translationX;
        c0364i.f2011c = translationY;
        c0364i.f2012d = i9;
        c0364i.f2013e = i10;
        arrayList.add(c0364i);
        return true;
    }

    /* renamed from: i */
    public final void m1307i() {
        if (mo1305f()) {
            return;
        }
        ArrayList arrayList = this.f2045b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    /* renamed from: j */
    public final void m1308j(ArrayList arrayList, AbstractC0354e1 abstractC0354e1) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0361h c0361h = (C0361h) arrayList.get(size);
            if (m1309k(c0361h, abstractC0354e1) && c0361h.f2001a == null && c0361h.f2002b == null) {
                arrayList.remove(c0361h);
            }
        }
    }

    /* renamed from: k */
    public final boolean m1309k(C0361h c0361h, AbstractC0354e1 abstractC0354e1) {
        if (c0361h.f2002b == abstractC0354e1) {
            c0361h.f2002b = null;
        } else {
            if (c0361h.f2001a != abstractC0354e1) {
                return false;
            }
            c0361h.f2001a = null;
        }
        abstractC0354e1.itemView.setAlpha(1.0f);
        abstractC0354e1.itemView.setTranslationX(0.0f);
        abstractC0354e1.itemView.setTranslationY(0.0f);
        m1313c(abstractC0354e1);
        return true;
    }

    /* renamed from: l */
    public final void m1310l(AbstractC0354e1 abstractC0354e1) {
        if (f2021s == null) {
            f2021s = new ValueAnimator().getInterpolator();
        }
        abstractC0354e1.itemView.animate().setInterpolator(f2021s);
        mo1303d(abstractC0354e1);
    }
}
