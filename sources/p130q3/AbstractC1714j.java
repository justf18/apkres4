package p130q3;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0245y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p005a4.C0047a;
import p085k5.C1200c;
import p091l3.C1372i;
import p121p1.AbstractC1593j;
import p126q.C1659f;
import p126q.C1663j;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.j */
/* loaded from: classes.dex */
public abstract class AbstractC1714j implements Cloneable {

    /* renamed from: v */
    public static final int[] f7359v = {2, 1, 3, 4};

    /* renamed from: w */
    public static final C1372i f7360w = new C1372i(7);

    /* renamed from: x */
    public static final ThreadLocal f7361x = new ThreadLocal();

    /* renamed from: m */
    public ArrayList f7372m;

    /* renamed from: n */
    public ArrayList f7373n;

    /* renamed from: c */
    public final String f7362c = getClass().getName();

    /* renamed from: d */
    public long f7363d = -1;

    /* renamed from: e */
    public long f7364e = -1;

    /* renamed from: f */
    public TimeInterpolator f7365f = null;

    /* renamed from: g */
    public final ArrayList f7366g = new ArrayList();

    /* renamed from: h */
    public final ArrayList f7367h = new ArrayList();

    /* renamed from: i */
    public C0245y f7368i = new C0245y(3);

    /* renamed from: j */
    public C0245y f7369j = new C0245y(3);

    /* renamed from: k */
    public C1705a f7370k = null;

    /* renamed from: l */
    public final int[] f7371l = f7359v;

    /* renamed from: o */
    public final ArrayList f7374o = new ArrayList();

    /* renamed from: p */
    public int f7375p = 0;

    /* renamed from: q */
    public boolean f7376q = false;

    /* renamed from: r */
    public boolean f7377r = false;

    /* renamed from: s */
    public ArrayList f7378s = null;

    /* renamed from: t */
    public ArrayList f7379t = new ArrayList();

    /* renamed from: u */
    public C1372i f7380u = f7360w;

