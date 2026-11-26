package p087l;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.C0091u;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.e3 */
/* loaded from: classes.dex */
public abstract class AbstractC1244e3 {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m3156a(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m3157b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C0091u(2, runnable);
    }

    /* renamed from: c */
    public static void m3158c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: d */
    public static void m3159d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
