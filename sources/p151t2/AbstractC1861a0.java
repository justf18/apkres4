package p151t2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC1861a0 {
    /* renamed from: a */
    public static PointerIcon m4209a(Bitmap bitmap, float f7, float f8) {
        return PointerIcon.create(bitmap, f7, f8);
    }

    /* renamed from: b */
    public static PointerIcon m4210b(Context context, int i7) {
        return PointerIcon.getSystemIcon(context, i7);
    }

    /* renamed from: c */
    public static PointerIcon m4211c(Resources resources, int i7) {
        return PointerIcon.load(resources, i7);
    }
}
