package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p091l3.C1372i;
import p134r.C1732b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.m1 */
/* loaded from: classes.dex */
public class C0378m1 {

    /* renamed from: a */
    public final /* synthetic */ int f2063a;

    /* renamed from: b */
    public int f2064b;

    /* renamed from: c */
    public int f2065c;

    /* renamed from: d */
    public int f2066d;

    /* renamed from: e */
    public int f2067e;

    /* renamed from: f */
    public final Object f2068f;

    /* renamed from: g */
    public final Object f2069g;

    public C0378m1(int i7) {
        this.f2063a = 1;
        this.f2064b = i7;
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f2068f = new C1732b(0);
        this.f2069g = new C1372i(8);
    }

    /* renamed from: a */
    public void m1316a() {
        View view = (View) ((ArrayList) this.f2068f).get(r0.size() - 1);
        C0369j1 c0369j1 = (C0369j1) view.getLayoutParams();
        this.f2065c = ((StaggeredGridLayoutManager) this.f2069g).f1925r.mo811b(view);
        c0369j1.getClass();
    }

    /* renamed from: b */
    public void m1317b() {
        ((ArrayList) this.f2068f).clear();
        this.f2064b = Integer.MIN_VALUE;
        this.f2065c = Integer.MIN_VALUE;
        this.f2066d = 0;
    }

    /* renamed from: c */
    public int m1318c() {
        return ((StaggeredGridLayoutManager) this.f2069g).f1930w ? m1320e(r0.size() - 1, -1) : m1320e(0, ((ArrayList) this.f2068f).size());
    }

    /* renamed from: d */
    public int m1319d() {
        return ((StaggeredGridLayoutManager) this.f2069g).f1930w ? m1320e(0, ((ArrayList) this.f2068f).size()) : m1320e(r0.size() - 1, -1);
    }

