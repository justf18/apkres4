package p038e5;

import android.os.Handler;
import android.os.Message;
import p016c.C0546a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e5.c */
/* loaded from: classes.dex */
public final class C0754c implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ C0546a f4816a;

    public C0754c(C0546a c0546a) {
        this.f4816a = c0546a;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        C0546a c0546a = this.f4816a;
        if (message.obj != null) {
            throw new ClassCastException();
        }
        synchronized (c0546a.f3012a) {
            throw null;
        }
    }
}
