package p027d2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p101m5.AbstractC1444j;
import p151t2.C1879e2;
import p151t2.C1919q1;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.g */
/* loaded from: classes.dex */
public final class C0703g {

    /* renamed from: a */
    public int f4427a;

    /* renamed from: b */
    public int f4428b;

    /* renamed from: c */
    public Object f4429c;

    /* renamed from: d */
    public Object f4430d;

    /* renamed from: e */
    public Cloneable f4431e;

    /* JADX WARN: Type inference failed for: r2v7, types: [int[], java.lang.Cloneable] */
    /* renamed from: a */
    public int m2247a(int i7) {
        int i8 = this.f4427a + 1;
        int[] iArr = (int[]) this.f4429c;
        int length = iArr.length;
        if (i8 > length) {
            int i9 = length * 2;
            int[] iArr2 = new int[i9];
            int[] iArr3 = new int[i9];
            AbstractC1444j.m3474Z(0, 14, iArr, iArr2);
            AbstractC1444j.m3474Z(0, 14, (int[]) this.f4430d, iArr3);
            this.f4429c = iArr2;
            this.f4430d = iArr3;
        }
        int i10 = this.f4427a;
        this.f4427a = i10 + 1;
        int length2 = ((int[]) this.f4431e).length;
        if (this.f4428b >= length2) {
            int i11 = length2 * 2;
            ?? r22 = new int[i11];
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i12 + 1;
                r22[i12] = i13;
                i12 = i13;
            }
            AbstractC1444j.m3474Z(0, 14, (int[]) this.f4431e, r22);
            this.f4431e = r22;
        }
        int i14 = this.f4428b;
        int[] iArr4 = (int[]) this.f4431e;
        this.f4428b = iArr4[i14];
        int[] iArr5 = (int[]) this.f4429c;
        iArr5[i10] = i7;
        ((int[]) this.f4430d)[i10] = i14;
        iArr4[i14] = i10;
        int i15 = iArr5[i10];
        while (i10 > 0) {
            int i16 = ((i10 + 1) >> 1) - 1;
            if (iArr5[i16] <= i15) {
                break;
            }
            m2250d(i16, i10);
            i10 = i16;
        }
        return i14;
    }

    /* renamed from: b */
    public void m2248b(C1879e2 c1879e2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((C1919q1) it.next()).f7851a.mo4371c() & 8) != 0) {
                ((View) this.f4430d).setTranslationY(AbstractC2156a.m4805c(this.f4428b, r3.f7851a.mo4370b(), 0));
                return;
            }
        }
    }

    /* renamed from: c */
    public void m2249c(Context context, XmlResourceParser xmlResourceParser) {
        C0710n c0710n = new C0710n();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            String attributeName = xmlResourceParser.getAttributeName(i7);
            String attributeValue = xmlResourceParser.getAttributeValue(i7);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                c0710n.m2282k(context, xmlResourceParser);
                ((SparseArray) this.f4431e).put(identifier, c0710n);
                return;
            }
        }
    }

    /* renamed from: d */
    public void m2250d(int i7, int i8) {
        int[] iArr = (int[]) this.f4429c;
        int[] iArr2 = (int[]) this.f4430d;
        int[] iArr3 = (int[]) this.f4431e;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
        int i10 = iArr2[i7];
        iArr2[i7] = iArr2[i8];
        iArr2[i8] = i10;
        iArr3[iArr2[i7]] = i7;
        iArr3[iArr2[i8]] = i8;
    }

    /* renamed from: e */
    public void m2251e(float f7, float f8, int i7) {
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f4429c;
        SparseArray sparseArray = (SparseArray) this.f4430d;
        int i8 = this.f4427a;
        int i9 = 0;
        if (i8 != i7) {
            this.f4427a = i7;
            C0701e c0701e = (C0701e) sparseArray.get(i7);
            ArrayList arrayList = c0701e.f4418b;
            while (true) {
                if (i9 >= arrayList.size()) {
                    i9 = -1;
                    break;
                } else if (((C0702f) arrayList.get(i9)).m2246a(f7, f8)) {
                    break;
                } else {
                    i9++;
                }
            }
            ArrayList arrayList2 = c0701e.f4418b;
            C0710n c0710n = i9 == -1 ? c0701e.f4420d : ((C0702f) arrayList2.get(i9)).f4426f;
            if (i9 != -1) {
                int i10 = ((C0702f) arrayList2.get(i9)).f4425e;
            }
            if (c0710n == null) {
                return;
            }
            this.f4428b = i9;
            c0710n.m2276b(constraintLayout);
            return;
        }
        C0701e c0701e2 = i7 == -1 ? (C0701e) sparseArray.valueAt(0) : (C0701e) sparseArray.get(i8);
        int i11 = this.f4428b;
        if (i11 == -1 || !((C0702f) c0701e2.f4418b.get(i11)).m2246a(f7, f8)) {
            ArrayList arrayList3 = c0701e2.f4418b;
            while (true) {
                if (i9 >= arrayList3.size()) {
                    i9 = -1;
                    break;
                } else if (((C0702f) arrayList3.get(i9)).m2246a(f7, f8)) {
                    break;
                } else {
                    i9++;
                }
            }
            ArrayList arrayList4 = c0701e2.f4418b;
            if (this.f4428b == i9) {
                return;
            }
            C0710n c0710n2 = i9 == -1 ? null : ((C0702f) arrayList4.get(i9)).f4426f;
            if (i9 != -1) {
                int i12 = ((C0702f) arrayList4.get(i9)).f4425e;
            }
            if (c0710n2 == null) {
                return;
            }
            this.f4428b = i9;
            c0710n2.m2276b(constraintLayout);
        }
    }
}
