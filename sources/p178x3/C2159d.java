package p178x3;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.d */
/* loaded from: classes.dex */
public final class C2159d extends Property {

    /* renamed from: a */
    public static final C2159d f8737a;

    static {
        C2159d c2159d = new C2159d(Integer.class, "drawableAlphaCompat");
        new WeakHashMap();
        f8737a = c2159d;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Integer.valueOf(((Drawable) obj).getAlpha());
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((Drawable) obj).setAlpha(((Integer) obj2).intValue());
    }
}
