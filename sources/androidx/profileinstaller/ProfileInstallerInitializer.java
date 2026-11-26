package androidx.profileinstaller;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p040f.RunnableC0781l;
import p091l3.AbstractC1370g;
import p091l3.C1372i;
import p114o3.InterfaceC1546b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC1546b {
    @Override // p114o3.InterfaceC1546b
    /* renamed from: a */
    public final List mo797a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p114o3.InterfaceC1546b
    /* renamed from: b */
    public final Object mo798b(Context context) {
        AbstractC1370g.m3375a(new RunnableC0781l(this, context.getApplicationContext()));
        return new C1372i(0);
    }
}
