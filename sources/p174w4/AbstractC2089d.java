package p174w4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.d */
/* loaded from: classes.dex */
public abstract class AbstractC2089d {

    /* renamed from: a */
    public int f8297a;

    /* renamed from: b */
    public int f8298b;

    /* renamed from: c */
    public int[] f8299c;

    /* renamed from: d */
    public int f8300d;

    /* renamed from: e */
    public int f8301e;

    /* renamed from: f */
    public int f8302f;

    public AbstractC2089d(Context context, AttributeSet attributeSet, int i7, int i8) throws Resources.NotFoundException {
        this.f8299c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        AbstractC1769e0.m4082c(context, attributeSet, i7, i8);
        int[] iArr = AbstractC2085a.f8263d;
        AbstractC1769e0.m4083d(context, attributeSet, iArr, i7, i8, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, i8);
        this.f8297a = AbstractC1593j.m3794x(context, typedArrayObtainStyledAttributes, 8, dimensionPixelSize);
        this.f8298b = Math.min(AbstractC1593j.m3794x(context, typedArrayObtainStyledAttributes, 7, 0), this.f8297a / 2);
        this.f8301e = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.f8302f = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f8299c = new int[]{AbstractC0836a.m2461F(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            this.f8299c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            this.f8299c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f8300d = typedArrayObtainStyledAttributes.getColor(6, -1);
        } else {
            this.f8300d = this.f8299c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f7 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f8300d = AbstractC0836a.m2499m(this.f8300d, (int) (f7 * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public abstract void mo4641a();
}
