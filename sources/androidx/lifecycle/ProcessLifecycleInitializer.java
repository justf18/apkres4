package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p101m5.C1454t;
import p114o3.C1545a;
import p114o3.InterfaceC1546b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC1546b {
    @Override // p114o3.InterfaceC1546b
    /* renamed from: a */
    public final List mo797a() {
        return C1454t.f6719c;
    }

    @Override // p114o3.InterfaceC1546b
    /* renamed from: b */
    public final Object mo798b(Context context) {
        AbstractC2326h.m5099e("context", context);
        C1545a c1545aM3673c = C1545a.m3673c(context);
        AbstractC2326h.m5098d("getInstance(context)", c1545aM3673c);
        if (!c1545aM3673c.f6933b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0326q.f1785a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.Application", applicationContext);
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0324p());
        }
        C0301d0 c0301d0 = C0301d0.f1737k;
        c0301d0.getClass();
        c0301d0.f1742g = new Handler();
        c0301d0.f1743h.m1045e(EnumC0318m.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.Application", applicationContext2);
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C0299c0(c0301d0));
        return c0301d0;
    }
}
