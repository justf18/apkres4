package p098m2;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1427a {
    /* renamed from: a */
    public static int m3412a(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* renamed from: b */
    public static Drawable m3413b(DrawableContainer.DrawableContainerState drawableContainerState, int i7) {
        return drawableContainerState.getChild(i7);
    }

    /* renamed from: c */
    public static Drawable m3414c(InsetDrawable insetDrawable) {
        return insetDrawable.getDrawable();
    }

    /* renamed from: d */
    public static boolean m3415d(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    /* renamed from: e */
    public static void m3416e(Drawable drawable, boolean z6) {
        drawable.setAutoMirrored(z6);
    }
}
