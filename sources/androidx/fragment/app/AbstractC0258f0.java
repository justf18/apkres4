package androidx.fragment.app;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import androidx.activity.C0061a0;
import androidx.activity.result.AbstractC0087i;
import androidx.activity.result.C0084f;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import androidx.lifecycle.EnumC0320n;
import com.sekolah.cbt.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p015b5.C0525f;
import p084k3.C1196b;
import p126q.C1674u;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.f0 */
/* loaded from: classes.dex */
public abstract class AbstractC0258f0 {

    /* renamed from: A */
    public boolean f1529A;

    /* renamed from: B */
    public boolean f1530B;

    /* renamed from: C */
    public ArrayList f1531C;

    /* renamed from: D */
    public ArrayList f1532D;

    /* renamed from: E */
    public ArrayList f1533E;

    /* renamed from: F */
    public C0264i0 f1534F;

    /* renamed from: G */
    public final RunnableC0255e f1535G;

    /* renamed from: b */
    public boolean f1537b;

    /* renamed from: d */
    public ArrayList f1539d;

    /* renamed from: e */
    public ArrayList f1540e;

    /* renamed from: g */
    public C0061a0 f1542g;

    /* renamed from: k */
    public final C0170o2 f1546k;

    /* renamed from: l */
    public final CopyOnWriteArrayList f1547l;

    /* renamed from: m */
    public int f1548m;

    /* renamed from: n */
    public C0285t f1549n;

    /* renamed from: o */
    public AbstractC0000a f1550o;

    /* renamed from: p */
    public AbstractComponentCallbacksC0279q f1551p;

    /* renamed from: q */
    public AbstractComponentCallbacksC0279q f1552q;

    /* renamed from: r */
    public final C0292z f1553r;

    /* renamed from: s */
    public final C0525f f1554s;

    /* renamed from: t */
    public C0084f f1555t;

    /* renamed from: u */
    public C0084f f1556u;

    /* renamed from: v */
    public C0084f f1557v;

    /* renamed from: w */
    public ArrayDeque f1558w;

    /* renamed from: x */
    public boolean f1559x;

    /* renamed from: y */
    public boolean f1560y;

    /* renamed from: z */
    public boolean f1561z;

    /* renamed from: a */
    public final ArrayList f1536a = new ArrayList();

    /* renamed from: c */
    public final C0241u f1538c = new C0241u(2);

    /* renamed from: f */
    public final LayoutInflaterFactory2C0289w f1541f = new LayoutInflaterFactory2C0289w(this);

    /* renamed from: h */
    public final C0291y f1543h = new C0291y(this);

    /* renamed from: i */
    public final AtomicInteger f1544i = new AtomicInteger();

    /* renamed from: j */
    public final Map f1545j = Collections.synchronizedMap(new HashMap());