    /* renamed from: b */
    public static void m4002b(C0245y c0245y, View view, C1720p c1720p) {
        C1659f c1659f = (C1659f) c0245y.f1463c;
        C1659f c1659f2 = (C1659f) c0245y.f1466f;
        SparseArray sparseArray = (SparseArray) c0245y.f1464d;
        C1663j c1663j = (C1663j) c0245y.f1465e;
        c1659f.put(view, c1720p);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        String strM4348k = AbstractC1909n0.m4348k(view);
        if (strM4348k != null) {
            if (c1659f2.containsKey(strM4348k)) {
                c1659f2.put(strM4348k, null);
            } else {
                c1659f2.put(strM4348k, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c1663j.m3888c(itemIdAtPosition) < 0) {
                    AbstractC1889h0.m4287r(view, true);
                    c1663j.m3890e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c1663j.m3887b(itemIdAtPosition);
                if (view2 != null) {
                    AbstractC1889h0.m4287r(view2, false);
                    c1663j.m3890e(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: n */
    public static C1659f m4003n() {
        ThreadLocal threadLocal = f7361x;
        C1659f c1659f = (C1659f) threadLocal.get();
        if (c1659f != null) {
            return c1659f;
        }
        C1659f c1659f2 = new C1659f(0);
        threadLocal.set(c1659f2);
        return c1659f2;
    }

    /* renamed from: s */
    public static boolean m4004s(C1720p c1720p, C1720p c1720p2, String str) {
        Object obj = c1720p.f7391a.get(str);
        Object obj2 = c1720p2.f7391a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: A */
    public void mo3971A(C1372i c1372i) {
        if (c1372i == null) {
            this.f7380u = f7360w;
        } else {
            this.f7380u = c1372i;
        }
    }

    /* renamed from: C */
    public void mo3973C(long j7) {
        this.f7363d = j7;
    }

    /* renamed from: D */
    public final void m4005D() {
        if (this.f7375p == 0) {
            ArrayList arrayList = this.f7378s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f7378s.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((InterfaceC1713i) arrayList2.get(i7)).mo3997a();
                }
            }
            this.f7377r = false;
        }
        this.f7375p++;
    }

    /* renamed from: E */
    public String mo3974E(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f7364e != -1) {
            str2 = str2 + "dur(" + this.f7364e + ") ";
        }
        if (this.f7363d != -1) {
            str2 = str2 + "dly(" + this.f7363d + ") ";
        }
        if (this.f7365f != null) {
            str2 = str2 + "interp(" + this.f7365f + ") ";
        }
        ArrayList arrayList = this.f7366g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f7367h;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String strM150j = AbstractC0068h.m150j(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if (i7 > 0) {
                    strM150j = AbstractC0068h.m150j(strM150j, ", ");
                }
                strM150j = strM150j + arrayList.get(i7);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                if (i8 > 0) {
                    strM150j = AbstractC0068h.m150j(strM150j, ", ");
                }
                strM150j = strM150j + arrayList2.get(i8);
            }
        }
        return AbstractC0068h.m150j(strM150j, ")");
    }

    /* renamed from: a */
    public void m4006a(InterfaceC1713i interfaceC1713i) {
        if (this.f7378s == null) {
            this.f7378s = new ArrayList();
        }
        this.f7378s.add(interfaceC1713i);
    }

    /* renamed from: c */
    public abstract void mo3979c(C1720p c1720p);

    /* renamed from: d */
    public final void m4007d(View view, boolean z6) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            C1720p c1720p = new C1720p(view);
            if (z6) {
                mo3981f(c1720p);
            } else {
                mo3979c(c1720p);
            }
            c1720p.f7393c.add(this);
            mo3980e(c1720p);
            if (z6) {
                m4002b(this.f7368i, view, c1720p);
            } else {
                m4002b(this.f7369j, view, c1720p);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                m4007d(viewGroup.getChildAt(i7), z6);
            }
        }
    }

    /* renamed from: f */
    public abstract void mo3981f(C1720p c1720p);

    /* renamed from: g */
    public final void m4008g(ViewGroup viewGroup, boolean z6) {
        m4009h(z6);
        ArrayList arrayList = this.f7366g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f7367h;
        if (size <= 0 && arrayList2.size() <= 0) {
            m4007d(viewGroup, z6);
            return;
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i7)).intValue());
            if (viewFindViewById != null) {
                C1720p c1720p = new C1720p(viewFindViewById);
                if (z6) {
                    mo3981f(c1720p);
                } else {
                    mo3979c(c1720p);
                }
                c1720p.f7393c.add(this);
                mo3980e(c1720p);
                if (z6) {
                    m4002b(this.f7368i, viewFindViewById, c1720p);
                } else {
                    m4002b(this.f7369j, viewFindViewById, c1720p);
                }
            }
        }
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            View view = (View) arrayList2.get(i8);
            C1720p c1720p2 = new C1720p(view);
            if (z6) {
                mo3981f(c1720p2);
            } else {
                mo3979c(c1720p2);
            }
            c1720p2.f7393c.add(this);
            mo3980e(c1720p2);
            if (z6) {
                m4002b(this.f7368i, view, c1720p2);
            } else {
                m4002b(this.f7369j, view, c1720p2);
            }
        }
    }

    /* renamed from: h */
    public final void m4009h(boolean z6) {
        if (z6) {
            ((C1659f) this.f7368i.f1463c).clear();
            ((SparseArray) this.f7368i.f1464d).clear();
            ((C1663j) this.f7368i.f1465e).m3886a();
        } else {
            ((C1659f) this.f7369j.f1463c).clear();
            ((SparseArray) this.f7369j.f1464d).clear();
            ((C1663j) this.f7369j.f1465e).m3886a();
        }
    }

    @Override // 
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC1714j clone() {
        try {
            AbstractC1714j abstractC1714j = (AbstractC1714j) super.clone();
            abstractC1714j.f7379t = new ArrayList();
            abstractC1714j.f7368i = new C0245y(3);
            abstractC1714j.f7369j = new C0245y(3);
            abstractC1714j.f7372m = null;
            abstractC1714j.f7373n = null;
            return abstractC1714j;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public Animator mo3995j(ViewGroup viewGroup, C1720p c1720p, C1720p c1720p2) {
        return null;
    }

    /* renamed from: k */
    public void mo3983k(ViewGroup viewGroup, C0245y c0245y, C0245y c0245y2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorMo3995j;
        int i7;
        int i8;
        View view;
        C1720p c1720p;
        Animator animator;
        C1720p c1720p2;
        C1659f c1659fM4003n = m4003n();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            C1720p c1720p3 = (C1720p) arrayList.get(i9);
            C1720p c1720p4 = (C1720p) arrayList2.get(i9);
            if (c1720p3 != null && !c1720p3.f7393c.contains(this)) {
                c1720p3 = null;
            }
            if (c1720p4 != null && !c1720p4.f7393c.contains(this)) {
                c1720p4 = null;
            }
            if (!(c1720p3 == null && c1720p4 == null) && ((c1720p3 == null || c1720p4 == null || mo4001q(c1720p3, c1720p4)) && (animatorMo3995j = mo3995j(viewGroup, c1720p3, c1720p4)) != null)) {
                String str = this.f7362c;
                if (c1720p4 != null) {
                    view = c1720p4.f7392b;
                    String[] strArrMo3996o = mo3996o();
                    if (strArrMo3996o != null && strArrMo3996o.length > 0) {
                        c1720p2 = new C1720p(view);
                        C1720p c1720p5 = (C1720p) ((C1659f) c0245y2.f1463c).get(view);
                        i7 = size;
                        if (c1720p5 != null) {
                            int i10 = 0;
                            while (i10 < strArrMo3996o.length) {
                                String str2 = strArrMo3996o[i10];
                                c1720p2.f7391a.put(str2, c1720p5.f7391a.get(str2));
                                i10++;
                                i9 = i9;
                                c1720p5 = c1720p5;
                            }
                        }
                        i8 = i9;
                        int i11 = c1659fM4003n.f7234e;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= i11) {
                                animator = animatorMo3995j;
                                break;
                            }
                            C1712h c1712h = (C1712h) c1659fM4003n.get((Animator) c1659fM4003n.m3937f(i12));
                            if (c1712h.f7356c != null && c1712h.f7354a == view && c1712h.f7355b.equals(str) && c1712h.f7356c.equals(c1720p2)) {
                                animator = null;
                                break;
                            }
                            i12++;
                        }
                    } else {
                        i7 = size;
                        i8 = i9;
                        animator = animatorMo3995j;
                        c1720p2 = null;
                    }
                    animatorMo3995j = animator;
                    c1720p = c1720p2;
                } else {
                    i7 = size;
                    i8 = i9;
                    view = c1720p3.f7392b;
                    c1720p = null;
                }
                if (animatorMo3995j != null) {
                    C1722r c1722r = AbstractC1721q.f7394a;
                    C1727w c1727w = new C1727w(viewGroup);
                    C1712h c1712h2 = new C1712h();
                    c1712h2.f7354a = view;
                    c1712h2.f7355b = str;
                    c1712h2.f7356c = c1720p;
                    c1712h2.f7357d = c1727w;
                    c1712h2.f7358e = this;
                    c1659fM4003n.put(animatorMo3995j, c1712h2);
                    this.f7379t.add(animatorMo3995j);
                }
            } else {
                i7 = size;
                i8 = i9;
            }
            i9 = i8 + 1;
            size = i7;
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                Animator animator2 = (Animator) this.f7379t.get(sparseIntArray.keyAt(i13));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i13) - Long.MAX_VALUE));
            }
        }
    }

    /* renamed from: l */
    public final void m4010l() {
        int i7 = this.f7375p - 1;
        this.f7375p = i7;
        if (i7 == 0) {
            ArrayList arrayList = this.f7378s;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f7378s.clone();
                int size = arrayList2.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((InterfaceC1713i) arrayList2.get(i8)).mo3992d(this);
                }
            }
            for (int i9 = 0; i9 < ((C1663j) this.f7368i.f1465e).m3891f(); i9++) {
                View view = (View) ((C1663j) this.f7368i.f1465e).m3892g(i9);
                if (view != null) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    AbstractC1889h0.m4287r(view, false);
                }
            }
            for (int i10 = 0; i10 < ((C1663j) this.f7369j.f1465e).m3891f(); i10++) {
                View view2 = (View) ((C1663j) this.f7369j.f1465e).m3892g(i10);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                    AbstractC1889h0.m4287r(view2, false);
                }
            }
            this.f7377r = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r2 < 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
    
        if (r6 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0030, code lost:
    
        r5 = r4.f7373n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        r5 = r4.f7372m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        return (p130q3.C1720p) r5.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return null;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p130q3.C1720p m4011m(android.view.View r5, boolean r6) {
        /*
            r4 = this;
            q3.a r0 = r4.f7370k
            if (r0 == 0) goto L9
            q3.p r5 = r0.m4011m(r5, r6)
            return r5
        L9:
            if (r6 == 0) goto Le
            java.util.ArrayList r0 = r4.f7372m
            goto L10
        Le:
            java.util.ArrayList r0 = r4.f7373n
        L10:
            if (r0 != 0) goto L13
            goto L3c
        L13:
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L2b
            java.lang.Object r3 = r0.get(r2)
            q3.p r3 = (p130q3.C1720p) r3
            if (r3 != 0) goto L23
            goto L3c
        L23:
            android.view.View r3 = r3.f7392b
            if (r3 != r5) goto L28
            goto L2c
        L28:
            int r2 = r2 + 1
            goto L18
        L2b:
            r2 = -1
        L2c:
            if (r2 < 0) goto L3c
            if (r6 == 0) goto L33
            java.util.ArrayList r5 = r4.f7373n
            goto L35
        L33:
            java.util.ArrayList r5 = r4.f7372m
        L35:
            java.lang.Object r5 = r5.get(r2)
            q3.p r5 = (p130q3.C1720p) r5
            return r5
        L3c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p130q3.AbstractC1714j.m4011m(android.view.View, boolean):q3.p");
    }

    /* renamed from: o */
    public String[] mo3996o() {
        return null;
    }

    /* renamed from: p */
    public final C1720p m4012p(View view, boolean z6) {
        C1705a c1705a = this.f7370k;
        if (c1705a != null) {
            return c1705a.m4012p(view, z6);
        }
        return (C1720p) ((C1659f) (z6 ? this.f7368i : this.f7369j).f1463c).get(view);
    }

    /* renamed from: q */
    public boolean mo4001q(C1720p c1720p, C1720p c1720p2) {
        if (c1720p != null && c1720p2 != null) {
            String[] strArrMo3996o = mo3996o();
            if (strArrMo3996o != null) {
                for (String str : strArrMo3996o) {
                    if (m4004s(c1720p, c1720p2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c1720p.f7391a.keySet().iterator();
                while (it.hasNext()) {
                    if (m4004s(c1720p, c1720p2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: r */
    public final boolean m4013r(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f7366g;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f7367h;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    /* renamed from: t */
    public void mo3984t(View view) {
        if (this.f7377r) {
            return;
        }
        C1659f c1659fM4003n = m4003n();
        int i7 = c1659fM4003n.f7234e;
        C1722r c1722r = AbstractC1721q.f7394a;
        WindowId windowId = view.getWindowId();
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            C1712h c1712h = (C1712h) c1659fM4003n.m3940i(i8);
            if (c1712h.f7354a != null && c1712h.f7357d.f7416a.equals(windowId)) {
                ((Animator) c1659fM4003n.m3937f(i8)).pause();
            }
        }
        ArrayList arrayList = this.f7378s;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f7378s.clone();
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((InterfaceC1713i) arrayList2.get(i9)).mo3990b();
            }
        }
        this.f7376q = true;
    }

    public final String toString() {
        return mo3974E(HttpUrl.FRAGMENT_ENCODE_SET);
    }

    /* renamed from: u */
    public void m4014u(InterfaceC1713i interfaceC1713i) {
        ArrayList arrayList = this.f7378s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC1713i);
        if (this.f7378s.size() == 0) {
            this.f7378s = null;
        }
    }

    /* renamed from: v */
    public void mo3985v(View view) {
        if (this.f7376q) {
            if (!this.f7377r) {
                C1659f c1659fM4003n = m4003n();
                int i7 = c1659fM4003n.f7234e;
                C1722r c1722r = AbstractC1721q.f7394a;
                WindowId windowId = view.getWindowId();
                for (int i8 = i7 - 1; i8 >= 0; i8--) {
                    C1712h c1712h = (C1712h) c1659fM4003n.m3940i(i8);
                    if (c1712h.f7354a != null && c1712h.f7357d.f7416a.equals(windowId)) {
                        ((Animator) c1659fM4003n.m3937f(i8)).resume();
                    }
                }
                ArrayList arrayList = this.f7378s;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f7378s.clone();
                    int size = arrayList2.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((InterfaceC1713i) arrayList2.get(i9)).mo3991c();
                    }
                }
            }
            this.f7376q = false;
        }
    }

    /* renamed from: w */
    public void mo3986w() {
        m4005D();
        C1659f c1659fM4003n = m4003n();
        ArrayList arrayList = this.f7379t;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            Animator animator = (Animator) obj;
            if (c1659fM4003n.containsKey(animator)) {
                m4005D();
                if (animator != null) {
                    animator.addListener(new C1200c(this, c1659fM4003n));
                    long j7 = this.f7364e;
                    if (j7 >= 0) {
                        animator.setDuration(j7);
                    }
                    long j8 = this.f7363d;
                    if (j8 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j8);
                    }
                    TimeInterpolator timeInterpolator = this.f7365f;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0047a(8, this));
                    animator.start();
                }
            }
        }
        this.f7379t.clear();
        m4010l();
    }

    /* renamed from: x */
    public void mo3987x(long j7) {
        this.f7364e = j7;
    }

    /* renamed from: z */
    public void mo3989z(TimeInterpolator timeInterpolator) {
        this.f7365f = timeInterpolator;
    }

    /* renamed from: B */
    public void mo3972B() {
    }

    /* renamed from: e */
    public void mo3980e(C1720p c1720p) {
    }

    /* renamed from: y */
    public void mo3988y(AbstractC1593j abstractC1593j) {
    }
}
