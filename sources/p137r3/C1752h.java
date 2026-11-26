package p137r3;

import android.graphics.Paint;
import p010b0.C0409a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.h */
/* loaded from: classes.dex */
public final class C1752h extends AbstractC1755k {

    /* renamed from: d */
    public C0409a f7471d;

    /* renamed from: e */
    public float f7472e;

    /* renamed from: f */
    public C0409a f7473f;

    /* renamed from: g */
    public float f7474g;

    /* renamed from: h */
    public float f7475h;

    /* renamed from: i */
    public float f7476i;

    /* renamed from: j */
    public float f7477j;

    /* renamed from: k */
    public float f7478k;

    /* renamed from: l */
    public Paint.Cap f7479l;

    /* renamed from: m */
    public Paint.Join f7480m;

    /* renamed from: n */
    public float f7481n;

    @Override // p137r3.AbstractC1754j
    /* renamed from: a */
    public final boolean mo4046a() {
        return this.f7473f.m1419d() || this.f7471d.m1419d();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // p137r3.AbstractC1754j
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo4047b(int[] r7) {
        /*
            r6 = this;
            b0.a r0 = r6.f7473f
            boolean r1 = r0.m1419d()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.f2316c
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f2314a
            if (r1 == r4) goto L1e
            r0.f2314a = r1
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            b0.a r1 = r6.f7471d
            boolean r4 = r1.m1419d()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r1.f2316c
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f2314a
            if (r7 == r4) goto L3a
            r1.f2314a = r7
            goto L3b
        L3a:
            r2 = r3
        L3b:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p137r3.C1752h.mo4047b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f7475h;
    }

    public int getFillColor() {
        return this.f7473f.f2314a;
    }

    public float getStrokeAlpha() {
        return this.f7474g;
    }

    public int getStrokeColor() {
        return this.f7471d.f2314a;
    }

    public float getStrokeWidth() {
        return this.f7472e;
    }

    public float getTrimPathEnd() {
        return this.f7477j;
    }

    public float getTrimPathOffset() {
        return this.f7478k;
    }

    public float getTrimPathStart() {
        return this.f7476i;
    }

    public void setFillAlpha(float f7) {
        this.f7475h = f7;
    }

    public void setFillColor(int i7) {
        this.f7473f.f2314a = i7;
    }

    public void setStrokeAlpha(float f7) {
        this.f7474g = f7;
    }

    public void setStrokeColor(int i7) {
        this.f7471d.f2314a = i7;
    }

    public void setStrokeWidth(float f7) {
        this.f7472e = f7;
    }

    public void setTrimPathEnd(float f7) {
        this.f7477j = f7;
    }

    public void setTrimPathOffset(float f7) {
        this.f7478k = f7;
    }

    public void setTrimPathStart(float f7) {
        this.f7476i = f7;
    }
}
