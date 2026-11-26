package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.InterfaceC0302e;
import androidx.lifecycle.InterfaceC0332t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p114o3.C1545a;
import p114o3.InterfaceC1546b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC1546b {
    @Override // p114o3.InterfaceC1546b
    /* renamed from: a */
    public final List mo797a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p114o3.InterfaceC1546b
    /* renamed from: b */
    public final Object mo798b(Context context) {
        Object objM3675b;
        C0235o c0235o = new C0235o();
        c0235o.f1437a = context.getApplicationContext();
        C0243w c0243w = new C0243w(c0235o);
        c0243w.f1414a = 1;
        if (C0232l.f1421k == null) {
            synchronized (C0232l.f1420j) {
                try {
                    if (C0232l.f1421k == null) {
                        C0232l.f1421k = new C0232l(c0243w);
                    }
                } finally {
                }
            }
        }
        C1545a c1545aM3673c = C1545a.m3673c(context);
        c1545aM3673c.getClass();
        synchronized (C1545a.f6931e) {
            try {
                objM3675b = c1545aM3673c.f6932a.get(ProcessLifecycleInitializer.class);
                if (objM3675b == null) {
                    objM3675b = c1545aM3673c.m3675b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        final AbstractC0322o lifecycle = ((InterfaceC0332t) objM3675b).getLifecycle();
        lifecycle.mo1038a(new InterfaceC0302e(this) { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.InterfaceC0302e
            /* renamed from: b */
            public final void mo292b(InterfaceC0332t interfaceC0332t) {
                (Build.VERSION.SDK_INT >= 28 ? AbstractC0218b.m804a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0236p(), 500L);
                lifecycle.mo1039b(this);
            }
        });
        return Boolean.TRUE;
    }
}
