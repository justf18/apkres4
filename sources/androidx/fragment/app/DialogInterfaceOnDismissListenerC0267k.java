package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.k */
/* loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0267k implements DialogInterface.OnDismissListener {

    /* renamed from: c */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0271m f1586c;

    public DialogInterfaceOnDismissListenerC0267k(DialogInterfaceOnCancelListenerC0271m dialogInterfaceOnCancelListenerC0271m) {
        this.f1586c = dialogInterfaceOnCancelListenerC0271m;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0271m dialogInterfaceOnCancelListenerC0271m = this.f1586c;
        Dialog dialog = dialogInterfaceOnCancelListenerC0271m.f1612c0;
        if (dialog != null) {
            dialogInterfaceOnCancelListenerC0271m.onDismiss(dialog);
        }
    }
}
