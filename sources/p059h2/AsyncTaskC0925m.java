package p059h2;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.m */
/* loaded from: classes.dex */
public final class AsyncTaskC0925m extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ JobIntentService f5377a;

    public AsyncTaskC0925m(JobIntentService jobIntentService) {
        this.f5377a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        InterfaceC0928p c0929q;
        while (true) {
            JobIntentService jobIntentService = this.f5377a;
            JobServiceEngineC0930r jobServiceEngineC0930r = jobIntentService.f1296c;
            if (jobServiceEngineC0930r != null) {
                synchronized (jobServiceEngineC0930r.f5387b) {
                    try {
                        JobParameters jobParameters = jobServiceEngineC0930r.f5388c;
                        if (jobParameters != null) {
                            JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                            if (jobWorkItemDequeueWork != null) {
                                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(jobServiceEngineC0930r.f5386a.getClassLoader());
                                c0929q = new C0929q(jobServiceEngineC0930r, jobWorkItemDequeueWork);
                            }
                        }
                    } finally {
                    }
                }
            } else {
                synchronized (jobIntentService.f1300g) {
                    try {
                        c0929q = jobIntentService.f1300g.size() > 0 ? (InterfaceC0928p) jobIntentService.f1300g.remove(0) : null;
                    } finally {
                    }
                }
            }
            if (c0929q == null) {
                return null;
            }
            JobIntentService jobIntentService2 = this.f5377a;
            c0929q.getIntent();
            jobIntentService2.m760b();
            c0929q.mo2606a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f5377a.m761c();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f5377a.m761c();
    }
}
