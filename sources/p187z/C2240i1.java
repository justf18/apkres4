package p187z;

import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0172p0;
import androidx.compose.p008ui.platform.C0210y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicReference;
import p010b0.C0412d;
import p011b1.C0451r;
import p033e0.C0737b;
import p065i0.AbstractC0986g;
import p065i0.AbstractC0992m;
import p065i0.C0982c;
import p065i0.C0987h;
import p071i6.AbstractC1074v;
import p071i6.C1034f;
import p071i6.C1066r;
import p071i6.C1071t0;
import p071i6.InterfaceC1031e;
import p071i6.InterfaceC1065q0;
import p074j1.C1106f;
import p093l5.C1381d;
import p093l5.C1386i;
import p094l6.C1395d0;
import p101m5.AbstractC1446l;
import p101m5.C1454t;
import p102m6.AbstractC1460c;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p134r.C1732b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.i1 */
/* loaded from: classes.dex */
public final class C2240i1 extends AbstractC2259p {

    /* renamed from: v */
    public static final C1395d0 f9164v;

    /* renamed from: w */
    public static final AtomicReference f9165w;

    /* renamed from: a */
    public final C2229f f9166a;

    /* renamed from: b */
    public final Object f9167b;

    /* renamed from: c */
    public InterfaceC1065q0 f9168c;

    /* renamed from: d */
    public Throwable f9169d;

    /* renamed from: e */
    public final ArrayList f9170e;

    /* renamed from: f */
    public Object f9171f;

    /* renamed from: g */
    public C0412d f9172g;

    /* renamed from: h */
    public final ArrayList f9173h;

    /* renamed from: i */
    public final ArrayList f9174i;

    /* renamed from: j */
    public final ArrayList f9175j;

    /* renamed from: k */
    public final LinkedHashMap f9176k;

    /* renamed from: l */
    public final LinkedHashMap f9177l;

    /* renamed from: m */
    public ArrayList f9178m;

    /* renamed from: n */
    public LinkedHashSet f9179n;

    /* renamed from: o */
    public C1034f f9180o;

    /* renamed from: p */
    public C1732b f9181p;

    /* renamed from: q */
    public boolean f9182q;

    /* renamed from: r */
    public final C1395d0 f9183r;

    /* renamed from: s */
    public final C1071t0 f9184s;

    /* renamed from: t */
    public final InterfaceC1639i f9185t;

    /* renamed from: u */
    public final C2251m0 f9186u;

    static {
        Object obj = C0737b.f4739f;
        if (obj == null) {
            obj = AbstractC1460c.f6728b;
        }
        f9164v = new C1395d0(obj);
        f9165w = new AtomicReference(Boolean.FALSE);
    }

    public C2240i1(InterfaceC1639i interfaceC1639i) {
        C2229f c2229f = new C2229f(new C0140h0(15, this));
        this.f9166a = c2229f;
        this.f9167b = new Object();
        this.f9170e = new ArrayList();
        this.f9172g = new C0412d();
        this.f9173h = new ArrayList();
        this.f9174i = new ArrayList();
        this.f9175j = new ArrayList();
        this.f9176k = new LinkedHashMap();
        this.f9177l = new LinkedHashMap();
        this.f9183r = new C1395d0(EnumC2228e1.f9115e);
        C1071t0 c1071t0 = new C1071t0((InterfaceC1065q0) interfaceC1639i.mo358l(C1066r.f5748d));
        c1071t0.m2938I(false, true, new C0172p0(18, this));
        this.f9184s = c1071t0;
        this.f9185t = interfaceC1639i.mo360q(c2229f).mo360q(c1071t0);
        this.f9186u = new C2251m0(7);
    }

