package p053g4;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.f */
/* loaded from: classes.dex */
public final class C0861f {

    /* renamed from: a */
    public final float f5258a;

    /* renamed from: b */
    public final float f5259b;

    /* renamed from: d */
    public C0862g f5261d;

    /* renamed from: e */
    public C0862g f5262e;

    /* renamed from: c */
    public final ArrayList f5260c = new ArrayList();

    /* renamed from: f */
    public int f5263f = -1;

    /* renamed from: g */
    public int f5264g = -1;

    /* renamed from: h */
    public float f5265h = 0.0f;

    /* renamed from: i */
    public int f5266i = -1;

    public C0861f(float f7, float f8) {
        this.f5258a = f7;
        this.f5259b = f8;
    }

    /* renamed from: a */
    public final void m2539a(float f7, float f8, float f9, boolean z6, boolean z7) {
        float fAbs;
        float f10 = f9 / 2.0f;
        float f11 = f7 - f10;
        float f12 = f10 + f7;
        float f13 = this.f5259b;
        if (f12 > f13) {
            fAbs = Math.abs(f12 - Math.max(f12 - f9, f13));
        } else {
            fAbs = 0.0f;
            if (f11 < 0.0f) {
                fAbs = Math.abs(f11 - Math.min(f11 + f9, 0.0f));
            }
        }
        m2540b(f7, f8, f9, z6, z7, fAbs);
    }

    /* renamed from: b */
    public final void m2540b(float f7, float f8, float f9, boolean z6, boolean z7, float f10) {
        if (f9 <= 0.0f) {
            return;
        }
        ArrayList arrayList = this.f5260c;
        if (z7) {
            if (z6) {
                throw new IllegalArgumentException("Anchor keylines cannot be focal.");
            }
            int i7 = this.f5266i;
            if (i7 != -1 && i7 != 0) {
                throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
            }
            this.f5266i = arrayList.size();
        }
        C0862g c0862g = new C0862g(Float.MIN_VALUE, f7, f8, f9, z7, f10);
        if (z6) {
            if (this.f5261d == null) {
                this.f5261d = c0862g;
                this.f5263f = arrayList.size();
            }
            if (this.f5264g != -1 && arrayList.size() - this.f5264g > 1) {
                throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
            }
            if (f9 != this.f5261d.f5270d) {
                throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
            }
            this.f5262e = c0862g;
            this.f5264g = arrayList.size();
        } else {
            if (this.f5261d == null && f9 < this.f5265h) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            }
            if (this.f5262e != null && f9 > this.f5265h) {
                throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            }
        }
        this.f5265h = f9;
        arrayList.add(c0862g);
    }

    /* renamed from: c */
    public final void m2541c(float f7, float f8, float f9, int i7, boolean z6) {
        if (i7 <= 0 || f9 <= 0.0f) {
            return;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            m2539a((i8 * f9) + f7, f8, f9, z6, false);
        }
    }

    /* renamed from: d */
    public final C0863h m2542d() {
        if (this.f5261d == null) {
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            ArrayList arrayList2 = this.f5260c;
            int size = arrayList2.size();
            float f7 = this.f5258a;
            if (i7 >= size) {
                return new C0863h(f7, arrayList, this.f5263f, this.f5264g);
            }
            C0862g c0862g = (C0862g) arrayList2.get(i7);
            arrayList.add(new C0862g((i7 * f7) + (this.f5261d.f5268b - (this.f5263f * f7)), c0862g.f5268b, c0862g.f5269c, c0862g.f5270d, c0862g.f5271e, c0862g.f5272f));
            i7++;
        }
    }
}
