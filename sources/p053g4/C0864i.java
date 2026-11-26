package p053g4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.i */
/* loaded from: classes.dex */
public final class C0864i {

    /* renamed from: a */
    public final C0863h f5277a;

    /* renamed from: b */
    public final List f5278b;

    /* renamed from: c */
    public final List f5279c;

    /* renamed from: d */
    public final float[] f5280d;

    /* renamed from: e */
    public final float[] f5281e;

    /* renamed from: f */
    public final float f5282f;

    /* renamed from: g */
    public final float f5283g;

    public C0864i(C0863h c0863h, ArrayList arrayList, ArrayList arrayList2) {
        this.f5277a = c0863h;
        this.f5278b = Collections.unmodifiableList(arrayList);
        this.f5279c = Collections.unmodifiableList(arrayList2);
        float f7 = ((C0863h) arrayList.get(arrayList.size() - 1)).m2544b().f5267a - c0863h.m2544b().f5267a;
        this.f5282f = f7;
        float f8 = c0863h.m2546d().f5267a - ((C0863h) arrayList2.get(arrayList2.size() - 1)).m2546d().f5267a;
        this.f5283g = f8;
        this.f5280d = m2547b(f7, arrayList, true);
        this.f5281e = m2547b(f8, arrayList2, false);
    }

    /* renamed from: b */
    public static float[] m2547b(float f7, ArrayList arrayList, boolean z6) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i7 = 1;
        while (i7 < size) {
            int i8 = i7 - 1;
            C0863h c0863h = (C0863h) arrayList.get(i8);
            C0863h c0863h2 = (C0863h) arrayList.get(i7);
            fArr[i7] = i7 == size + (-1) ? 1.0f : fArr[i8] + ((z6 ? c0863h2.m2544b().f5267a - c0863h.m2544b().f5267a : c0863h.m2546d().f5267a - c0863h2.m2546d().f5267a) / f7);
            i7++;
        }
        return fArr;
    }

    /* renamed from: c */
    public static C0863h m2548c(C0863h c0863h, int i7, int i8, float f7, int i9, int i10, float f8) {
        ArrayList arrayList = new ArrayList(c0863h.f5274b);
        arrayList.add(i8, (C0862g) arrayList.remove(i7));
        C0861f c0861f = new C0861f(c0863h.f5273a, f8);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            C0862g c0862g = (C0862g) arrayList.get(i11);
            float f9 = c0862g.f5270d;
            c0861f.m2540b((f9 / 2.0f) + f7, c0862g.f5269c, f9, i11 >= i9 && i11 <= i10, c0862g.f5271e, c0862g.f5272f);
            f7 += c0862g.f5270d;
            i11++;
        }
        return c0861f.m2542d();
    }

    /* renamed from: a */
    public final C0863h m2549a(float f7, float f8, float f9) {
        float fM4804b;
        List list;
        float[] fArr;
        float[] fArr2;
        float f10 = this.f5282f + f8;
        float f11 = f9 - this.f5283g;
        if (f7 < f10) {
            fM4804b = AbstractC2156a.m4804b(1.0f, 0.0f, f8, f10, f7);
            list = this.f5278b;
            fArr = this.f5280d;
        } else {
            if (f7 <= f11) {
                return this.f5277a;
            }
            fM4804b = AbstractC2156a.m4804b(0.0f, 1.0f, f11, f9, f7);
            list = this.f5279c;
            fArr = this.f5281e;
        }
        int size = list.size();
        float f12 = fArr[0];
        int i7 = 1;
        while (true) {
            if (i7 >= size) {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f};
                break;
            }
            float f13 = fArr[i7];
            if (fM4804b <= f13) {
                fArr2 = new float[]{AbstractC2156a.m4804b(0.0f, 1.0f, f12, f13, fM4804b), i7 - 1, i7};
                break;
            }
            i7++;
            f12 = f13;
        }
        C0863h c0863h = (C0863h) list.get((int) fArr2[1]);
        C0863h c0863h2 = (C0863h) list.get((int) fArr2[2]);
        float f14 = fArr2[0];
        float f15 = c0863h.f5273a;
        List list2 = c0863h.f5274b;
        if (f15 != c0863h2.f5273a) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List list3 = c0863h2.f5274b;
        if (list2.size() != list3.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list2.size(); i8++) {
            C0862g c0862g = (C0862g) list2.get(i8);
            C0862g c0862g2 = (C0862g) list3.get(i8);
            arrayList.add(new C0862g(AbstractC2156a.m4803a(c0862g.f5267a, c0862g2.f5267a, f14), AbstractC2156a.m4803a(c0862g.f5268b, c0862g2.f5268b, f14), AbstractC2156a.m4803a(c0862g.f5269c, c0862g2.f5269c, f14), AbstractC2156a.m4803a(c0862g.f5270d, c0862g2.f5270d, f14), false, 0.0f));
        }
        return new C0863h(c0863h.f5273a, arrayList, AbstractC2156a.m4805c(c0863h.f5275c, f14, c0863h2.f5275c), AbstractC2156a.m4805c(c0863h.f5276d, f14, c0863h2.f5276d));
    }
}
