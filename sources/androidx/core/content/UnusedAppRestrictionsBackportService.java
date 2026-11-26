package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p075j2.BinderC1122e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: c */
    public final BinderC1122e f1307c = new BinderC1122e(this);

    /* renamed from: a */
    public abstract void m762a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f1307c;
    }
}
