package p127q0;

import java.util.Arrays;
import p120p0.AbstractC1579l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.f */
/* loaded from: classes.dex */
public final class C1680f extends C1681g {

    /* renamed from: h */
    public final C1689o f7255h;

    /* renamed from: i */
    public final C1689o f7256i;

    /* renamed from: j */
    public final float[] f7257j;

    public C1680f(C1689o c1689o, C1689o c1689o2) {
        float[] fArrM3959g;
        super(c1689o2, c1689o, c1689o2, null);
        this.f7255h = c1689o;
        this.f7256i = c1689o2;
        float[] fArr = C1675a.f7238b.f7239a;
        C1691q c1691q = c1689o.f7282d;
        float[] fArrM3959g2 = c1689o.f7287i;
        C1691q c1691q2 = c1689o2.f7282d;
        float[] fArrM3958f = c1689o2.f7288j;
        if (AbstractC1683i.m3956d(c1691q, c1691q2)) {
            fArrM3959g = AbstractC1683i.m3959g(fArrM3958f, fArrM3959g2);
        } else {
            float[] fArrM3965a = c1691q.m3965a();
            float[] fArrM3965a2 = c1691q2.m3965a();
            C1691q c1691q3 = AbstractC1683i.f7266b;
            boolean zM3956d = AbstractC1683i.m3956d(c1691q, c1691q3);
            float[] fArr2 = AbstractC1683i.f7269e;
            if (!zM3956d) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, 3);
                AbstractC2326h.m5098d("copyOf(this, size)", fArrCopyOf);
                fArrM3959g2 = AbstractC1683i.m3959g(AbstractC1683i.m3955c(fArr, fArrM3965a, fArrCopyOf), fArrM3959g2);
            }
            if (!AbstractC1683i.m3956d(c1691q2, c1691q3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr2, 3);
                AbstractC2326h.m5098d("copyOf(this, size)", fArrCopyOf2);
                fArrM3958f = AbstractC1683i.m3958f(AbstractC1683i.m3959g(AbstractC1683i.m3955c(fArr, fArrM3965a2, fArrCopyOf2), c1689o2.f7287i));
            }
            fArrM3959g = AbstractC1683i.m3959g(fArrM3958f, fArrM3959g2);
        }
        this.f7257j = fArrM3959g;
    }

    @Override // p127q0.C1681g
    /* renamed from: a */
    public final long mo3952a(float f7, float f8, float f9, float f10) {
        C1686l c1686l = this.f7255h.f7292n;
        float fMo388b = (float) c1686l.mo388b(f7);
        float fMo388b2 = (float) c1686l.mo388b(f8);
        float fMo388b3 = (float) c1686l.mo388b(f9);
        float[] fArr = this.f7257j;
        float fM3961i = AbstractC1683i.m3961i(fMo388b, fMo388b2, fMo388b3, fArr);
        float fM3962j = AbstractC1683i.m3962j(fMo388b, fMo388b2, fMo388b3, fArr);
        float fM3963k = AbstractC1683i.m3963k(fMo388b, fMo388b2, fMo388b3, fArr);
        C1689o c1689o = this.f7256i;
        float fMo388b4 = (float) c1689o.f7290l.mo388b(fM3961i);
        C1686l c1686l2 = c1689o.f7290l;
        return AbstractC1579l.m3737a(fMo388b4, (float) c1686l2.mo388b(fM3962j), (float) c1686l2.mo388b(fM3963k), f10, c1689o);
    }
}
