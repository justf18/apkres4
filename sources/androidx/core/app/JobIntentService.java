package androidx.core.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import p059h2.AsyncTaskC0925m;
import p059h2.C0926n;
import p059h2.C0927o;
import p059h2.JobServiceEngineC0930r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: h */
    public static final HashMap f1295h = new HashMap();

    /* renamed from: c */
    public JobServiceEngineC0930r f1296c;

    /* renamed from: d */
    public C0926n f1297d;

    /* renamed from: e */
    public AsyncTaskC0925m f1298e;

    /* renamed from: f */
    public boolean f1299f = false;

    /* renamed from: g */
    public final ArrayList f1300g;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1300g = null;
        } else {
            this.f1300g = new ArrayList();
        }
    }

    /* renamed from: a */
    public final void m759a(boolean z6) {
        if (this.f1298e == null) {
            this.f1298e = new AsyncTaskC0925m(this);
            C0926n c0926n = this.f1297d;
            if (c0926n != null && z6) {
                synchronized (c0926n) {
                    try {
                        if (!c0926n.f5380c) {
                            c0926n.f5380c = true;
                            c0926n.f5379b.acquire(600000L);
                            c0926n.f5378a.release();
                        }
                    } finally {
                    }
                }
            }
            this.f1298e.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: b */
    public abstract void m760b();

    /* renamed from: c */
    public final void m761c() {
        ArrayList arrayList = this.f1300g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f1298e = null;
                    ArrayList arrayList2 = this.f1300g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        m759a(false);
                    } else if (!this.f1299f) {
                        this.f1297d.m2605a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        JobServiceEngineC0930r jobServiceEngineC0930r = this.f1296c;
        if (jobServiceEngineC0930r != null) {
            return jobServiceEngineC0930r.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            this.f1296c = new JobServiceEngineC0930r(this);
            this.f1297d = null;
            return;
        }
        this.f1296c = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap map = f1295h;
        C0926n c0926n = (C0926n) map.get(componentName);
        if (c0926n == null) {
            if (i7 >= 26) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            c0926n = new C0926n(this, componentName);
            map.put(componentName, c0926n);
        }
        this.f1297d = c0926n;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f1300g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1299f = true;
                this.f1297d.m2605a();
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i8) {
        if (this.f1300g == null) {
            return 2;
        }
        synchronized (this.f1297d) {
        }
        synchronized (this.f1300g) {
            ArrayList arrayList = this.f1300g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0927o(this, intent, i8));
            m759a(true);
        }
        return 3;
    }
}
