package p151t2;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.l0 */
/* loaded from: classes.dex */
public abstract class AbstractC1903l0 {
    /* renamed from: a */
    public static WindowInsets m4321a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsets m4322b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: c */
    public static void m4323c(View view) {
        view.requestApplyInsets();
    }
}
