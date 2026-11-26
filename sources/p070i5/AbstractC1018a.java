package p070i5;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p072j.C1088e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i5.a */
/* loaded from: classes.dex */
public abstract class AbstractC1018a {

    /* renamed from: a */
    public static final int[] f5689a = {R.attr.theme, com.sekolah.cbt.R.attr.theme};

    /* renamed from: b */
    public static final int[] f5690b = {com.sekolah.cbt.R.attr.materialThemeOverlay};

    /* renamed from: a */
    public static Context m2840a(Context context, AttributeSet attributeSet, int i7, int i8) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5690b, i7, i8);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z6 = (context instanceof C1088e) && ((C1088e) context).f5784a == resourceId;
        if (resourceId == 0 || z6) {
            return context;
        }
        C1088e c1088e = new C1088e(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f5689a);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            c1088e.getTheme().applyStyle(resourceId2, true);
        }
        return c1088e;
    }
}
