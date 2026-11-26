package p040f;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.AbstractC0076p;
import androidx.activity.C0091u;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.t */
/* loaded from: classes.dex */
public abstract class AbstractC0792t {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m2392a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m2393b(Object obj, LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z) {
        Objects.requireNonNull(layoutInflaterFactory2C0798z);
        C0091u c0091u = new C0091u(1, layoutInflaterFactory2C0798z);
        AbstractC0076p.m166f(obj).registerOnBackInvokedCallback(1000000, c0091u);
        return c0091u;
    }

    /* renamed from: c */
    public static void m2394c(Object obj, Object obj2) {
        AbstractC0076p.m166f(obj).unregisterOnBackInvokedCallback(AbstractC0076p.m162b(obj2));
    }
}
