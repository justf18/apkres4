package p151t2;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.i1 */
/* loaded from: classes.dex */
public abstract class AbstractC1894i1 {
    /* renamed from: a */
    public static void m4306a(Window window, boolean z6) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z6 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }
}
