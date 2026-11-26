package p165v2;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v2.a */
/* loaded from: classes.dex */
public abstract class AbstractC2029a {
    /* renamed from: a */
    public static Interpolator m4596a(float f7, float f8) {
        return new PathInterpolator(f7, f8);
    }

    /* renamed from: b */
    public static Interpolator m4597b(float f7, float f8, float f9, float f10) {
        return new PathInterpolator(f7, f8, f9, f10);
    }

    /* renamed from: c */
    public static Interpolator m4598c(Path path) {
        return new PathInterpolator(path);
    }
}
