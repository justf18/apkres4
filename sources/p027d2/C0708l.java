package p027d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.l */
/* loaded from: classes.dex */
public final class C0708l {

    /* renamed from: a */
    public boolean f4535a;

    /* renamed from: b */
    public int f4536b;

    /* renamed from: c */
    public int f4537c;

    /* renamed from: d */
    public float f4538d;

    /* renamed from: e */
    public float f4539e;

    /* renamed from: a */
    public final void m2265a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0714r.f4603w);
        this.f4535a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 1) {
                this.f4538d = typedArrayObtainStyledAttributes.getFloat(index, this.f4538d);
            } else if (index == 0) {
                int i8 = typedArrayObtainStyledAttributes.getInt(index, this.f4536b);
                this.f4536b = i8;
                this.f4536b = C0710n.f4555g[i8];
            } else if (index == 4) {
                this.f4537c = typedArrayObtainStyledAttributes.getInt(index, this.f4537c);
            } else if (index == 3) {
                this.f4539e = typedArrayObtainStyledAttributes.getFloat(index, this.f4539e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
