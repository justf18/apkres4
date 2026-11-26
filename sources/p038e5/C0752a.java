package p038e5;

import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e5.a */
/* loaded from: classes.dex */
public final class C0752a implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 0) {
            message.obj.getClass();
            throw new ClassCastException();
        }
        if (i7 != 1) {
            return false;
        }
        message.obj.getClass();
        throw new ClassCastException();
    }
}