    /* renamed from: e */
    public int m1320e(int i7, int i8) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f2069g;
        int iMo820k = staggeredGridLayoutManager.f1925r.mo820k();
        int iMo816g = staggeredGridLayoutManager.f1925r.mo816g();
        int i9 = i8 > i7 ? 1 : -1;
        while (i7 != i8) {
            View view = (View) ((ArrayList) this.f2068f).get(i7);
            int iMo814e = staggeredGridLayoutManager.f1925r.mo814e(view);
            int iMo811b = staggeredGridLayoutManager.f1925r.mo811b(view);
            boolean z6 = iMo814e <= iMo816g;
            boolean z7 = iMo811b >= iMo820k;
            if (z6 && z7 && (iMo814e < iMo820k || iMo811b > iMo816g)) {
                return AbstractC0386p0.m1337F(view);
            }
            i7 += i9;
        }
        return -1;
    }

    /* renamed from: f */
    public Object m1321f(Object obj) {
        AbstractC2326h.m5099e("key", obj);
        synchronized (((C1372i) this.f2069g)) {
            C1732b c1732b = (C1732b) this.f2068f;
            c1732b.getClass();
            Object obj2 = ((LinkedHashMap) c1732b.f7427d).get(obj);
            if (obj2 != null) {
                this.f2066d++;
                return obj2;
            }
            this.f2067e++;
            return null;
        }
    }

    /* renamed from: g */
    public int m1322g(int i7) {
        int i8 = this.f2065c;
        if (i8 != Integer.MIN_VALUE) {
            return i8;
        }
        if (((ArrayList) this.f2068f).size() == 0) {
            return i7;
        }
        m1316a();
        return this.f2065c;
    }

    /* renamed from: h */
    public View m1323h(int i7, int i8) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f2069g;
        ArrayList arrayList = (ArrayList) this.f2068f;
        View view = null;
        if (i8 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f1930w && AbstractC0386p0.m1337F(view2) >= i7) || ((!staggeredGridLayoutManager.f1930w && AbstractC0386p0.m1337F(view2) <= i7) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            View view3 = (View) arrayList.get(i9);
            if ((staggeredGridLayoutManager.f1930w && AbstractC0386p0.m1337F(view3) <= i7) || ((!staggeredGridLayoutManager.f1930w && AbstractC0386p0.m1337F(view3) >= i7) || !view3.hasFocusable())) {
                break;
            }
            i9++;
            view = view3;
        }
        return view;
    }

    /* renamed from: i */
    public int m1324i(int i7) {
        ArrayList arrayList = (ArrayList) this.f2068f;
        int i8 = this.f2064b;
        if (i8 != Integer.MIN_VALUE) {
            return i8;
        }
        if (arrayList.size() == 0) {
            return i7;
        }
        View view = (View) arrayList.get(0);
        C0369j1 c0369j1 = (C0369j1) view.getLayoutParams();
        this.f2064b = ((StaggeredGridLayoutManager) this.f2069g).f1925r.mo814e(view);
        c0369j1.getClass();
        return this.f2064b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m1325j(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            p193z5.AbstractC2326h.m5099e(r0, r6)
            java.lang.Object r0 = r5.f2069g
            l3.i r0 = (p091l3.C1372i) r0
            monitor-enter(r0)
            int r1 = r5.f2065c     // Catch: java.lang.Throwable -> L28
            int r1 = r1 + 1
            r5.f2065c = r1     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r5.f2068f     // Catch: java.lang.Throwable -> L28
            r.b r1 = (p134r.C1732b) r1     // Catch: java.lang.Throwable -> L28
            r1.getClass()     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r1.f7427d     // Catch: java.lang.Throwable -> L28
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L28
            java.lang.Object r6 = r1.put(r6, r7)     // Catch: java.lang.Throwable -> L28
            if (r6 == 0) goto L2b
            int r7 = r5.f2065c     // Catch: java.lang.Throwable -> L28
            int r7 = r7 + (-1)
            r5.f2065c = r7     // Catch: java.lang.Throwable -> L28
            goto L2b
        L28:
            r6 = move-exception
            goto Lb0
        L2b:
            monitor-exit(r0)
            int r7 = r5.f2064b
        L2e:
            java.lang.Object r0 = r5.f2069g
            l3.i r0 = (p091l3.C1372i) r0
            monitor-enter(r0)
            int r1 = r5.f2065c     // Catch: java.lang.Throwable -> L4a
            if (r1 < 0) goto La6
            java.lang.Object r1 = r5.f2068f     // Catch: java.lang.Throwable -> L4a
            r.b r1 = (p134r.C1732b) r1     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.f7427d     // Catch: java.lang.Throwable -> L4a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L4a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L4c
            int r1 = r5.f2065c     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto La6
            goto L4c
        L4a:
            r6 = move-exception
            goto Lae
        L4c:
            int r1 = r5.f2065c     // Catch: java.lang.Throwable -> L4a
            if (r1 <= r7) goto La4
            java.lang.Object r1 = r5.f2068f     // Catch: java.lang.Throwable -> L4a
            r.b r1 = (p134r.C1732b) r1     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.f7427d     // Catch: java.lang.Throwable -> L4a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L4a
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L5f
            goto La4
        L5f:
            java.lang.Object r1 = r5.f2068f     // Catch: java.lang.Throwable -> L4a
            r.b r1 = (p134r.C1732b) r1     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.f7427d     // Catch: java.lang.Throwable -> L4a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L4a
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = "map.entries"
            p193z5.AbstractC2326h.m5098d(r2, r1)     // Catch: java.lang.Throwable -> L4a
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = p101m5.AbstractC1446l.m3531e0(r1)     // Catch: java.lang.Throwable -> L4a
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L7c
            monitor-exit(r0)
            return r6
        L7c:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r3 = r5.f2068f     // Catch: java.lang.Throwable -> L4a
            r.b r3 = (p134r.C1732b) r3     // Catch: java.lang.Throwable -> L4a
            r3.getClass()     // Catch: java.lang.Throwable -> L4a
            java.lang.String r4 = "key"
            p193z5.AbstractC2326h.m5099e(r4, r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r3 = r3.f7427d     // Catch: java.lang.Throwable -> L4a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3     // Catch: java.lang.Throwable -> L4a
            r3.remove(r2)     // Catch: java.lang.Throwable -> L4a
            int r2 = r5.f2065c     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = "value"
            p193z5.AbstractC2326h.m5099e(r3, r1)     // Catch: java.lang.Throwable -> L4a
            int r2 = r2 + (-1)
            r5.f2065c = r2     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
            goto L2e
        La4:
            monitor-exit(r0)
            return r6
        La6:
            java.lang.String r6 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4a
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L4a
            throw r7     // Catch: java.lang.Throwable -> L4a
        Lae:
            monitor-exit(r0)
            throw r6
        Lb0:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0378m1.m1325j(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public String toString() {
        String str;
        switch (this.f2063a) {
            case 1:
                synchronized (((C1372i) this.f2069g)) {
                    try {
                        int i7 = this.f2066d;
                        int i8 = this.f2067e + i7;
                        str = "LruCache[maxSize=" + this.f2064b + ",hits=" + this.f2066d + ",misses=" + this.f2067e + ",hitRate=" + (i8 != 0 ? (i7 * 100) / i8 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C0378m1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i7) {
        this.f2063a = 0;
        this.f2069g = staggeredGridLayoutManager;
        this.f2068f = new ArrayList();
        this.f2064b = Integer.MIN_VALUE;
        this.f2065c = Integer.MIN_VALUE;
        this.f2066d = 0;
        this.f2067e = i7;
    }
}
