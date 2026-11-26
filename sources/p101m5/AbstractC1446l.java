package p101m5;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import okhttp3.HttpUrl;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* renamed from: m5.l */
/* loaded from: classes.dex */
public abstract class AbstractC1446l extends AbstractC1452r {
    /* renamed from: b0 */
    public static boolean m3528b0(Iterable iterable, Object obj) {
        int iIndexOf;
        AbstractC2326h.m5099e("<this>", iterable);
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i7 = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                Object next = it.next();
                if (i7 < 0) {
                    AbstractC1447m.m3546X();
                    throw null;
                }
                if (AbstractC2326h.m5095a(obj, next)) {
                    iIndexOf = i7;
                    break;
                }
                i7++;
            }
        } else {
            iIndexOf = ((List) iterable).indexOf(obj);
        }
        return iIndexOf >= 0;
    }

    /* renamed from: c0 */
    public static Object m3529c0(Collection collection) {
        AbstractC2326h.m5099e("<this>", collection);
        if (collection instanceof List) {
            return m3530d0((List) collection);
        }
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: d0 */
    public static Object m3530d0(List list) {
        AbstractC2326h.m5099e("<this>", list);
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* renamed from: e0 */
    public static Object m3531e0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: f0 */
    public static Object m3532f0(List list) {
        AbstractC2326h.m5099e("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: g0 */
    public static final void m3533g0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, InterfaceC2210c interfaceC2210c) {
        AbstractC2326h.m5099e("<this>", iterable);
        sb.append(charSequence2);
        int i7 = 0;
        for (Object obj : iterable) {
            i7++;
            if (i7 > 1) {
                sb.append(charSequence);
            }
            AbstractC0836a.m2490g(sb, obj, interfaceC2210c);
        }
        sb.append(charSequence3);
    }

    /* renamed from: i0 */
    public static String m3535i0(Collection collection, String str, String str2, InterfaceC2210c interfaceC2210c, int i7) {
        String str3 = (i7 & 2) != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : str;
        String str4 = (i7 & 4) != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : str2;
        if ((i7 & 32) != 0) {
            interfaceC2210c = null;
        }
        AbstractC2326h.m5099e("<this>", collection);
        StringBuilder sb = new StringBuilder();
        m3533g0(collection, sb, ", ", str3, str4, "...", interfaceC2210c);
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    /* renamed from: j0 */
    public static ArrayList m3536j0(Collection collection, Serializable serializable) {
        AbstractC2326h.m5099e("<this>", collection);
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(serializable);
        return arrayList;
    }

    /* renamed from: k0 */
    public static ArrayList m3537k0(Collection collection, Iterable iterable) {
        AbstractC2326h.m5099e("<this>", collection);
        AbstractC2326h.m5099e("elements", iterable);
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC1452r.m3549a0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: l0 */
    public static List m3538l0(int i7, List list) {
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Requested element count ", i7, " is less than zero.").toString());
        }
        C1454t c1454t = C1454t.f6719c;
        if (i7 == 0) {
            return c1454t;
        }
        if (i7 >= list.size()) {
            return m3540n0(list);
        }
        if (i7 == 1) {
            return AbstractC1445k.m3484C(m3529c0(list));
        }
        ArrayList arrayList = new ArrayList(i7);
        Iterator it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i8++;
            if (i8 == i7) {
                break;
            }
        }
        int size = arrayList.size();
        return size != 0 ? size != 1 ? arrayList : AbstractC1445k.m3484C(arrayList.get(0)) : c1454t;
    }

    /* renamed from: m0 */
    public static final void m3539m0(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC2326h.m5099e("<this>", iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* renamed from: n0 */
    public static List m3540n0(Iterable iterable) {
        ArrayList arrayListM3541o0;
        AbstractC2326h.m5099e("<this>", iterable);
        boolean z6 = iterable instanceof Collection;
        C1454t c1454t = C1454t.f6719c;
        if (z6) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return c1454t;
            }
            if (size != 1) {
                return m3541o0(collection);
            }
            return AbstractC1445k.m3484C(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z6) {
            arrayListM3541o0 = m3541o0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            m3539m0(iterable, arrayList);
            arrayListM3541o0 = arrayList;
        }
        int size2 = arrayListM3541o0.size();
        return size2 != 0 ? size2 != 1 ? arrayListM3541o0 : AbstractC1445k.m3484C(arrayListM3541o0.get(0)) : c1454t;
    }

    /* renamed from: o0 */
    public static ArrayList m3541o0(Collection collection) {
        AbstractC2326h.m5099e("<this>", collection);
        return new ArrayList(collection);
    }

    /* renamed from: p0 */
    public static Set m3542p0(Iterable iterable) {
        AbstractC2326h.m5099e("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1457w.m3550U(collection.size()));
                    m3539m0(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                Set setSingleton = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
                AbstractC2326h.m5098d("singleton(...)", setSingleton);
                return setSingleton;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m3539m0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashSet2;
                }
                Set setSingleton2 = Collections.singleton(linkedHashSet2.iterator().next());
                AbstractC2326h.m5098d("singleton(...)", setSingleton2);
                return setSingleton2;
            }
        }
        return C1456v.f6721c;
    }
}