    public AbstractC0258f0() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new C0525f(this);
        this.f1546k = new C0170o2(this);
        this.f1547l = new CopyOnWriteArrayList();
        this.f1548m = -1;
        this.f1553r = new C0292z(this);
        this.f1554s = new C0525f(6);
        this.f1558w = new ArrayDeque();
        this.f1535G = new RunnableC0255e(2, this);
    }

    /* renamed from: A */
    public static boolean m907A(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        abstractComponentCallbacksC0279q.getClass();
        C0241u c0241u = abstractComponentCallbacksC0279q.f1683v.f1538c;
        c0241u.getClass();
        ArrayList arrayList = new ArrayList();
        for (C0272m0 c0272m0 : ((HashMap) c0241u.f1450e).values()) {
            if (c0272m0 != null) {
                arrayList.add(c0272m0.f1618c);
            } else {
                arrayList.add(null);
            }
        }
        int size = arrayList.size();
        boolean zM907A = false;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) obj;
            if (abstractComponentCallbacksC0279q2 != null) {
                zM907A = m907A(abstractComponentCallbacksC0279q2);
            }
            if (zM907A) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public static boolean m908B(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (abstractComponentCallbacksC0279q == null) {
            return true;
        }
        if (abstractComponentCallbacksC0279q.f1649D) {
            return abstractComponentCallbacksC0279q.f1681t == null || m908B(abstractComponentCallbacksC0279q.f1684w);
        }
        return false;
    }

    /* renamed from: C */
    public static boolean m909C(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (abstractComponentCallbacksC0279q == null) {
            return true;
        }
        AbstractC0258f0 abstractC0258f0 = abstractComponentCallbacksC0279q.f1681t;
        return abstractComponentCallbacksC0279q.equals(abstractC0258f0.f1552q) && m909C(abstractC0258f0.f1551p);
    }

    /* renamed from: z */
    public static boolean m910z(int i7) {
        return Log.isLoggable("FragmentManager", i7);
    }

    /* renamed from: D */
    public final void m911D(int i7, boolean z6) {
        C0285t c0285t;
        if (this.f1549n == null && i7 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z6 || i7 != this.f1548m) {
            this.f1548m = i7;
            C0241u c0241u = this.f1538c;
            HashMap map = (HashMap) c0241u.f1450e;
            ArrayList arrayList = (ArrayList) c0241u.f1449d;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C0272m0 c0272m0 = (C0272m0) map.get(((AbstractComponentCallbacksC0279q) obj).f1668g);
                if (c0272m0 != null) {
                    c0272m0.m983k();
                }
            }
            for (C0272m0 c0272m02 : map.values()) {
                if (c0272m02 != null) {
                    c0272m02.m983k();
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m02.f1618c;
                    if (abstractComponentCallbacksC0279q.f1675n && abstractComponentCallbacksC0279q.f1680s <= 0) {
                        c0241u.m859M(c0272m02);
                    }
                }
            }
            m924Q();
            if (this.f1559x && (c0285t = this.f1549n) != null && this.f1548m == 7) {
                c0285t.f1706o.supportInvalidateOptionsMenu();
                this.f1559x = false;
            }
        }
    }

    /* renamed from: E */
    public final void m912E() {
        if (this.f1549n == null) {
            return;
        }
        this.f1560y = false;
        this.f1561z = false;
        this.f1534F.f1584i = false;
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.f1683v.m912E();
            }
        }
    }

    /* renamed from: F */
    public final boolean m913F() {
        m945t(false);
        m944s(true);
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1552q;
        if (abstractComponentCallbacksC0279q != null && abstractComponentCallbacksC0279q.m993c().m913F()) {
            return true;
        }
        boolean zM914G = m914G(this.f1531C, this.f1532D, -1, 0);
        if (zM914G) {
            this.f1537b = true;
            try {
                m916I(this.f1531C, this.f1532D);
            } finally {
                m929d();
            }
        }
        m925R();
        if (this.f1530B) {
            this.f1530B = false;
            m924Q();
        }
        ((HashMap) this.f1538c.f1450e).values().removeAll(Collections.singleton(null));
        return zM914G;
    }

    /* renamed from: G */
    public final boolean m914G(ArrayList arrayList, ArrayList arrayList2, int i7, int i8) {
        int size;
        C0247a c0247a;
        ArrayList arrayList3 = this.f1539d;
        if (arrayList3 == null) {
            return false;
        }
        if (i7 < 0 && (i8 & 1) == 0) {
            int size2 = arrayList3.size() - 1;
            if (size2 < 0) {
                return false;
            }
            arrayList.add(this.f1539d.remove(size2));
            arrayList2.add(Boolean.TRUE);
            return true;
        }
        if (i7 >= 0) {
            size = arrayList3.size() - 1;
            while (size >= 0) {
                C0247a c0247a2 = (C0247a) this.f1539d.get(size);
                if (i7 >= 0 && i7 == c0247a2.f1496r) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return false;
            }
            if ((i8 & 1) != 0) {
                do {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    c0247a = (C0247a) this.f1539d.get(size);
                    if (i7 < 0) {
                        break;
                    }
                } while (i7 == c0247a.f1496r);
            }
        } else {
            size = -1;
        }
        if (size == this.f1539d.size() - 1) {
            return false;
        }
        for (int size3 = this.f1539d.size() - 1; size3 > size; size3--) {
            arrayList.add(this.f1539d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* renamed from: H */
    public final void m915H(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        boolean z6 = abstractComponentCallbacksC0279q.f1680s > 0;
        if (abstractComponentCallbacksC0279q.f1647B && z6) {
            return;
        }
        C0241u c0241u = this.f1538c;
        synchronized (((ArrayList) c0241u.f1449d)) {
            ((ArrayList) c0241u.f1449d).remove(abstractComponentCallbacksC0279q);
        }
        abstractComponentCallbacksC0279q.f1674m = false;
        if (m907A(abstractComponentCallbacksC0279q)) {
            this.f1559x = true;
        }
        abstractComponentCallbacksC0279q.f1675n = true;
        m923P(abstractComponentCallbacksC0279q);
    }

    /* renamed from: I */
    public final void m916I(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            if (!((C0247a) arrayList.get(i7)).f1493o) {
                if (i8 != i7) {
                    m946u(arrayList, arrayList2, i8, i7);
                }
                i8 = i7 + 1;
                if (((Boolean) arrayList2.get(i7)).booleanValue()) {
                    while (i8 < size && ((Boolean) arrayList2.get(i8)).booleanValue() && !((C0247a) arrayList.get(i8)).f1493o) {
                        i8++;
                    }
                }
                m946u(arrayList, arrayList2, i7, i8);
                i7 = i8 - 1;
            }
            i7++;
        }
        if (i8 != size) {
            m946u(arrayList, arrayList2, i8, size);
        }
    }

    /* renamed from: J */
    public final void m917J(Parcelable parcelable) {
        C0170o2 c0170o2;
        int i7;
        C0272m0 c0272m0;
        if (parcelable == null) {
            return;
        }
        C0262h0 c0262h0 = (C0262h0) parcelable;
        if (c0262h0.f1565c == null) {
            return;
        }
        C0241u c0241u = this.f1538c;
        ((HashMap) c0241u.f1450e).clear();
        ArrayList arrayList = c0262h0.f1565c;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            c0170o2 = this.f1546k;
            i7 = 2;
            if (i8 >= size) {
                break;
            }
            Object obj = arrayList.get(i8);
            i8++;
            C0268k0 c0268k0 = (C0268k0) obj;
            if (c0268k0 != null) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = (AbstractComponentCallbacksC0279q) this.f1534F.f1579d.get(c0268k0.f1588d);
                if (abstractComponentCallbacksC0279q != null) {
                    if (m910z(2)) {
                        abstractComponentCallbacksC0279q.toString();
                    }
                    c0272m0 = new C0272m0(c0170o2, c0241u, abstractComponentCallbacksC0279q, c0268k0);
                } else {
                    c0272m0 = new C0272m0(this.f1546k, this.f1538c, this.f1549n.f1703l.getClassLoader(), m949x(), c0268k0);
                }
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = c0272m0.f1618c;
                abstractComponentCallbacksC0279q2.f1681t = this;
                if (m910z(2)) {
                    abstractComponentCallbacksC0279q2.toString();
                }
                c0272m0.m985m(this.f1549n.f1703l.getClassLoader());
                c0241u.m858L(c0272m0);
                c0272m0.f1620e = this.f1548m;
            }
        }
        C0264i0 c0264i0 = this.f1534F;
        c0264i0.getClass();
        ArrayList arrayList2 = new ArrayList(c0264i0.f1579d.values());
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = (AbstractComponentCallbacksC0279q) obj2;
            if (((HashMap) c0241u.f1450e).get(abstractComponentCallbacksC0279q3.f1668g) == null) {
                if (m910z(2)) {
                    abstractComponentCallbacksC0279q3.toString();
                    Objects.toString(c0262h0.f1565c);
                }
                this.f1534F.m960c(abstractComponentCallbacksC0279q3);
                abstractComponentCallbacksC0279q3.f1681t = this;
                C0272m0 c0272m02 = new C0272m0(c0170o2, c0241u, abstractComponentCallbacksC0279q3);
                c0272m02.f1620e = 1;
                c0272m02.m983k();
                abstractComponentCallbacksC0279q3.f1675n = true;
                c0272m02.m983k();
            }
        }
        ArrayList arrayList3 = c0262h0.f1566d;
        ((ArrayList) c0241u.f1449d).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj3 = arrayList3.get(i10);
                i10++;
                String str = (String) obj3;
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM881s = c0241u.m881s(str);
                if (abstractComponentCallbacksC0279qM881s == null) {
                    throw new IllegalStateException(AbstractC2233g0.m4895b("No instantiated fragment for (", str, ")"));
                }
                if (m910z(2)) {
                    abstractComponentCallbacksC0279qM881s.toString();
                }
                c0241u.m874i(abstractComponentCallbacksC0279qM881s);
            }
        }
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q4 = null;
        if (c0262h0.f1567e != null) {
            this.f1539d = new ArrayList(c0262h0.f1567e.length);
            int i11 = 0;
            while (true) {
                C0249b[] c0249bArr = c0262h0.f1567e;
                if (i11 >= c0249bArr.length) {
                    break;
                }
                C0249b c0249b = c0249bArr[i11];
                int[] iArr = c0249b.f1498c;
                C0247a c0247a = new C0247a(this);
                int i12 = 0;
                int i13 = 0;
                while (i12 < iArr.length) {
                    C0276o0 c0276o0 = new C0276o0();
                    int i14 = i12 + 1;
                    c0276o0.f1634a = iArr[i12];
                    if (m910z(i7)) {
                        c0247a.toString();
                        int i15 = iArr[i14];
                    }
                    String str2 = (String) c0249b.f1499d.get(i13);
                    if (str2 != null) {
                        c0276o0.f1635b = c0241u.m881s(str2);
                    } else {
                        c0276o0.f1635b = abstractComponentCallbacksC0279q4;
                    }
                    int i16 = i7;
                    c0276o0.f1640g = EnumC0320n.values()[c0249b.f1500e[i13]];
                    c0276o0.f1641h = EnumC0320n.values()[c0249b.f1501f[i13]];
                    int i17 = iArr[i14];
                    c0276o0.f1636c = i17;
                    int i18 = iArr[i12 + 2];
                    c0276o0.f1637d = i18;
                    int i19 = i12 + 4;
                    int i20 = iArr[i12 + 3];
                    c0276o0.f1638e = i20;
                    i12 += 5;
                    int i21 = iArr[i19];
                    c0276o0.f1639f = i21;
                    c0247a.f1480b = i17;
                    c0247a.f1481c = i18;
                    c0247a.f1482d = i20;
                    c0247a.f1483e = i21;
                    c0247a.m900b(c0276o0);
                    i13++;
                    i7 = i16;
                    abstractComponentCallbacksC0279q4 = null;
                }
                int i22 = i7;
                c0247a.f1484f = c0249b.f1502g;
                c0247a.f1486h = c0249b.f1503h;
                c0247a.f1496r = c0249b.f1504i;
                c0247a.f1485g = true;
                c0247a.f1487i = c0249b.f1505j;
                c0247a.f1488j = c0249b.f1506k;
                c0247a.f1489k = c0249b.f1507l;
                c0247a.f1490l = c0249b.f1508m;
                c0247a.f1491m = c0249b.f1509n;
                c0247a.f1492n = c0249b.f1510o;
                c0247a.f1493o = c0249b.f1511p;
                c0247a.m901c(1);
                if (m910z(i22)) {
                    c0247a.toString();
                    PrintWriter printWriter = new PrintWriter(new C0280q0());
                    c0247a.m902d("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1539d.add(c0247a);
                i11++;
                i7 = i22;
                abstractComponentCallbacksC0279q4 = null;
            }
        } else {
            this.f1539d = null;
        }
        this.f1544i.set(c0262h0.f1568f);
        String str3 = c0262h0.f1569g;
        if (str3 != null) {
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279qM881s2 = c0241u.m881s(str3);
            this.f1552q = abstractComponentCallbacksC0279qM881s2;
            m939n(abstractComponentCallbacksC0279qM881s2);
        }
        ArrayList arrayList4 = c0262h0.f1570h;
        if (arrayList4 != null) {
            for (int i23 = 0; i23 < arrayList4.size(); i23++) {
                Bundle bundle = (Bundle) c0262h0.f1571i.get(i23);
                bundle.setClassLoader(this.f1549n.f1703l.getClassLoader());
                this.f1545j.put(arrayList4.get(i23), bundle);
            }
        }
        this.f1558w = new ArrayDeque(c0262h0.f1572j);
    }

    /* renamed from: K */
    public final C0262h0 m918K() {
        int i7;
        ArrayList arrayList;
        C0249b[] c0249bArr;
        int size;
        Iterator it = m930e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0263i c0263i = (C0263i) it.next();
            if (c0263i.f1577e) {
                c0263i.f1577e = false;
                c0263i.m955c();
            }
        }
        Iterator it2 = m930e().iterator();
        while (it2.hasNext()) {
            ((C0263i) it2.next()).m957e();
        }
        m945t(true);
        this.f1560y = true;
        this.f1534F.f1584i = true;
        C0241u c0241u = this.f1538c;
        c0241u.getClass();
        HashMap map = (HashMap) c0241u.f1450e;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            C0272m0 c0272m0 = (C0272m0) it3.next();
            if (c0272m0 != null) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
                C0268k0 c0268k0 = new C0268k0(abstractComponentCallbacksC0279q);
                if (abstractComponentCallbacksC0279q.f1664c <= -1 || c0268k0.f1599o != null) {
                    c0268k0.f1599o = abstractComponentCallbacksC0279q.f1665d;
                } else {
                    Bundle bundle = new Bundle();
                    abstractComponentCallbacksC0279q.mo967m(bundle);
                    abstractComponentCallbacksC0279q.f1662Q.m3601c(bundle);
                    C0262h0 c0262h0M918K = abstractComponentCallbacksC0279q.f1683v.m918K();
                    if (c0262h0M918K != null) {
                        bundle.putParcelable("android:support:fragments", c0262h0M918K);
                    }
                    c0272m0.f1616a.m573D(false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (abstractComponentCallbacksC0279q.f1652G != null) {
                        c0272m0.m987o();
                    }
                    if (abstractComponentCallbacksC0279q.f1666e != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", abstractComponentCallbacksC0279q.f1666e);
                    }
                    if (abstractComponentCallbacksC0279q.f1667f != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", abstractComponentCallbacksC0279q.f1667f);
                    }
                    if (!abstractComponentCallbacksC0279q.f1654I) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", abstractComponentCallbacksC0279q.f1654I);
                    }
                    c0268k0.f1599o = bundle2;
                    if (abstractComponentCallbacksC0279q.f1671j != null) {
                        if (bundle2 == null) {
                            c0268k0.f1599o = new Bundle();
                        }
                        c0268k0.f1599o.putString("android:target_state", abstractComponentCallbacksC0279q.f1671j);
                        int i8 = abstractComponentCallbacksC0279q.f1672k;
                        if (i8 != 0) {
                            c0268k0.f1599o.putInt("android:target_req_state", i8);
                        }
                    }
                }
                arrayList2.add(c0268k0);
                if (m910z(2)) {
                    Objects.toString(abstractComponentCallbacksC0279q);
                    Objects.toString(c0268k0.f1599o);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        C0241u c0241u2 = this.f1538c;
        synchronized (((ArrayList) c0241u2.f1449d)) {
            try {
                if (((ArrayList) c0241u2.f1449d).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) c0241u2.f1449d).size());
                    ArrayList arrayList3 = (ArrayList) c0241u2.f1449d;
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) obj;
                        arrayList.add(abstractComponentCallbacksC0279q2.f1668g);
                        if (m910z(2)) {
                            abstractComponentCallbacksC0279q2.toString();
                        }
                    }
                }
            } finally {
            }
        }
        ArrayList arrayList4 = this.f1539d;
        if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
            c0249bArr = null;
        } else {
            c0249bArr = new C0249b[size];
            for (i7 = 0; i7 < size; i7++) {
                c0249bArr[i7] = new C0249b((C0247a) this.f1539d.get(i7));
                if (m910z(2)) {
                    Objects.toString(this.f1539d.get(i7));
                }
            }
        }
        C0262h0 c0262h0 = new C0262h0();
        c0262h0.f1569g = null;
        ArrayList arrayList5 = new ArrayList();
        c0262h0.f1570h = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        c0262h0.f1571i = arrayList6;
        c0262h0.f1565c = arrayList2;
        c0262h0.f1566d = arrayList;
        c0262h0.f1567e = c0249bArr;
        c0262h0.f1568f = this.f1544i.get();
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = this.f1552q;
        if (abstractComponentCallbacksC0279q3 != null) {
            c0262h0.f1569g = abstractComponentCallbacksC0279q3.f1668g;
        }
        arrayList5.addAll(this.f1545j.keySet());
        arrayList6.addAll(this.f1545j.values());
        c0262h0.f1572j = new ArrayList(this.f1558w);
        return c0262h0;
    }

    /* renamed from: L */
    public final void m919L() {
        synchronized (this.f1536a) {
            try {
                if (this.f1536a.size() == 1) {
                    this.f1549n.f1704m.removeCallbacks(this.f1535G);
                    this.f1549n.f1704m.post(this.f1535G);
                    m925R();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: M */
    public final void m920M(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, boolean z6) {
        ViewGroup viewGroupM948w = m948w(abstractComponentCallbacksC0279q);
        if (viewGroupM948w == null || !(viewGroupM948w instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM948w).setDrawDisappearingViewsLast(!z6);
    }

    /* renamed from: N */
    public final void m921N(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, EnumC0320n enumC0320n) {
        if (abstractComponentCallbacksC0279q.equals(this.f1538c.m881s(abstractComponentCallbacksC0279q.f1668g)) && (abstractComponentCallbacksC0279q.f1682u == null || abstractComponentCallbacksC0279q.f1681t == this)) {
            abstractComponentCallbacksC0279q.f1658M = enumC0320n;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0279q + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: O */
    public final void m922O(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (abstractComponentCallbacksC0279q != null) {
            if (!abstractComponentCallbacksC0279q.equals(this.f1538c.m881s(abstractComponentCallbacksC0279q.f1668g)) || (abstractComponentCallbacksC0279q.f1682u != null && abstractComponentCallbacksC0279q.f1681t != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0279q + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = this.f1552q;
        this.f1552q = abstractComponentCallbacksC0279q;
        m939n(abstractComponentCallbacksC0279q2);
        m939n(this.f1552q);
    }

    /* renamed from: P */
    public final void m923P(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        ViewGroup viewGroupM948w = m948w(abstractComponentCallbacksC0279q);
        if (viewGroupM948w != null) {
            C0275o c0275o = abstractComponentCallbacksC0279q.f1655J;
            if ((c0275o == null ? 0 : c0275o.f1627e) + (c0275o == null ? 0 : c0275o.f1626d) + (c0275o == null ? 0 : c0275o.f1625c) + (c0275o == null ? 0 : c0275o.f1624b) > 0) {
                if (viewGroupM948w.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM948w.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC0279q);
                }
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) viewGroupM948w.getTag(R.id.visible_removing_fragment_view_tag);
                C0275o c0275o2 = abstractComponentCallbacksC0279q.f1655J;
                boolean z6 = c0275o2 != null ? c0275o2.f1623a : false;
                if (abstractComponentCallbacksC0279q2.f1655J == null) {
                    return;
                }
                abstractComponentCallbacksC0279q2.m992b().f1623a = z6;
            }
        }
    }

    /* renamed from: Q */
    public final void m924Q() {
        ArrayList arrayListM885w = this.f1538c.m885w();
        int size = arrayListM885w.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListM885w.get(i7);
            i7++;
            C0272m0 c0272m0 = (C0272m0) obj;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
            if (abstractComponentCallbacksC0279q.f1653H) {
                if (this.f1537b) {
                    this.f1530B = true;
                } else {
                    abstractComponentCallbacksC0279q.f1653H = false;
                    c0272m0.m983k();
                }
            }
        }
    }

    /* renamed from: R */
    public final void m925R() {
        synchronized (this.f1536a) {
            try {
                if (!this.f1536a.isEmpty()) {
                    this.f1543h.setEnabled(true);
                    return;
                }
                C0291y c0291y = this.f1543h;
                ArrayList arrayList = this.f1539d;
                c0291y.setEnabled((arrayList != null ? arrayList.size() : 0) > 0 && m909C(this.f1551p));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final C0272m0 m926a(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        C0272m0 c0272m0M931f = m931f(abstractComponentCallbacksC0279q);
        abstractComponentCallbacksC0279q.f1681t = this;
        C0241u c0241u = this.f1538c;
        c0241u.m858L(c0272m0M931f);
        if (!abstractComponentCallbacksC0279q.f1647B) {
            c0241u.m874i(abstractComponentCallbacksC0279q);
            abstractComponentCallbacksC0279q.f1675n = false;
            if (abstractComponentCallbacksC0279q.f1652G == null) {
                abstractComponentCallbacksC0279q.f1656K = false;
            }
            if (m907A(abstractComponentCallbacksC0279q)) {
                this.f1559x = true;
            }
        }
        return c0272m0M931f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m927b(C0285t c0285t, AbstractC0000a abstractC0000a, AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (this.f1549n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1549n = c0285t;
        this.f1550o = abstractC0000a;
        this.f1551p = abstractComponentCallbacksC0279q;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1547l;
        if (abstractComponentCallbacksC0279q != 0) {
            copyOnWriteArrayList.add(new C0248a0(abstractComponentCallbacksC0279q));
        } else if (c0285t != null) {
            copyOnWriteArrayList.add(c0285t);
        }
        if (this.f1551p != null) {
            m925R();
        }
        if (c0285t != null) {
            C0061a0 onBackPressedDispatcher = c0285t.f1706o.getOnBackPressedDispatcher();
            this.f1542g = onBackPressedDispatcher;
            onBackPressedDispatcher.m135a(abstractComponentCallbacksC0279q != 0 ? abstractComponentCallbacksC0279q : c0285t, this.f1543h);
        }
        if (abstractComponentCallbacksC0279q != 0) {
            C0264i0 c0264i0 = abstractComponentCallbacksC0279q.f1681t.f1534F;
            HashMap map = c0264i0.f1580e;
            C0264i0 c0264i02 = (C0264i0) map.get(abstractComponentCallbacksC0279q.f1668g);
            if (c0264i02 == null) {
                c0264i02 = new C0264i0(c0264i0.f1582g);
                map.put(abstractComponentCallbacksC0279q.f1668g, c0264i02);
            }
            this.f1534F = c0264i02;
        } else if (c0285t != null) {
            C0241u c0241u = new C0241u(c0285t.f1706o.getViewModelStore(), C0264i0.f1578j);
            String canonicalName = C0264i0.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f1534F = (C0264i0) c0241u.m883u(C0264i0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            this.f1534F = new C0264i0(false);
        }
        C0264i0 c0264i03 = this.f1534F;
        c0264i03.f1584i = this.f1560y || this.f1561z;
        this.f1538c.f1451f = c0264i03;
        C0285t c0285t2 = this.f1549n;
        if (c0285t2 != null) {
            AbstractC0087i activityResultRegistry = c0285t2.f1706o.getActivityResultRegistry();
            String str = "FragmentManager:" + (abstractComponentCallbacksC0279q != 0 ? AbstractC0068h.m152l(new StringBuilder(), abstractComponentCallbacksC0279q.f1668g, ":") : HttpUrl.FRAGMENT_ENCODE_SET);
            this.f1555t = activityResultRegistry.m174d(AbstractC0068h.m150j(str, "StartActivityForResult"), new C0250b0(2), new C0290x(this, 2));
            this.f1556u = activityResultRegistry.m174d(AbstractC0068h.m150j(str, "StartIntentSenderForResult"), new C0250b0(0), new C0290x(this, 0));
            this.f1557v = activityResultRegistry.m174d(AbstractC0068h.m150j(str, "RequestPermissions"), new C0250b0(1), new C0290x(this, 1));
        }
    }

    /* renamed from: c */
    public final void m928c(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        if (abstractComponentCallbacksC0279q.f1647B) {
            abstractComponentCallbacksC0279q.f1647B = false;
            if (abstractComponentCallbacksC0279q.f1674m) {
                return;
            }
            this.f1538c.m874i(abstractComponentCallbacksC0279q);
            if (m910z(2)) {
                abstractComponentCallbacksC0279q.toString();
            }
            if (m907A(abstractComponentCallbacksC0279q)) {
                this.f1559x = true;
            }
        }
    }

    /* renamed from: d */
    public final void m929d() {
        this.f1537b = false;
        this.f1532D.clear();
        this.f1531C.clear();
    }

    /* renamed from: e */
    public final HashSet m930e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListM885w = this.f1538c.m885w();
        int size = arrayListM885w.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListM885w.get(i7);
            i7++;
            ViewGroup viewGroup = ((C0272m0) obj).f1618c.f1651F;
            if (viewGroup != null) {
                hashSet.add(C0263i.m952f(viewGroup, m950y()));
            }
        }
        return hashSet;
    }

    /* renamed from: f */
    public final C0272m0 m931f(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        String str = abstractComponentCallbacksC0279q.f1668g;
        C0241u c0241u = this.f1538c;
        C0272m0 c0272m0 = (C0272m0) ((HashMap) c0241u.f1450e).get(str);
        if (c0272m0 != null) {
            return c0272m0;
        }
        C0272m0 c0272m02 = new C0272m0(this.f1546k, c0241u, abstractComponentCallbacksC0279q);
        c0272m02.m985m(this.f1549n.f1703l.getClassLoader());
        c0272m02.f1620e = this.f1548m;
        return c0272m02;
    }

    /* renamed from: g */
    public final void m932g(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (m910z(2)) {
            Objects.toString(abstractComponentCallbacksC0279q);
        }
        if (abstractComponentCallbacksC0279q.f1647B) {
            return;
        }
        abstractComponentCallbacksC0279q.f1647B = true;
        if (abstractComponentCallbacksC0279q.f1674m) {
            if (m910z(2)) {
                abstractComponentCallbacksC0279q.toString();
            }
            C0241u c0241u = this.f1538c;
            synchronized (((ArrayList) c0241u.f1449d)) {
                ((ArrayList) c0241u.f1449d).remove(abstractComponentCallbacksC0279q);
            }
            abstractComponentCallbacksC0279q.f1674m = false;
            if (m907A(abstractComponentCallbacksC0279q)) {
                this.f1559x = true;
            }
            m923P(abstractComponentCallbacksC0279q);
        }
    }

    /* renamed from: h */
    public final void m933h() {
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.f1650E = true;
                abstractComponentCallbacksC0279q.f1683v.m933h();
            }
        }
    }

    /* renamed from: i */
    public final boolean m934i() {
        if (this.f1548m >= 1) {
            for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
                if (abstractComponentCallbacksC0279q != null) {
                    if (!abstractComponentCallbacksC0279q.f1646A ? abstractComponentCallbacksC0279q.f1683v.m934i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m935j() {
        if (this.f1548m < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z6 = false;
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null && m908B(abstractComponentCallbacksC0279q)) {
                if (!abstractComponentCallbacksC0279q.f1646A ? abstractComponentCallbacksC0279q.f1683v.m935j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC0279q);
                    z6 = true;
                }
            }
        }
        if (this.f1540e != null) {
            for (int i7 = 0; i7 < this.f1540e.size(); i7++) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) this.f1540e.get(i7);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC0279q2)) {
                    abstractComponentCallbacksC0279q2.getClass();
                }
            }
        }
        this.f1540e = arrayList;
        return z6;
    }

    /* renamed from: k */
    public final void m936k() {
        this.f1529A = true;
        m945t(true);
        Iterator it = m930e().iterator();
        while (it.hasNext()) {
            ((C0263i) it.next()).m957e();
        }
        m941p(-1);
        this.f1549n = null;
        this.f1550o = null;
        this.f1551p = null;
        if (this.f1542g != null) {
            this.f1543h.remove();
            this.f1542g = null;
        }
        C0084f c0084f = this.f1555t;
        if (c0084f != null) {
            c0084f.f164c.m176f(c0084f.f162a);
            C0084f c0084f2 = this.f1556u;
            c0084f2.f164c.m176f(c0084f2.f162a);
            C0084f c0084f3 = this.f1557v;
            c0084f3.f164c.m176f(c0084f3.f162a);
        }
    }

    /* renamed from: l */
    public final boolean m937l() {
        if (this.f1548m >= 1) {
            for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
                if (abstractComponentCallbacksC0279q != null) {
                    if (!abstractComponentCallbacksC0279q.f1646A ? abstractComponentCallbacksC0279q.f1683v.m937l() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public final void m938m() {
        if (this.f1548m < 1) {
            return;
        }
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null && !abstractComponentCallbacksC0279q.f1646A) {
                abstractComponentCallbacksC0279q.f1683v.m938m();
            }
        }
    }

    /* renamed from: n */
    public final void m939n(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        if (abstractComponentCallbacksC0279q != null) {
            if (abstractComponentCallbacksC0279q.equals(this.f1538c.m881s(abstractComponentCallbacksC0279q.f1668g))) {
                abstractComponentCallbacksC0279q.f1681t.getClass();
                boolean zM909C = m909C(abstractComponentCallbacksC0279q);
                Boolean bool = abstractComponentCallbacksC0279q.f1673l;
                if (bool == null || bool.booleanValue() != zM909C) {
                    abstractComponentCallbacksC0279q.f1673l = Boolean.valueOf(zM909C);
                    C0260g0 c0260g0 = abstractComponentCallbacksC0279q.f1683v;
                    c0260g0.m925R();
                    c0260g0.m939n(c0260g0.f1552q);
                }
            }
        }
    }

    /* renamed from: o */
    public final boolean m940o() {
        boolean z6 = false;
        if (this.f1548m < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null && m908B(abstractComponentCallbacksC0279q)) {
                if (!abstractComponentCallbacksC0279q.f1646A ? abstractComponentCallbacksC0279q.f1683v.m940o() : false) {
                    z6 = true;
                }
            }
        }
        return z6;
    }

    /* renamed from: p */
    public final void m941p(int i7) {
        try {
            this.f1537b = true;
            for (C0272m0 c0272m0 : ((HashMap) this.f1538c.f1450e).values()) {
                if (c0272m0 != null) {
                    c0272m0.f1620e = i7;
                }
            }
            m911D(i7, false);
            Iterator it = m930e().iterator();
            while (it.hasNext()) {
                ((C0263i) it.next()).m957e();
            }
            this.f1537b = false;
            m945t(true);
        } catch (Throwable th) {
            this.f1537b = false;
            throw th;
        }
    }

    /* renamed from: q */
    public final void m942q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strM150j = AbstractC0068h.m150j(str, "    ");
        C0241u c0241u = this.f1538c;
        ArrayList arrayList = (ArrayList) c0241u.f1449d;
        String strM150j2 = AbstractC0068h.m150j(str, "    ");
        HashMap map = (HashMap) c0241u.f1450e;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0272m0 c0272m0 : map.values()) {
                printWriter.print(str);
                if (c0272m0 != null) {
                    AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0272m0.f1618c;
                    printWriter.println(abstractComponentCallbacksC0279q);
                    abstractComponentCallbacksC0279q.getClass();
                    printWriter.print(strM150j2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0279q.f1685x));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(abstractComponentCallbacksC0279q.f1686y));
                    printWriter.print(" mTag=");
                    printWriter.println(abstractComponentCallbacksC0279q.f1687z);
                    printWriter.print(strM150j2);
                    printWriter.print("mState=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1664c);
                    printWriter.print(" mWho=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1668g);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(abstractComponentCallbacksC0279q.f1680s);
                    printWriter.print(strM150j2);
                    printWriter.print("mAdded=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1674m);
                    printWriter.print(" mRemoving=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1675n);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1676o);
                    printWriter.print(" mInLayout=");
                    printWriter.println(abstractComponentCallbacksC0279q.f1677p);
                    printWriter.print(strM150j2);
                    printWriter.print("mHidden=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1646A);
                    printWriter.print(" mDetached=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1647B);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1649D);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(strM150j2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(abstractComponentCallbacksC0279q.f1648C);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(abstractComponentCallbacksC0279q.f1654I);
                    if (abstractComponentCallbacksC0279q.f1681t != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1681t);
                    }
                    if (abstractComponentCallbacksC0279q.f1682u != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mHost=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1682u);
                    }
                    if (abstractComponentCallbacksC0279q.f1684w != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1684w);
                    }
                    if (abstractComponentCallbacksC0279q.f1669h != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mArguments=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1669h);
                    }
                    if (abstractComponentCallbacksC0279q.f1665d != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1665d);
                    }
                    if (abstractComponentCallbacksC0279q.f1666e != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1666e);
                    }
                    if (abstractComponentCallbacksC0279q.f1667f != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1667f);
                    }
                    Object objM881s = abstractComponentCallbacksC0279q.f1670i;
                    if (objM881s == null) {
                        AbstractC0258f0 abstractC0258f0 = abstractComponentCallbacksC0279q.f1681t;
                        objM881s = (abstractC0258f0 == null || (str2 = abstractComponentCallbacksC0279q.f1671j) == null) ? null : abstractC0258f0.f1538c.m881s(str2);
                    }
                    if (objM881s != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mTarget=");
                        printWriter.print(objM881s);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1672k);
                    }
                    printWriter.print(strM150j2);
                    printWriter.print("mPopDirection=");
                    C0275o c0275o = abstractComponentCallbacksC0279q.f1655J;
                    printWriter.println(c0275o == null ? false : c0275o.f1623a);
                    C0275o c0275o2 = abstractComponentCallbacksC0279q.f1655J;
                    if ((c0275o2 == null ? 0 : c0275o2.f1624b) != 0) {
                        printWriter.print(strM150j2);
                        printWriter.print("getEnterAnim=");
                        C0275o c0275o3 = abstractComponentCallbacksC0279q.f1655J;
                        printWriter.println(c0275o3 == null ? 0 : c0275o3.f1624b);
                    }
                    C0275o c0275o4 = abstractComponentCallbacksC0279q.f1655J;
                    if ((c0275o4 == null ? 0 : c0275o4.f1625c) != 0) {
                        printWriter.print(strM150j2);
                        printWriter.print("getExitAnim=");
                        C0275o c0275o5 = abstractComponentCallbacksC0279q.f1655J;
                        printWriter.println(c0275o5 == null ? 0 : c0275o5.f1625c);
                    }
                    C0275o c0275o6 = abstractComponentCallbacksC0279q.f1655J;
                    if ((c0275o6 == null ? 0 : c0275o6.f1626d) != 0) {
                        printWriter.print(strM150j2);
                        printWriter.print("getPopEnterAnim=");
                        C0275o c0275o7 = abstractComponentCallbacksC0279q.f1655J;
                        printWriter.println(c0275o7 == null ? 0 : c0275o7.f1626d);
                    }
                    C0275o c0275o8 = abstractComponentCallbacksC0279q.f1655J;
                    if ((c0275o8 == null ? 0 : c0275o8.f1627e) != 0) {
                        printWriter.print(strM150j2);
                        printWriter.print("getPopExitAnim=");
                        C0275o c0275o9 = abstractComponentCallbacksC0279q.f1655J;
                        printWriter.println(c0275o9 == null ? 0 : c0275o9.f1627e);
                    }
                    if (abstractComponentCallbacksC0279q.f1651F != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mContainer=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1651F);
                    }
                    if (abstractComponentCallbacksC0279q.f1652G != null) {
                        printWriter.print(strM150j2);
                        printWriter.print("mView=");
                        printWriter.println(abstractComponentCallbacksC0279q.f1652G);
                    }
                    if (abstractComponentCallbacksC0279q.m994d() != null) {
                        C0241u c0241u2 = new C0241u(abstractComponentCallbacksC0279q.getViewModelStore(), C1196b.f6141e);
                        String canonicalName = C1196b.class.getCanonicalName();
                        if (canonicalName == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        C1674u c1674u = ((C1196b) c0241u2.m883u(C1196b.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f6142d;
                        if (c1674u.f7237e > 0) {
                            printWriter.print(strM150j2);
                            printWriter.println("Loaders:");
                            if (c1674u.f7237e > 0) {
                                if (c1674u.f7236d[0] != null) {
                                    throw new ClassCastException();
                                }
                                printWriter.print(strM150j2);
                                printWriter.print("  #");
                                printWriter.print(c1674u.f7235c[0]);
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(strM150j2);
                    printWriter.println("Child " + abstractComponentCallbacksC0279q.f1683v + ":");
                    abstractComponentCallbacksC0279q.f1683v.m942q(AbstractC0068h.m150j(strM150j2, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i7 = 0; i7 < size3; i7++) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = (AbstractComponentCallbacksC0279q) arrayList.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0279q2.toString());
            }
        }
        ArrayList arrayList2 = this.f1540e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i8 = 0; i8 < size2; i8++) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q3 = (AbstractComponentCallbacksC0279q) this.f1540e.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(abstractComponentCallbacksC0279q3.toString());
            }
        }
        ArrayList arrayList3 = this.f1539d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i9 = 0; i9 < size; i9++) {
                C0247a c0247a = (C0247a) this.f1539d.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(c0247a.toString());
                c0247a.m902d(strM150j, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1544i.get());
        synchronized (this.f1536a) {
            try {
                int size4 = this.f1536a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i10 = 0; i10 < size4; i10++) {
                        Object obj = (InterfaceC0254d0) this.f1536a.get(i10);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i10);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1549n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1550o);
        if (this.f1551p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1551p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1548m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1560y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1561z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f1529A);
        if (this.f1559x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1559x);
        }
    }

    /* renamed from: r */
    public final void m943r(InterfaceC0254d0 interfaceC0254d0, boolean z6) {
        if (!z6) {
            if (this.f1549n == null) {
                if (!this.f1529A) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f1560y || this.f1561z) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1536a) {
            try {
                if (this.f1549n == null) {
                    if (!z6) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1536a.add(interfaceC0254d0);
                    m919L();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: s */
    public final void m944s(boolean z6) {
        if (this.f1537b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1549n == null) {
            if (!this.f1529A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1549n.f1704m.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z6 && (this.f1560y || this.f1561z)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1531C == null) {
            this.f1531C = new ArrayList();
            this.f1532D = new ArrayList();
        }
        this.f1537b = false;
    }

    /* renamed from: t */
    public final boolean m945t(boolean z6) {
        boolean zMo899a;
        m944s(z6);
        boolean z7 = false;
        while (true) {
            ArrayList arrayList = this.f1531C;
            ArrayList arrayList2 = this.f1532D;
            synchronized (this.f1536a) {
                try {
                    if (this.f1536a.isEmpty()) {
                        zMo899a = false;
                    } else {
                        int size = this.f1536a.size();
                        zMo899a = false;
                        for (int i7 = 0; i7 < size; i7++) {
                            zMo899a |= ((InterfaceC0254d0) this.f1536a.get(i7)).mo899a(arrayList, arrayList2);
                        }
                        this.f1536a.clear();
                        this.f1549n.f1704m.removeCallbacks(this.f1535G);
                    }
                } finally {
                }
            }
            if (!zMo899a) {
                break;
            }
            z7 = true;
            this.f1537b = true;
            try {
                m916I(this.f1531C, this.f1532D);
            } finally {
                m929d();
            }
        }
        m925R();
        if (this.f1530B) {
            this.f1530B = false;
            m924Q();
        }
        ((HashMap) this.f1538c.f1450e).values().removeAll(Collections.singleton(null));
        return z7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1551p;
        if (abstractComponentCallbacksC0279q != null) {
            sb.append(abstractComponentCallbacksC0279q.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f1551p)));
            sb.append("}");
        } else {
            C0285t c0285t = this.f1549n;
            if (c0285t != null) {
                sb.append(c0285t.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f1549n)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m946u(java.util.ArrayList r25, java.util.ArrayList r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.AbstractC0258f0.m946u(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    /* renamed from: v */
    public final AbstractComponentCallbacksC0279q m947v(int i7) {
        C0241u c0241u = this.f1538c;
        ArrayList arrayList = (ArrayList) c0241u.f1449d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = (AbstractComponentCallbacksC0279q) arrayList.get(size);
            if (abstractComponentCallbacksC0279q != null && abstractComponentCallbacksC0279q.f1685x == i7) {
                return abstractComponentCallbacksC0279q;
            }
        }
        for (C0272m0 c0272m0 : ((HashMap) c0241u.f1450e).values()) {
            if (c0272m0 != null) {
                AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q2 = c0272m0.f1618c;
                if (abstractComponentCallbacksC0279q2.f1685x == i7) {
                    return abstractComponentCallbacksC0279q2;
                }
            }
        }
        return null;
    }

    /* renamed from: w */
    public final ViewGroup m948w(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        ViewGroup viewGroup = abstractComponentCallbacksC0279q.f1651F;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC0279q.f1686y <= 0 || !this.f1550o.mo59b0()) {
            return null;
        }
        View viewMo58a0 = this.f1550o.mo58a0(abstractComponentCallbacksC0279q.f1686y);
        if (viewMo58a0 instanceof ViewGroup) {
            return (ViewGroup) viewMo58a0;
        }
        return null;
    }

    /* renamed from: x */
    public final C0292z m949x() {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1551p;
        return abstractComponentCallbacksC0279q != null ? abstractComponentCallbacksC0279q.f1681t.m949x() : this.f1553r;
    }

    /* renamed from: y */
    public final C0525f m950y() {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1551p;
        return abstractComponentCallbacksC0279q != null ? abstractComponentCallbacksC0279q.f1681t.m950y() : this.f1554s;
    }
}
