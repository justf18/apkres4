package androidx.activity;

import android.window.OnBackInvokedCallback;
import java.lang.reflect.InvocationTargetException;
import p040f.LayoutInflaterFactory2C0798z;
import p153t4.InterfaceC1959b;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.u */
/* loaded from: classes.dex */
public final /* synthetic */ class C0091u implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f184a;

    /* renamed from: b */
    public final /* synthetic */ Object f185b;

    public /* synthetic */ C0091u(int i7, Object obj) {
        this.f184a = i7;
        this.f185b = obj;
    }

    public final void onBackInvoked() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        switch (this.f184a) {
            case 0:
                InterfaceC2208a interfaceC2208a = (InterfaceC2208a) this.f185b;
                AbstractC2326h.m5099e("$onBackInvoked", interfaceC2208a);
                interfaceC2208a.invoke();
                break;
            case 1:
                ((LayoutInflaterFactory2C0798z) this.f185b).m2404D();
                break;
            case 2:
                ((Runnable) this.f185b).run();
                break;
            default:
                ((InterfaceC1959b) this.f185b).mo1870a();
                break;
        }
    }
}
