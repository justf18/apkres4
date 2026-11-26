package androidx.emoji2.text;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p044f3.C0825a;
import p091l3.C1372i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.t */
/* loaded from: classes.dex */
public final class C0240t {

    /* renamed from: a */
    public final /* synthetic */ int f1440a;

    /* renamed from: b */
    public int f1441b;

    /* renamed from: c */
    public int f1442c;

    /* renamed from: d */
    public int f1443d;

    /* renamed from: e */
    public final Object f1444e;

    /* renamed from: f */
    public Object f1445f;

    /* renamed from: g */
    public Object f1446g;

    public C0240t() {
        this.f1440a = 1;
        this.f1444e = new C1372i(2);
        this.f1445f = new HashMap(0, 0.75f);
        this.f1446g = new LinkedHashSet();
    }

    /* renamed from: a */
    public Object m838a(Object obj) {
        synchronized (((C1372i) this.f1444e)) {
            Object obj2 = ((HashMap) this.f1445f).get(obj);
            if (obj2 == null) {
                this.f1443d++;
                return null;
            }
            ((LinkedHashSet) this.f1446g).remove(obj);
            ((LinkedHashSet) this.f1446g).add(obj);
            this.f1442c++;
            return obj2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m839b(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto Lda
            java.lang.Object r1 = r4.f1444e
            l3.i r1 = (p091l3.C1372i) r1
            monitor-enter(r1)
            int r2 = r4.m843f()     // Catch: java.lang.Throwable -> L23
            int r2 = r2 + 1
            r4.f1441b = r2     // Catch: java.lang.Throwable -> L23
            java.lang.Object r2 = r4.f1445f     // Catch: java.lang.Throwable -> L23
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L23
            java.lang.Object r6 = r2.put(r5, r6)     // Catch: java.lang.Throwable -> L23
            if (r6 == 0) goto L26
            int r2 = r4.m843f()     // Catch: java.lang.Throwable -> L23
            int r2 = r2 + (-1)
            r4.f1441b = r2     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r5 = move-exception
            goto Ld8
        L26:
            java.lang.Object r2 = r4.f1446g     // Catch: java.lang.Throwable -> L23
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L23
            boolean r2 = r2.contains(r5)     // Catch: java.lang.Throwable -> L23
            if (r2 == 0) goto L37
            java.lang.Object r2 = r4.f1446g     // Catch: java.lang.Throwable -> L23
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L23
            r2.remove(r5)     // Catch: java.lang.Throwable -> L23
        L37:
            java.lang.Object r2 = r4.f1446g     // Catch: java.lang.Throwable -> L23
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L23
            r2.add(r5)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)
        L3f:
            java.lang.Object r5 = r4.f1444e
            l3.i r5 = (p091l3.C1372i) r5
            monitor-enter(r5)
            int r1 = r4.m843f()     // Catch: java.lang.Throwable -> L5b
            if (r1 < 0) goto Lce
            java.lang.Object r1 = r4.f1445f     // Catch: java.lang.Throwable -> L5b
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L5e
            int r1 = r4.m843f()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto Lce
            goto L5e
        L5b:
            r6 = move-exception
            goto Ld6
        L5e:
            java.lang.Object r1 = r4.f1445f     // Catch: java.lang.Throwable -> L5b
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r2 = r4.f1446g     // Catch: java.lang.Throwable -> L5b
            java.util.LinkedHashSet r2 = (java.util.LinkedHashSet) r2     // Catch: java.lang.Throwable -> L5b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L5b
            if (r1 != r2) goto Lce
            int r1 = r4.m843f()     // Catch: java.lang.Throwable -> L5b
            r2 = 16
            if (r1 <= r2) goto Lbe
            java.lang.Object r1 = r4.f1445f     // Catch: java.lang.Throwable -> L5b
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto Lbe
            java.lang.Object r1 = r4.f1446g     // Catch: java.lang.Throwable -> L5b
            java.util.LinkedHashSet r1 = (java.util.LinkedHashSet) r1     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = p101m5.AbstractC1446l.m3529c0(r1)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r2 = r4.f1445f     // Catch: java.lang.Throwable -> L5b
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto Lb6
            java.lang.Object r3 = r4.f1445f     // Catch: java.lang.Throwable -> L5b
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch: java.lang.Throwable -> L5b
            java.util.Map r3 = p193z5.AbstractC2334p.m5109c(r3)     // Catch: java.lang.Throwable -> L5b
            r3.remove(r1)     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r3 = r4.f1446g     // Catch: java.lang.Throwable -> L5b
            java.util.LinkedHashSet r3 = (java.util.LinkedHashSet) r3     // Catch: java.lang.Throwable -> L5b
            java.util.Collection r3 = p193z5.AbstractC2334p.m5107a(r3)     // Catch: java.lang.Throwable -> L5b
            r3.remove(r1)     // Catch: java.lang.Throwable -> L5b
            int r3 = r4.m843f()     // Catch: java.lang.Throwable -> L5b
            p193z5.AbstractC2326h.m5096b(r1)     // Catch: java.lang.Throwable -> L5b
            int r3 = r3 + (-1)
            r4.f1441b = r3     // Catch: java.lang.Throwable -> L5b
            goto Lc0
        Lb6:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "inconsistent state"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            throw r6     // Catch: java.lang.Throwable -> L5b
        Lbe:
            r1 = r0
            r2 = r1
        Lc0:
            monitor-exit(r5)
            if (r1 != 0) goto Lc6
            if (r2 != 0) goto Lc6
            return r6
        Lc6:
            p193z5.AbstractC2326h.m5096b(r1)
            p193z5.AbstractC2326h.m5096b(r2)
            goto L3f
        Lce:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "map/keySet size inconsistency"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            throw r6     // Catch: java.lang.Throwable -> L5b
        Ld6:
            monitor-exit(r5)
            throw r6
        Ld8:
            monitor-exit(r1)
            throw r5
        Lda:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C0240t.m839b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* renamed from: c */
    public Object m840c(Object obj) {
        Object objRemove;
        synchronized (((C1372i) this.f1444e)) {
            objRemove = ((HashMap) this.f1445f).remove(obj);
            ((LinkedHashSet) this.f1446g).remove(obj);
            if (objRemove != null) {
                this.f1441b = m843f() - 1;
            }
        }
        return objRemove;
    }

    /* renamed from: d */
    public void m841d() {
        this.f1441b = 1;
        this.f1445f = (C0244x) this.f1444e;
        this.f1443d = 0;
    }

    /* renamed from: e */
    public boolean m842e() {
        C0825a c0825aM806b = ((C0244x) this.f1445f).f1462b.m806b();
        int iM2439a = c0825aM806b.m2439a(6);
        return !(iM2439a == 0 || ((ByteBuffer) c0825aM806b.f5160d).get(iM2439a + c0825aM806b.f5157a) == 0) || this.f1442c == 65039;
    }

    /* renamed from: f */
    public int m843f() {
        int i7;
        synchronized (((C1372i) this.f1444e)) {
            i7 = this.f1441b;
        }
        return i7;
    }

    public String toString() {
        String str;
        switch (this.f1440a) {
            case 1:
                synchronized (((C1372i) this.f1444e)) {
                    try {
                        int i7 = this.f1442c;
                        int i8 = this.f1443d + i7;
                        str = "LruCache[maxSize=16,hits=" + this.f1442c + ",misses=" + this.f1443d + ",hitRate=" + (i8 != 0 ? (i7 * 100) / i8 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C0240t(C0244x c0244x) {
        this.f1440a = 0;
        this.f1441b = 1;
        this.f1444e = c0244x;
        this.f1445f = c0244x;
    }
}
