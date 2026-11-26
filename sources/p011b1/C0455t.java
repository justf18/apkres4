package p011b1;

import androidx.compose.p008ui.platform.C0172p0;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import p000a.AbstractC0000a;
import p101m5.AbstractC1445k;
import p101m5.C1455u;
import p112o0.C1535c;
import p121p1.AbstractC1591h;
import p188z0.AbstractC2292a;
import p188z0.AbstractC2298g;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.t */
/* loaded from: classes.dex */
public final class C0455t {

    /* renamed from: a */
    public final AbstractC2298g f2501a;

    /* renamed from: c */
    public boolean f2503c;

    /* renamed from: d */
    public boolean f2504d;

    /* renamed from: e */
    public boolean f2505e;

    /* renamed from: f */
    public InterfaceC0417a f2506f;

    /* renamed from: h */
    public final /* synthetic */ int f2508h;

    /* renamed from: b */
    public boolean f2502b = true;

    /* renamed from: g */
    public final HashMap f2507g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public C0455t(InterfaceC0417a interfaceC0417a, int i7) {
        this.f2508h = i7;
        this.f2501a = (AbstractC2298g) interfaceC0417a;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [b1.a, z0.g] */
    /* renamed from: a */
    public static final void m1580a(C0455t c0455t, AbstractC2292a abstractC2292a, int i7, AbstractC0446o0 abstractC0446o0) {
        HashMap map = c0455t.f2507g;
        float f7 = i7;
        long jM3508g = AbstractC1445k.m3508g(f7, f7);
        while (true) {
            switch (c0455t.f2508h) {
                case 0:
                    jM3508g = abstractC0446o0.m1538k0(jM3508g);
                    break;
                default:
                    AbstractC0424d0 abstractC0424d0Mo1493S = abstractC0446o0.mo1493S();
                    AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
                    long j7 = abstractC0424d0Mo1493S.f2359l;
                    int i8 = AbstractC1591h.f6996b;
                    jM3508g = C1535c.m3662d(AbstractC1445k.m3508g((int) (j7 >> 32), (int) (j7 & 4294967295L)), jM3508g);
                    break;
            }
            abstractC0446o0 = abstractC0446o0.f2448m;
            AbstractC2326h.m5096b(abstractC0446o0);
            if (abstractC0446o0.equals(c0455t.f2501a.mo1437g())) {
                int iM23k0 = abstractC2292a instanceof AbstractC2292a ? AbstractC0000a.m23k0(C1535c.m3661c(jM3508g)) : AbstractC0000a.m23k0(C1535c.m3660b(jM3508g));
                if (!map.containsKey(abstractC2292a)) {
                    map.put(abstractC2292a, Integer.valueOf(iM23k0));
                    return;
                }
                AbstractC2326h.m5099e("<this>", map);
                Object obj = map.get(abstractC2292a);
                if (obj != null || map.containsKey(abstractC2292a)) {
                    ((Number) obj).intValue();
                    throw null;
                }
                throw new NoSuchElementException("Key " + abstractC2292a + " is missing in the map.");
            }
            if (c0455t.m1581b(abstractC0446o0).containsKey(abstractC2292a)) {
                float fM1582c = c0455t.m1582c(abstractC0446o0, abstractC2292a);
                jM3508g = AbstractC1445k.m3508g(fM1582c, fM1582c);
            }
        }
    }

    /* renamed from: b */
    public final Map m1581b(AbstractC0446o0 abstractC0446o0) {
        switch (this.f2508h) {
            case 0:
                abstractC0446o0.mo1459D();
                break;
            default:
                AbstractC0424d0 abstractC0424d0Mo1493S = abstractC0446o0.mo1493S();
                AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
                abstractC0424d0Mo1493S.mo1459D();
                break;
        }
        return C1455u.f6720c;
    }

    /* renamed from: c */
    public final int m1582c(AbstractC0446o0 abstractC0446o0, AbstractC2292a abstractC2292a) {
        switch (this.f2508h) {
            case 0:
                return abstractC0446o0.m1463z(abstractC2292a);
            default:
                AbstractC0424d0 abstractC0424d0Mo1493S = abstractC0446o0.mo1493S();
                AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
                return abstractC0424d0Mo1493S.m1463z(abstractC2292a);
        }
    }

    /* renamed from: d */
    public final boolean m1583d() {
        return this.f2503c || this.f2504d || this.f2505e;
    }

    /* renamed from: e */
    public final boolean m1584e() {
        m1587h();
        return this.f2506f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [b1.a, z0.g] */
    /* renamed from: f */
    public final void m1585f() {
        this.f2502b = true;
        ?? r02 = this.f2501a;
        InterfaceC0417a interfaceC0417aMo1438i = r02.mo1438i();
        if (interfaceC0417aMo1438i == null) {
            return;
        }
        if (this.f2503c) {
            interfaceC0417aMo1438i.requestLayout();
        }
        if (this.f2504d) {
            r02.mo1443s();
        }
        if (this.f2505e) {
            r02.requestLayout();
        }
        interfaceC0417aMo1438i.mo1442q().m1585f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [b1.a, z0.g] */
    /* renamed from: g */
    public final void m1586g() {
        HashMap map = this.f2507g;
        map.clear();
        C0172p0 c0172p0 = new C0172p0(3, this);
        ?? r22 = this.f2501a;
        r22.mo1441l(c0172p0);
        map.putAll(m1581b(r22.mo1437g()));
        this.f2502b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [b1.a, z0.g] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1587h() {
        /*
            r2 = this;
            boolean r0 = r2.m1583d()
            z0.g r1 = r2.f2501a
            if (r0 == 0) goto L9
            goto L51
        L9:
            b1.a r0 = r1.mo1438i()
            if (r0 != 0) goto L10
            goto L53
        L10:
            b1.t r0 = r0.mo1442q()
            b1.a r1 = r0.f2506f
            if (r1 == 0) goto L23
            b1.t r0 = r1.mo1442q()
            boolean r0 = r0.m1583d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            b1.a r0 = r2.f2506f
            if (r0 == 0) goto L53
            b1.t r1 = r0.mo1442q()
            boolean r1 = r1.m1583d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            b1.a r1 = r0.mo1438i()
            if (r1 == 0) goto L41
            b1.t r1 = r1.mo1442q()
            if (r1 == 0) goto L41
            r1.m1587h()
        L41:
            b1.a r0 = r0.mo1438i()
            if (r0 == 0) goto L50
            b1.t r0 = r0.mo1442q()
            if (r0 == 0) goto L50
            b1.a r1 = r0.f2506f
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f2506f = r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0455t.m1587h():void");
    }
}
