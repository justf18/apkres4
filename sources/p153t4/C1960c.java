package p153t4;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.C0091u;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.c */
/* loaded from: classes.dex */
public class C1960c {

    /* renamed from: a */
    public OnBackInvokedCallback f7914a;

    /* renamed from: a */
    public OnBackInvokedCallback mo4476a(InterfaceC1959b interfaceC1959b) {
        Objects.requireNonNull(interfaceC1959b);
        return new C0091u(3, interfaceC1959b);
    }

    /* renamed from: b */
    public void m4477b(InterfaceC1959b interfaceC1959b, View view, boolean z6) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (this.f7914a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
            OnBackInvokedCallback onBackInvokedCallbackMo4476a = mo4476a(interfaceC1959b);
            this.f7914a = onBackInvokedCallbackMo4476a;
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z6 ? 1000000 : 0, onBackInvokedCallbackMo4476a);
        }
    }

    /* renamed from: c */
    public void m4478c(View view) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f7914a);
        this.f7914a = null;
    }
}
