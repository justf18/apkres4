package p059h2;

import android.content.ComponentName;
import android.os.PowerManager;
import androidx.core.app.JobIntentService;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.n */
/* loaded from: classes.dex */
public final class C0926n {

    /* renamed from: a */
    public final PowerManager.WakeLock f5378a;

    /* renamed from: b */
    public final PowerManager.WakeLock f5379b;

    /* renamed from: c */
    public boolean f5380c;

    public C0926n(JobIntentService jobIntentService, ComponentName componentName) {
        jobIntentService.getApplicationContext();
        PowerManager powerManager = (PowerManager) jobIntentService.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f5378a = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f5379b = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    /* renamed from: a */
    public final void m2605a() {
        synchronized (this) {
            try {
                if (this.f5380c) {
                    this.f5380c = false;
                    this.f5379b.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
