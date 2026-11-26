package p103n;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n.f */
/* loaded from: classes.dex */
public class C1486f implements Iterable {

    /* renamed from: c */
    public C1483c f6784c;

    /* renamed from: d */
    public C1483c f6785d;

    /* renamed from: e */
    public final WeakHashMap f6786e = new WeakHashMap();

    /* renamed from: f */
    public int f6787f = 0;

    /* renamed from: a */
    public C1483c mo3579a(Object obj) {
        C1483c c1483c = this.f6784c;
        while (c1483c != null && !c1483c.f6777c.equals(obj)) {
            c1483c = c1483c.f6779e;
        }
        return c1483c;
    }

    /* renamed from: b */
    public Object mo3580b(Object obj) {
        C1483c c1483cMo3579a = mo3579a(obj);
        if (c1483cMo3579a == null) {
            return null;
        }
        this.f6787f--;
        WeakHashMap weakHashMap = this.f6786e;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1485e) it.next()).mo3581a(c1483cMo3579a);
            }
        }
        C1483c c1483c = c1483cMo3579a.f6780f;
        if (c1483c != null) {
            c1483c.f6779e = c1483cMo3579a.f6779e;
        } else {
            this.f6784c = c1483cMo3579a.f6779e;
        }
        C1483c c1483c2 = c1483cMo3579a.f6779e;
        if (c1483c2 != null) {
            c1483c2.f6780f = c1483c;
        } else {
            this.f6785d = c1483c;
        }
        c1483cMo3579a.f6779e = null;
        c1483cMo3579a.f6780f = null;
        return c1483cMo3579a.f6778d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((p103n.C1482b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof p103n.C1486f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            n.f r7 = (p103n.C1486f) r7
            int r1 = r6.f6787f
            int r3 = r7.f6787f
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            n.b r3 = (p103n.C1482b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            n.b r4 = (p103n.C1482b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            n.b r7 = (p103n.C1482b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p103n.C1486f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C1482b c1482b = (C1482b) it;
            if (!c1482b.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c1482b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1482b c1482b = new C1482b(this.f6784c, this.f6785d, 0);
        this.f6786e.put(c1482b, Boolean.FALSE);
        return c1482b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1482b c1482b = (C1482b) it;
            if (!c1482b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c1482b.next()).toString());
            if (c1482b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
