package p059h2;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.o */
/* loaded from: classes.dex */
public final class C0927o implements InterfaceC0928p {

    /* renamed from: a */
    public final Intent f5381a;

    /* renamed from: b */
    public final int f5382b;

    /* renamed from: c */
    public final /* synthetic */ JobIntentService f5383c;

    public C0927o(JobIntentService jobIntentService, Intent intent, int i7) {
        this.f5383c = jobIntentService;
        this.f5381a = intent;
        this.f5382b = i7;
    }

    @Override // p059h2.InterfaceC0928p
    /* renamed from: a */
    public final void mo2606a() {
        this.f5383c.stopSelf(this.f5382b);
    }

    @Override // p059h2.InterfaceC0928p
    public final Intent getIntent() {
        return this.f5381a;
    }
}
