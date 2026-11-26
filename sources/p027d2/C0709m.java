package p027d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.m */
/* loaded from: classes.dex */
public final class C0709m {

    /* renamed from: o */
    public static final SparseIntArray f4540o;

    /* renamed from: a */
    public boolean f4541a;

    /* renamed from: b */
    public float f4542b;

    /* renamed from: c */
    public float f4543c;

    /* renamed from: d */
    public float f4544d;

    /* renamed from: e */
    public float f4545e;

    /* renamed from: f */
    public float f4546f;

    /* renamed from: g */
    public float f4547g;

    /* renamed from: h */
    public float f4548h;

    /* renamed from: i */
    public int f4549i;

    /* renamed from: j */
    public float f4550j;

    /* renamed from: k */
    public float f4551k;

    /* renamed from: l */
    public float f4552l;

    /* renamed from: m */
    public boolean f4553m;

    /* renamed from: n */
    public float f4554n;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4540o = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* renamed from: a */
    public final void m2266a(C0709m c0709m) {
        this.f4541a = c0709m.f4541a;
        this.f4542b = c0709m.f4542b;
        this.f4543c = c0709m.f4543c;
        this.f4544d = c0709m.f4544d;
        this.f4545e = c0709m.f4545e;
        this.f4546f = c0709m.f4546f;
        this.f4547g = c0709m.f4547g;
        this.f4548h = c0709m.f4548h;
        this.f4549i = c0709m.f4549i;
        this.f4550j = c0709m.f4550j;
        this.f4551k = c0709m.f4551k;
        this.f4552l = c0709m.f4552l;
        this.f4553m = c0709m.f4553m;
        this.f4554n = c0709m.f4554n;
    }

    /* renamed from: b */
    public final void m2267b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4606z);
        this.f4541a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (f4540o.get(index)) {
                case 1:
                    this.f4542b = typedArrayObtainStyledAttributes.getFloat(index, this.f4542b);
                    break;
                case 2:
                    this.f4543c = typedArrayObtainStyledAttributes.getFloat(index, this.f4543c);
                    break;
                case 3:
                    this.f4544d = typedArrayObtainStyledAttributes.getFloat(index, this.f4544d);
                    break;
                case 4:
                    this.f4545e = typedArrayObtainStyledAttributes.getFloat(index, this.f4545e);
                    break;
                case 5:
                    this.f4546f = typedArrayObtainStyledAttributes.getFloat(index, this.f4546f);
                    break;
                case 6:
                    this.f4547g = typedArrayObtainStyledAttributes.getDimension(index, this.f4547g);
                    break;
                case 7:
                    this.f4548h = typedArrayObtainStyledAttributes.getDimension(index, this.f4548h);
                    break;
                case 8:
                    this.f4550j = typedArrayObtainStyledAttributes.getDimension(index, this.f4550j);
                    break;
                case 9:
                    this.f4551k = typedArrayObtainStyledAttributes.getDimension(index, this.f4551k);
                    break;
                case 10:
                    this.f4552l = typedArrayObtainStyledAttributes.getDimension(index, this.f4552l);
                    break;
                case 11:
                    this.f4553m = true;
                    this.f4554n = typedArrayObtainStyledAttributes.getDimension(index, this.f4554n);
                    break;
                case 12:
                    this.f4549i = C0710n.m2271l(typedArrayObtainStyledAttributes, index, this.f4549i);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
