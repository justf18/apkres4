package p151t2;

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC1897j0 {
    /* renamed from: a */
    public static Rect m4307a(View view) {
        return view.getClipBounds();
    }

    /* renamed from: b */
    public static boolean m4308b(View view) {
        return view.isInLayout();
    }

    /* renamed from: c */
    public static void m4309c(View view, Rect rect) {
        view.setClipBounds(rect);
    }
}
