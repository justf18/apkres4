package p059h2;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import androidx.core.app.JobIntentService;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.r */
/* loaded from: classes.dex */
public final class JobServiceEngineC0930r extends JobServiceEngine {

    /* renamed from: a */
    public final JobIntentService f5386a;

    /* renamed from: b */
    public final Object f5387b;

    /* renamed from: c */
    public JobParameters f5388c;

    public JobServiceEngineC0930r(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f5387b = new Object();
        this.f5386a = jobIntentService;
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        this.f5388c = jobParameters;
        this.f5386a.m759a(false);
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        AsyncTaskC0925m asyncTaskC0925m = this.f5386a.f1298e;
        if (asyncTaskC0925m != null) {
            asyncTaskC0925m.cancel(false);
        }
        synchronized (this.f5387b) {
            this.f5388c = null;
        }
        return true;
    }
}