    /* renamed from: a */
    public static final C2265r m4902a(C2240i1 c2240i1, C2265r c2265r, C0412d c0412d) {
        LinkedHashSet linkedHashSet;
        C0982c c0982cMo2732A;
        if (!c2265r.f9296r.f9201B && !c2265r.f9297s && ((linkedHashSet = c2240i1.f9179n) == null || !linkedHashSet.contains(c2265r))) {
            C0172p0 c0172p0 = new C0172p0(19, c2265r);
            C1106f c1106f = new C1106f(6, c2265r, c0412d);
            AbstractC0986g abstractC0986gM2773j = AbstractC0992m.m2773j();
            C0982c c0982c = abstractC0986gM2773j instanceof C0982c ? (C0982c) abstractC0986gM2773j : null;
            if (c0982c == null || (c0982cMo2732A = c0982c.mo2732A(c0172p0, c1106f)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC0986g abstractC0986gM2756j = c0982cMo2732A.m2756j();
                if (c0412d != null) {
                    try {
                        if (c0412d.m1425c()) {
                            C0451r c0451r = new C0451r(4, c0412d, c2265r);
                            C2250m c2250m = c2265r.f9296r;
                            if (c2250m.f9201B) {
                                AbstractC2253n.m4974p("Preparing a composition while composing is not supported");
                                throw null;
                            }
                            c2250m.f9201B = true;
                            try {
                                c0451r.invoke();
                                c2250m.f9201B = false;
                            } catch (Throwable th) {
                                c2250m.f9201B = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        AbstractC0986g.m2752p(abstractC0986gM2756j);
                        throw th2;
                    }
                }
                boolean zM5017r = c2265r.m5017r();
                AbstractC0986g.m2752p(abstractC0986gM2756j);
                if (zM5017r) {
                    return c2265r;
                }
            } finally {
                m4904c(c0982cMo2732A);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m4903b(C2240i1 c2240i1) {
        List listM4910h;
        synchronized (c2240i1.f9167b) {
            boolean z6 = true;
            if (c2240i1.f9172g.isEmpty()) {
                if (c2240i1.f9173h.isEmpty() && !c2240i1.m4908f()) {
                    z6 = false;
                }
                return z6;
            }
            C0412d c0412d = c2240i1.f9172g;
            c2240i1.f9172g = new C0412d();
            synchronized (c2240i1.f9167b) {
                listM4910h = c2240i1.m4910h();
            }
            try {
                int size = listM4910h.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((C2265r) listM4910h.get(i7)).m5019t(c0412d);
                    if (((EnumC2228e1) c2240i1.f9183r.getValue()).compareTo(EnumC2228e1.f9114d) <= 0) {
                        break;
                    }
                }
                c2240i1.f9172g = new C0412d();
                synchronized (c2240i1.f9167b) {
                    if (c2240i1.m4907e() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (c2240i1.f9173h.isEmpty() && !c2240i1.m4908f()) {
                        z6 = false;
                    }
                }
                return z6;
            } catch (Throwable th) {
                synchronized (c2240i1.f9167b) {
                    c2240i1.f9172g.m1423a(c0412d);
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public static void m4904c(C0982c c0982c) {
        try {
            if (c0982c.mo2738v() instanceof C0987h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            c0982c.mo2733c();
        }
    }

    /* renamed from: i */
    public static final void m4905i(ArrayList arrayList, C2240i1 c2240i1, C2265r c2265r) {
        arrayList.clear();
        synchronized (c2240i1.f9167b) {
            Iterator it = c2240i1.f9175j.iterator();
            if (it.hasNext()) {
                ((AbstractC2260p0) it.next()).getClass();
                throw null;
            }
        }
    }

    /* renamed from: d */
    public final void m4906d() {
        synchronized (this.f9167b) {
            if (((EnumC2228e1) this.f9183r.getValue()).compareTo(EnumC2228e1.f9117g) >= 0) {
                C1395d0 c1395d0 = this.f9183r;
                EnumC2228e1 enumC2228e1 = EnumC2228e1.f9114d;
                c1395d0.getClass();
                c1395d0.m3396h(null, enumC2228e1);
            }
        }
        this.f9184s.mo2903c(null);
    }

    /* renamed from: e */
    public final InterfaceC1031e m4907e() {
        C1395d0 c1395d0 = this.f9183r;
        int iCompareTo = ((EnumC2228e1) c1395d0.getValue()).compareTo(EnumC2228e1.f9114d);
        ArrayList arrayList = this.f9175j;
        ArrayList arrayList2 = this.f9174i;
        ArrayList arrayList3 = this.f9173h;
        if (iCompareTo <= 0) {
            this.f9170e.clear();
            this.f9171f = C1454t.f6719c;
            this.f9172g = new C0412d();
            arrayList3.clear();
            arrayList2.clear();
            arrayList.clear();
            this.f9178m = null;
            C1034f c1034f = this.f9180o;
            if (c1034f != null) {
                c1034f.m2869n(null);
            }
            this.f9180o = null;
            this.f9181p = null;
            return null;
        }
        C1732b c1732b = this.f9181p;
        EnumC2228e1 enumC2228e1 = EnumC2228e1.f9118h;
        EnumC2228e1 enumC2228e12 = EnumC2228e1.f9115e;
        if (c1732b == null) {
            if (this.f9168c == null) {
                this.f9172g = new C0412d();
                arrayList3.clear();
                if (m4908f()) {
                    enumC2228e12 = EnumC2228e1.f9116f;
                }
            } else {
                enumC2228e12 = (arrayList3.isEmpty() && !this.f9172g.m1425c() && arrayList2.isEmpty() && arrayList.isEmpty() && !m4908f()) ? EnumC2228e1.f9117g : enumC2228e1;
            }
        }
        c1395d0.getClass();
        c1395d0.m3396h(null, enumC2228e12);
        if (enumC2228e12 != enumC2228e1) {
            return null;
        }
        C1034f c1034f2 = this.f9180o;
        this.f9180o = null;
        return c1034f2;
    }

    /* renamed from: f */
    public final boolean m4908f() {
        boolean zIsEmpty;
        if (this.f9182q) {
            return false;
        }
        C2229f c2229f = this.f9166a;
        synchronized (c2229f.f9121d) {
            zIsEmpty = c2229f.f9123f.isEmpty();
        }
        return !zIsEmpty;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4909g() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f9167b
            monitor-enter(r0)
            b0.d r1 = r2.f9172g     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.m1425c()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            java.util.ArrayList r1 = r2.f9173h     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1e
            boolean r1 = r2.m4908f()     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1a
            goto L1e
        L1a:
            r1 = 0
            goto L1f
        L1c:
            r1 = move-exception
            goto L21
        L1e:
            r1 = 1
        L1f:
            monitor-exit(r0)
            return r1
        L21:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2240i1.m4909g():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: h */
    public final List m4910h() {
        Object obj = this.f9171f;
        ?? r02 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f9170e;
            RandomAccess arrayList2 = arrayList.isEmpty() ? C1454t.f6719c : new ArrayList(arrayList);
            this.f9171f = arrayList2;
            r02 = arrayList2;
        }
        return r02;
    }

    /* renamed from: j */
    public final List m4911j(List list, C0412d c0412d) {
        C0982c c0982cMo2732A;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Object obj2 = list.get(i8);
            ((AbstractC2260p0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C2265r c2265r = (C2265r) entry.getKey();
            List list2 = (List) entry.getValue();
            AbstractC2253n.m4981w(!c2265r.f9296r.f9201B);
            C0172p0 c0172p0 = new C0172p0(19, c2265r);
            C1106f c1106f = new C1106f(6, c2265r, c0412d);
            AbstractC0986g abstractC0986gM2773j = AbstractC0992m.m2773j();
            Object obj3 = null;
            C0982c c0982c = abstractC0986gM2773j instanceof C0982c ? (C0982c) abstractC0986gM2773j : null;
            if (c0982c == null || (c0982cMo2732A = c0982c.mo2732A(c0172p0, c1106f)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC0986g abstractC0986gM2756j = c0982cMo2732A.m2756j();
                try {
                    synchronized (this.f9167b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i9 = i7;
                        while (i9 < size2) {
                            AbstractC2260p0 abstractC2260p0 = (AbstractC2260p0) list2.get(i9);
                            LinkedHashMap linkedHashMap = this.f9176k;
                            abstractC2260p0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i7);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new C1381d(abstractC2260p0, obj));
                            i9++;
                            i7 = 0;
                        }
                    }
                    c2265r.m5012m(arrayList);
                    m4904c(c0982cMo2732A);
                    i7 = 0;
                } finally {
                    AbstractC0986g.m2752p(abstractC0986gM2756j);
                }
            } catch (Throwable th) {
                m4904c(c0982cMo2732A);
                throw th;
            }
        }
        return AbstractC1446l.m3540n0(map.keySet());
    }

    /* renamed from: k */
    public final void m4912k(Exception exc, C2265r c2265r) {
        if (!((Boolean) f9165w.get()).booleanValue() || (exc instanceof C2241j)) {
            synchronized (this.f9167b) {
                C1732b c1732b = this.f9181p;
                if (c1732b != null) {
                    throw ((Exception) c1732b.f7427d);
                }
                this.f9181p = new C1732b(19, exc);
            }
            throw exc;
        }
        synchronized (this.f9167b) {
            try {
                int i7 = AbstractC2217b.f9087b;
                this.f9174i.clear();
                this.f9173h.clear();
                this.f9172g = new C0412d();
                this.f9175j.clear();
                this.f9176k.clear();
                this.f9177l.clear();
                this.f9181p = new C1732b(19, exc);
                if (c2265r != null) {
                    ArrayList arrayList = this.f9178m;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.f9178m = arrayList;
                    }
                    if (!arrayList.contains(c2265r)) {
                        arrayList.add(c2265r);
                    }
                    this.f9170e.remove(c2265r);
                    this.f9171f = null;
                }
                m4907e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public final Object m4913l(C0210y2 c0210y2) throws Throwable {
        C2237h1 c2237h1 = new C2237h1(this, null);
        InterfaceC1639i interfaceC1639i = c0210y2.f7694d;
        AbstractC2326h.m5096b(interfaceC1639i);
        InterfaceC2254n0 interfaceC2254n0 = (InterfaceC2254n0) interfaceC1639i.mo358l(C2251m0.f9238d);
        if (interfaceC2254n0 == null) {
            throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        }
        Object objM2924q = AbstractC1074v.m2924q(this.f9166a, new C2231f1(this, c2237h1, interfaceC2254n0, null), c0210y2);
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        C1386i c1386i = C1386i.f6605a;
        if (objM2924q != enumC1729a) {
            objM2924q = c1386i;
        }
        return objM2924q == enumC1729a ? objM2924q : c1386i;
    }
}
