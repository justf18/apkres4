package p040f;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;
import p072j.AbstractC1085b;
import p072j.InterfaceC1084a;
import p122p2.C1607j;
import p126q.C1655b;
import p126q.C1660g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.o */
/* loaded from: classes.dex */
public abstract class AbstractC0787o {

    /* renamed from: c */
    public static final ExecutorC0768e0 f4955c = new ExecutorC0768e0(new ExecutorC0770f0());

    /* renamed from: d */
    public static final int f4956d = -100;

    /* renamed from: e */
    public static C1607j f4957e = null;

    /* renamed from: f */
    public static C1607j f4958f = null;

    /* renamed from: g */
    public static Boolean f4959g = null;

    /* renamed from: h */
    public static boolean f4960h = false;

    /* renamed from: i */
    public static final C1660g f4961i = new C1660g(0);

    /* renamed from: j */
    public static final Object f4962j = new Object();

    /* renamed from: k */
    public static final Object f4963k = new Object();

    /* renamed from: b */
    public static boolean m2376b(Context context) {
        if (f4959g == null) {
            try {
                int i7 = AppLocalesMetadataHolderService.f197c;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), AbstractC0766d0.m2338a() | 128).metaData;
                if (bundle != null) {
                    f4959g = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f4959g = Boolean.FALSE;
            }
        }
        return f4959g.booleanValue();
    }

    /* renamed from: e */
    public static void m2377e(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z) {
        synchronized (f4962j) {
            try {
                C1660g c1660g = f4961i;
                c1660g.getClass();
                C1655b c1655b = new C1655b(c1660g);
                while (c1655b.hasNext()) {
                    AbstractC0787o abstractC0787o = (AbstractC0787o) ((WeakReference) c1655b.next()).get();
                    if (abstractC0787o == layoutInflaterFactory2C0798z || abstractC0787o == null) {
                        c1655b.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public abstract void mo2378a();

    /* renamed from: c */
    public abstract void mo2379c();

    /* renamed from: d */
    public abstract void mo2380d();

    /* renamed from: f */
    public abstract boolean mo2381f(int i7);

    /* renamed from: g */
    public abstract void mo2382g(int i7);

    /* renamed from: h */
    public abstract void mo2383h(View view);

    /* renamed from: i */
    public abstract void mo2384i(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: j */
    public abstract void mo2385j(CharSequence charSequence);

    /* renamed from: l */
    public abstract AbstractC1085b mo2386l(InterfaceC1084a interfaceC1084a);
}
