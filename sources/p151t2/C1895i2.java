package p151t2;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p121p1.AbstractC1593j;
import p134r.C1732b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.i2 */
/* loaded from: classes.dex */
public final class C1895i2 {

    /* renamed from: a */
    public final AbstractC1593j f7820a;

    public C1895i2(WindowInsetsController windowInsetsController) {
        this.f7820a = new C1891h2(windowInsetsController, new C1732b(windowInsetsController));
    }

    public C1895i2(Window window, View view) {
        C1732b c1732b = new C1732b(view);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            C1891h2 c1891h2 = new C1891h2(window.getInsetsController(), c1732b);
            c1891h2.f7819m = window;
            this.f7820a = c1891h2;
        } else if (i7 >= 26) {
            this.f7820a = new C1887g2(window, c1732b);
        } else {
            this.f7820a = new C1883f2(window, c1732b);
        }
    }
}
