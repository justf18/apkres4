package androidx.compose.p008ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p034e1.C0739a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.t0 */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0188t0 implements ComponentCallbacks2 {

    /* renamed from: c */
    public final /* synthetic */ Configuration f912c;

    /* renamed from: d */
    public final /* synthetic */ C0739a f913d;

    public ComponentCallbacks2C0188t0(Configuration configuration, C0739a c0739a) {
        this.f912c = configuration;
        this.f913d = c0739a;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f912c;
        configuration2.updateFrom(configuration);
        Iterator it = this.f913d.f4747a.entrySet().iterator();
        while (it.hasNext()) {
            if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() != null) {
                throw new ClassCastException();
            }
            it.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f913d.f4747a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        this.f913d.f4747a.clear();
    }
}
