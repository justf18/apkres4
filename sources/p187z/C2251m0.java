package p187z;

import p017c0.InterfaceC0548a;
import p025d0.C0673c;
import p025d0.C0684n;
import p033e0.C0736a;
import p033e0.C0737b;
import p041f0.C0800b;
import p094l6.C1395d0;
import p102m6.AbstractC1460c;
import p124p5.InterfaceC1638h;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.m0 */
/* loaded from: classes.dex */
public final class C2251m0 implements InterfaceC1638h, InterfaceC2276u1 {

    /* renamed from: d */
    public static final /* synthetic */ C2251m0 f9238d = new C2251m0(0);

    /* renamed from: e */
    public static final C2251m0 f9239e = new C2251m0(1);

    /* renamed from: f */
    public static final C2251m0 f9240f = new C2251m0(2);

    /* renamed from: g */
    public static final C2251m0 f9241g = new C2251m0(3);

    /* renamed from: c */
    public final /* synthetic */ int f9242c;

    public /* synthetic */ C2251m0(int i7) {
        this.f9242c = i7;
    }

    /* renamed from: b */
    public static final void m4957b(C2251m0 c2251m0) {
        C1395d0 c1395d0;
        Object obj;
        C0737b c0737b;
        C1395d0 c1395d02 = C2240i1.f9164v;
        do {
            c1395d0 = C2240i1.f9164v;
            obj = (InterfaceC0548a) c1395d0.getValue();
            c0737b = (C0737b) obj;
            C0673c c0673cM2186a = c0737b.f4742e;
            C0736a c0736a = (C0736a) c0673cM2186a.get(c2251m0);
            if (c0736a != null) {
                Object obj2 = c0736a.f4737a;
                Object obj3 = c0736a.f4738b;
                C0684n c0684n = c0673cM2186a.f4300c;
                C0684n c0684nM2216v = c0684n.m2216v(c2251m0 != null ? c2251m0.hashCode() : 0, 0, c2251m0);
                if (c0684n != c0684nM2216v) {
                    c0673cM2186a = c0684nM2216v == null ? C0673c.f4299e : new C0673c(c0684nM2216v, c0673cM2186a.f4301d - 1);
                }
                C0800b c0800b = C0800b.f5052a;
                if (obj2 != c0800b) {
                    Object obj4 = c0673cM2186a.get(obj2);
                    AbstractC2326h.m5096b(obj4);
                    c0673cM2186a = c0673cM2186a.m2186a(obj2, new C0736a(((C0736a) obj4).f4737a, obj3));
                }
                if (obj3 != c0800b) {
                    Object obj5 = c0673cM2186a.get(obj3);
                    AbstractC2326h.m5096b(obj5);
                    c0673cM2186a = c0673cM2186a.m2186a(obj3, new C0736a(obj2, ((C0736a) obj5).f4738b));
                }
                Object obj6 = obj2 != c0800b ? c0737b.f4740c : obj3;
                if (obj3 != c0800b) {
                    obj2 = c0737b.f4741d;
                }
                c0737b = new C0737b(obj6, obj2, c0673cM2186a);
            }
            if (obj == c0737b) {
                return;
            }
            Object obj7 = AbstractC1460c.f6728b;
            if (obj == null) {
                obj = obj7;
            }
        } while (!c1395d0.m3396h(obj, c0737b));
    }

    @Override // p187z.InterfaceC2276u1
    /* renamed from: a */
    public boolean mo4958a(Object obj, Object obj2) {
        switch (this.f9242c) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return AbstractC2326h.m5095a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f9242c) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
                return "StructuralEqualityPolicy";
            case 4:
                return "Empty";
            default:
                return super.toString();
        }
    }
}
