package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0320n;
import androidx.lifecycle.InterfaceC0332t;
import java.util.Iterator;
import java.util.ListIterator;
import p101m5.C1443i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.a0 */
/* loaded from: classes.dex */
public final class C0061a0 {

    /* renamed from: a */
    public final Runnable f122a;

    /* renamed from: b */
    public final C1443i f123b = new C1443i();

    /* renamed from: c */
    public AbstractC0078r f124c;

    /* renamed from: d */
    public final OnBackInvokedCallback f125d;

    /* renamed from: e */
    public OnBackInvokedDispatcher f126e;

    /* renamed from: f */
    public boolean f127f;

    /* renamed from: g */
    public boolean f128g;

    public C0061a0(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackM177a;
        this.f122a = runnable;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            if (i7 >= 34) {
                onBackInvokedCallbackM177a = C0094x.f191a.m180a(new C0089s(this, 0), new C0089s(this, 1), new C0090t(this, 0), new C0090t(this, 1));
            } else {
                onBackInvokedCallbackM177a = C0092v.f186a.m177a(new C0090t(this, 2));
            }
            this.f125d = onBackInvokedCallbackM177a;
        }
    }

    /* renamed from: a */
    public final void m135a(InterfaceC0332t interfaceC0332t, AbstractC0078r abstractC0078r) {
        AbstractC2326h.m5099e("onBackPressedCallback", abstractC0078r);
        AbstractC0322o lifecycle = interfaceC0332t.getLifecycle();
        if (((C0335v) lifecycle).f1794c == EnumC0320n.f1771c) {
            return;
        }
        abstractC0078r.addCancellable(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, abstractC0078r));
        m138d();
        abstractC0078r.setEnabledChangedCallback$activity_release(new C0096z(0, this, C0061a0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 0));
    }

    /* renamed from: b */
    public final void m136b() {
        Object objPrevious;
        C1443i c1443i = this.f123b;
        ListIterator listIterator = c1443i.listIterator(c1443i.mo3463a());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((AbstractC0078r) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        AbstractC0078r abstractC0078r = (AbstractC0078r) objPrevious;
        this.f124c = null;
        if (abstractC0078r != null) {
            abstractC0078r.handleOnBackPressed();
        } else {
            this.f122a.run();
        }
    }

    /* renamed from: c */
    public final void m137c(boolean z6) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f126e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f125d) == null) {
            return;
        }
        C0092v c0092v = C0092v.f186a;
        if (z6 && !this.f127f) {
            c0092v.m178b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f127f = true;
        } else {
            if (z6 || !this.f127f) {
                return;
            }
            c0092v.m179c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f127f = false;
        }
    }

    /* renamed from: d */
    public final void m138d() {
        boolean z6 = this.f128g;
        boolean z7 = false;
        C1443i c1443i = this.f123b;
        if (c1443i == null || !c1443i.isEmpty()) {
            Iterator it = c1443i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((AbstractC0078r) it.next()).isEnabled()) {
                    z7 = true;
                    break;
                }
            }
        }
        this.f128g = z7;
        if (z7 == z6 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m137c(z7);
    }
}
