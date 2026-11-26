package p059h2;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.q */
/* loaded from: classes.dex */
public final class C0929q implements InterfaceC0928p {

    /* renamed from: a */
    public final JobWorkItem f5384a;

    /* renamed from: b */
    public final /* synthetic */ JobServiceEngineC0930r f5385b;

    public C0929q(JobServiceEngineC0930r jobServiceEngineC0930r, JobWorkItem jobWorkItem) {
        this.f5385b = jobServiceEngineC0930r;
        this.f5384a = jobWorkItem;
    }

    @Override // p059h2.InterfaceC0928p
    /* renamed from: a */
    public final void mo2606a() {
        synchronized (this.f5385b.f5387b) {
            try {
                JobParameters jobParameters = this.f5385b.f5388c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f5384a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p059h2.InterfaceC0928p
    public final Intent getIntent() {
        return this.f5384a.getIntent();
    }
}
