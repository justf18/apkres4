package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC0328r {

    /* renamed from: c */
    public static int f116c;

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) throws SecurityException {
        if (enumC0318m != EnumC0318m.ON_DESTROY) {
            return;
        }
        if (f116c == 0) {
            try {
                f116c = 2;
                InputMethodManager.class.getDeclaredField("mServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mNextServedView").setAccessible(true);
                InputMethodManager.class.getDeclaredField("mH").setAccessible(true);
                f116c = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f116c == 1) {
            throw null;
        }
    }
}
