package p120p0;

import android.graphics.Path;
import android.graphics.RectF;
import p112o0.AbstractC1533a;
import p112o0.C1537e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.c */
/* loaded from: classes.dex */
public final class C1570c implements InterfaceC1578k {

    /* renamed from: a */
    public final Path f6954a = new Path();

    /* renamed from: b */
    public RectF f6955b;

    /* renamed from: c */
    public float[] f6956c;

    /* renamed from: a */
    public final void m3725a(C1537e c1537e) {
        if (this.f6955b == null) {
            this.f6955b = new RectF();
        }
        RectF rectF = this.f6955b;
        AbstractC2326h.m5096b(rectF);
        float f7 = c1537e.f6912a;
        long j7 = c1537e.f6919h;
        long j8 = c1537e.f6918g;
        long j9 = c1537e.f6917f;
        long j10 = c1537e.f6916e;
        rectF.set(f7, c1537e.f6913b, c1537e.f6914c, c1537e.f6915d);
        if (this.f6956c == null) {
            this.f6956c = new float[8];
        }
        float[] fArr = this.f6956c;
        AbstractC2326h.m5096b(fArr);
        fArr[0] = AbstractC1533a.m3655b(j10);
        fArr[1] = AbstractC1533a.m3656c(j10);
        fArr[2] = AbstractC1533a.m3655b(j9);
        fArr[3] = AbstractC1533a.m3656c(j9);
        fArr[4] = AbstractC1533a.m3655b(j8);
        fArr[5] = AbstractC1533a.m3656c(j8);
        fArr[6] = AbstractC1533a.m3655b(j7);
        fArr[7] = AbstractC1533a.m3656c(j7);
        RectF rectF2 = this.f6955b;
        AbstractC2326h.m5096b(rectF2);
        float[] fArr2 = this.f6956c;
        AbstractC2326h.m5096b(fArr2);
        this.f6954a.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }
}
