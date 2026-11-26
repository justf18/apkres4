package p040f;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.e */
/* loaded from: classes.dex */
public final class HandlerC0767e extends Handler {

    /* renamed from: a */
    public WeakReference f4858a;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == -3 || i7 == -2 || i7 == -1) {
            ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f4858a.get(), message.what);
        } else {
            if (i7 != 1) {
                return;
            }
            ((DialogInterface) message.obj).dismiss();
        }
    }
}
