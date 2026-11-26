package p071i6;

import p124p5.AbstractC1631a;
import p124p5.C1635e;
import p124p5.InterfaceC1636f;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.q */
/* loaded from: classes.dex */
public abstract class AbstractC1064q extends AbstractC1631a implements InterfaceC1636f {

    /* renamed from: d */
    public static final C1062p f5746d = new C1062p(C1635e.f7130c, C1060o.f5739c);

    public AbstractC1064q() {
        super(C1635e.f7130c);
    }

    /* renamed from: H */
    public abstract void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable);

    /* renamed from: I */
    public boolean mo2901I() {
        return !(this instanceof AbstractC1048j1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (((p124p5.InterfaceC1637g) r3.f5742c.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if (p124p5.C1635e.f7130c == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        return p124p5.C1640j.f7131c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return r2;
     */
    /* JADX WARN: Type inference failed for: r3v3, types: [y5.c, z5.i] */
    @Override // p124p5.AbstractC1631a, p124p5.InterfaceC1639i
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p124p5.InterfaceC1639i mo357e(p124p5.InterfaceC1638h r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            p193z5.AbstractC2326h.m5099e(r0, r3)
            boolean r0 = r3 instanceof p071i6.C1062p
            if (r0 == 0) goto L20
            i6.p r3 = (p071i6.C1062p) r3
            p5.h r0 = r2.f7124c
            if (r0 == r3) goto L15
            p5.h r1 = r3.f5743d
            if (r1 != r0) goto L14
            goto L15
        L14:
            return r2
        L15:
            z5.i r3 = r3.f5742c
            java.lang.Object r3 = r3.invoke(r2)
            p5.g r3 = (p124p5.InterfaceC1637g) r3
            if (r3 == 0) goto L27
            goto L24
        L20:
            p5.e r0 = p124p5.C1635e.f7130c
            if (r0 != r3) goto L27
        L24:
            p5.j r3 = p124p5.C1640j.f7131c
            return r3
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.AbstractC1064q.mo357e(p5.h):p5.i");
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [y5.c, z5.i] */
    @Override // p124p5.AbstractC1631a, p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        InterfaceC1637g interfaceC1637g;
        AbstractC2326h.m5099e("key", interfaceC1638h);
        if (interfaceC1638h instanceof C1062p) {
            C1062p c1062p = (C1062p) interfaceC1638h;
            InterfaceC1638h interfaceC1638h2 = this.f7124c;
            if ((interfaceC1638h2 == c1062p || c1062p.f5743d == interfaceC1638h2) && (interfaceC1637g = (InterfaceC1637g) c1062p.f5742c.invoke(this)) != null) {
                return interfaceC1637g;
            }
        } else if (C1635e.f7130c == interfaceC1638h) {
            return this;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC1074v.m2913f(this);
    }
}
