package p027d2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.v */
/* loaded from: classes.dex */
public final class C0718v {

    /* renamed from: a */
    public final float f4611a;

    /* renamed from: b */
    public final float f4612b;

    /* renamed from: c */
    public final float f4613c;

    /* renamed from: d */
    public final float f4614d;

    /* renamed from: e */
    public final int f4615e;

    public C0718v(Context context, XmlResourceParser xmlResourceParser) throws Resources.NotFoundException {
        this.f4611a = Float.NaN;
        this.f4612b = Float.NaN;
        this.f4613c = Float.NaN;
        this.f4614d = Float.NaN;
        this.f4615e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4578B);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4615e);
                this.f4615e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == 1) {
                this.f4614d = typedArrayObtainStyledAttributes.getDimension(index, this.f4614d);
            } else if (index == 2) {
                this.f4612b = typedArrayObtainStyledAttributes.getDimension(index, this.f4612b);
            } else if (index == 3) {
                this.f4613c = typedArrayObtainStyledAttributes.getDimension(index, this.f4613c);
            } else if (index == 4) {
                this.f4611a = typedArrayObtainStyledAttributes.getDimension(index, this.f4611a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final boolean m2284a(float f7, float f8) {
        float f9 = this.f4611a;
        if (!Float.isNaN(f9) && f7 < f9) {
            return false;
        }
        float f10 = this.f4612b;
        if (!Float.isNaN(f10) && f8 < f10) {
            return false;
        }
        float f11 = this.f4613c;
        if (!Float.isNaN(f11) && f7 > f11) {
            return false;
        }
        float f12 = this.f4614d;
        return Float.isNaN(f12) || f8 <= f12;
    }
}
