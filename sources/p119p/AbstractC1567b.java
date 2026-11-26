package p119p;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p.b */
/* loaded from: classes.dex */
public abstract class AbstractC1567b extends Drawable {

    /* renamed from: a */
    public static final double f6951a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m3714a(float f7, float f8, boolean z6) {
        if (!z6) {
            return f7;
        }
        return (float) (((1.0d - f6951a) * f8) + f7);
    }

    /* renamed from: b */
    public static float m3715b(float f7, float f8, boolean z6) {
        if (!z6) {
            return f7 * 1.5f;
        }
        return (float) (((1.0d - f6951a) * f8) + (f7 * 1.5f));
    }
}
