package p027d2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.f */
/* loaded from: classes.dex */
public final class C0702f {

    /* renamed from: a */
    public final float f4421a;

    /* renamed from: b */
    public final float f4422b;

    /* renamed from: c */
    public final float f4423c;

    /* renamed from: d */
    public final float f4424d;

    /* renamed from: e */
    public final int f4425e;

    /* renamed from: f */
    public final C0710n f4426f;

    public C0702f(Context context, XmlResourceParser xmlResourceParser) throws Resources.NotFoundException {
        this.f4421a = Float.NaN;
        this.f4422b = Float.NaN;
        this.f4423c = Float.NaN;
        this.f4424d = Float.NaN;
        this.f4425e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4578B);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4425e);
                this.f4425e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    C0710n c0710n = new C0710n();
                    this.f4426f = c0710n;
                    c0710n.m2278e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f4424d = typedArrayObtainStyledAttributes.getDimension(index, this.f4424d);
            } else if (index == 2) {
                this.f4422b = typedArrayObtainStyledAttributes.getDimension(index, this.f4422b);
            } else if (index == 3) {
                this.f4423c = typedArrayObtainStyledAttributes.getDimension(index, this.f4423c);
            } else if (index == 4) {
                this.f4421a = typedArrayObtainStyledAttributes.getDimension(index, this.f4421a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final boolean m2246a(float f7, float f8) {
        float f9 = this.f4421a;
        if (!Float.isNaN(f9) && f7 < f9) {
            return false;
        }
        float f10 = this.f4422b;
        if (!Float.isNaN(f10) && f8 < f10) {
            return false;
        }
        float f11 = this.f4423c;
        if (!Float.isNaN(f11) && f7 > f11) {
            return false;
        }
        float f12 = this.f4424d;
        return Float.isNaN(f12) || f8 <= f12;
    }
}
