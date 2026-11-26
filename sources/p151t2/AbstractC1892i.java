package p151t2;

import android.graphics.Rect;
import android.view.DisplayCutout;
import java.util.List;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1892i {
    /* renamed from: a */
    public static DisplayCutout m4289a(Rect rect, List<Rect> list) {
        return new DisplayCutout(rect, list);
    }

    /* renamed from: b */
    public static List<Rect> m4290b(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    /* renamed from: c */
    public static int m4291c(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: d */
    public static int m4292d(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: e */
    public static int m4293e(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: f */
    public static int m4294f(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
