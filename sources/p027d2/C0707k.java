package p027d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.k */
/* loaded from: classes.dex */
public final class C0707k {

    /* renamed from: n */
    public static final SparseIntArray f4521n;

    /* renamed from: a */
    public boolean f4522a;

    /* renamed from: b */
    public int f4523b;

    /* renamed from: c */
    public int f4524c;

    /* renamed from: d */
    public String f4525d;

    /* renamed from: e */
    public int f4526e;

    /* renamed from: f */
    public int f4527f;

    /* renamed from: g */
    public float f4528g;

    /* renamed from: h */
    public float f4529h;

    /* renamed from: i */
    public float f4530i;

    /* renamed from: j */
    public int f4531j;

    /* renamed from: k */
    public String f4532k;

    /* renamed from: l */
    public int f4533l;

    /* renamed from: m */
    public int f4534m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4521n = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* renamed from: a */
    public final void m2263a(C0707k c0707k) {
        this.f4522a = c0707k.f4522a;
        this.f4523b = c0707k.f4523b;
        this.f4525d = c0707k.f4525d;
        this.f4526e = c0707k.f4526e;
        this.f4527f = c0707k.f4527f;
        this.f4529h = c0707k.f4529h;
        this.f4528g = c0707k.f4528g;
    }

    /* renamed from: b */
    public final void m2264b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4594n);
        this.f4522a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (f4521n.get(index)) {
                case 1:
                    this.f4529h = typedArrayObtainStyledAttributes.getFloat(index, this.f4529h);
                    break;
                case 2:
                    this.f4526e = typedArrayObtainStyledAttributes.getInt(index, this.f4526e);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f4525d = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f4525d = C2069e.f8183d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    this.f4527f = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f4523b = C0710n.m2271l(typedArrayObtainStyledAttributes, index, this.f4523b);
                    break;
                case 6:
                    this.f4524c = typedArrayObtainStyledAttributes.getInteger(index, this.f4524c);
                    break;
                case 7:
                    this.f4528g = typedArrayObtainStyledAttributes.getFloat(index, this.f4528g);
                    break;
                case 8:
                    this.f4531j = typedArrayObtainStyledAttributes.getInteger(index, this.f4531j);
                    break;
                case 9:
                    this.f4530i = typedArrayObtainStyledAttributes.getFloat(index, this.f4530i);
                    break;
                case 10:
                    int i8 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i8 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f4534m = resourceId;
                        if (resourceId != -1) {
                            this.f4533l = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i8 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f4532k = string;
                        if (string.indexOf("/") > 0) {
                            this.f4534m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f4533l = -2;
                            break;
                        } else {
                            this.f4533l = -1;
                            break;
                        }
                    } else {
                        this.f4533l = typedArrayObtainStyledAttributes.getInteger(index, this.f4534m);
                        break;
                    }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
