package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Handler;
import androidx.activity.RunnableC0064d;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000a.AbstractC0000a;
import p012b2.C0482g0;
import p015b5.C0525f;
import p025d0.C0683m;
import p121p1.AbstractC1593j;
import p129q2.AbstractC1696b;
import p129q2.C1701g;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.v */
/* loaded from: classes.dex */
public final class C0242v implements InterfaceC0231k {

    /* renamed from: a */
    public final Context f1452a;

    /* renamed from: b */
    public final C0482g0 f1453b;

    /* renamed from: c */
    public final C0525f f1454c;

    /* renamed from: d */
    public final Object f1455d = new Object();

    /* renamed from: e */
    public Handler f1456e;

    /* renamed from: f */
    public ThreadPoolExecutor f1457f;

    /* renamed from: g */
    public ThreadPoolExecutor f1458g;

    /* renamed from: h */
    public AbstractC0000a f1459h;

    public C0242v(Context context, C0482g0 c0482g0) {
        AbstractC1593j.m3777k("Context cannot be null", context);
        this.f1452a = context.getApplicationContext();
        this.f1453b = c0482g0;
        this.f1454c = C0243w.f1460d;
    }

    @Override // androidx.emoji2.text.InterfaceC0231k
    /* renamed from: a */
    public final void mo827a(AbstractC0000a abstractC0000a) {
        synchronized (this.f1455d) {
            this.f1459h = abstractC0000a;
        }
        synchronized (this.f1455d) {
            try {
                if (this.f1459h == null) {
                    return;
                }
                if (this.f1457f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0216a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1458g = threadPoolExecutor;
                    this.f1457f = threadPoolExecutor;
                }
                this.f1457f.execute(new RunnableC0064d(6, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m889b() {
        synchronized (this.f1455d) {
            try {
                this.f1459h = null;
                Handler handler = this.f1456e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1456e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1458g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1457f = null;
                this.f1458g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final C1701g m890c() throws Resources.NotFoundException {
        try {
            C0525f c0525f = this.f1454c;
            Context context = this.f1452a;
            C0482g0 c0482g0 = this.f1453b;
            c0525f.getClass();
            C0683m c0683mM3969a = AbstractC1696b.m3969a(context, c0482g0);
            int i7 = c0683mM3969a.f4316c;
            if (i7 != 0) {
                throw new RuntimeException(AbstractC2233g0.m4894a("fetchFonts failed (", i7, ")"));
            }
            C1701g[] c1701gArr = (C1701g[]) c0683mM3969a.f4317d;
            if (c1701gArr == null || c1701gArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c1701gArr[0];
        } catch (PackageManager.NameNotFoundException e7) {
            throw new RuntimeException("provider not found", e7);
        }
    }
}
