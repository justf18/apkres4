package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import p076j3.C1125c;
import p107n3.C1501d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.l0 */
/* loaded from: classes.dex */
public final class C0317l0 implements InterfaceC0327q0 {

    /* renamed from: c */
    public final Application f1764c;

    /* renamed from: d */
    public final C0325p0 f1765d;

    /* renamed from: e */
    public final Bundle f1766e;

    /* renamed from: f */
    public final AbstractC0322o f1767f;

    /* renamed from: g */
    public final C1501d f1768g;

    public C0317l0(Application application, ComponentActivity componentActivity, Bundle bundle) {
        C0325p0 c0325p0;
        this.f1768g = componentActivity.getSavedStateRegistry();
        this.f1767f = componentActivity.getLifecycle();
        this.f1766e = bundle;
        this.f1764c = application;
        if (application != null) {
            if (C0325p0.f1783g == null) {
                C0325p0.f1783g = new C0325p0(application);
            }
            c0325p0 = C0325p0.f1783g;
            AbstractC2326h.m5096b(c0325p0);
        } else {
            c0325p0 = new C0325p0(null);
        }
        this.f1765d = c0325p0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC0321n0 m1032a(Class cls, String str) throws NoSuchMethodException, IOException, SecurityException {
        Object obj;
        Application application;
        AbstractC0322o abstractC0322o = this.f1767f;
        if (abstractC0322o == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0294a.class.isAssignableFrom(cls);
        Constructor constructorM1035a = (!zIsAssignableFrom || this.f1764c == null) ? AbstractC0319m0.m1035a(cls, AbstractC0319m0.f1770b) : AbstractC0319m0.m1035a(cls, AbstractC0319m0.f1769a);
        if (constructorM1035a == null) {
            if (this.f1764c != null) {
                return this.f1765d.mo1033b(cls);
            }
            if (C0323o0.f1782e == null) {
                C0323o0.f1782e = new C0323o0();
            }
            C0323o0 c0323o0 = C0323o0.f1782e;
            AbstractC2326h.m5096b(c0323o0);
            return c0323o0.mo1033b(cls);
        }
        C1501d c1501d = this.f1768g;
        AbstractC2326h.m5096b(c1501d);
        Bundle bundle = this.f1766e;
        Bundle bundleM3595a = c1501d.m3595a(str);
        Class[] clsArr = C0309h0.f1749f;
        C0309h0 c0309h0M1028b = AbstractC0311i0.m1028b(bundleM3595a, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, c0309h0M1028b);
        savedStateHandleController.m1017a(abstractC0322o, c1501d);
        EnumC0320n enumC0320n = ((C0335v) abstractC0322o).f1794c;
        if (enumC0320n == EnumC0320n.f1772d || enumC0320n.compareTo(EnumC0320n.f1774f) >= 0) {
            c1501d.m3598d();
        } else {
            abstractC0322o.mo1038a(new LegacySavedStateHandleController$tryToAddRecreator$1(abstractC0322o, c1501d));
        }
        AbstractC0321n0 abstractC0321n0M1036b = (!zIsAssignableFrom || (application = this.f1764c) == null) ? AbstractC0319m0.m1036b(cls, constructorM1035a, c0309h0M1028b) : AbstractC0319m0.m1036b(cls, constructorM1035a, application, c0309h0M1028b);
        synchronized (abstractC0321n0M1036b.f1777a) {
            try {
                obj = abstractC0321n0M1036b.f1777a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    abstractC0321n0M1036b.f1777a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != 0) {
            savedStateHandleController = obj;
        }
        if (abstractC0321n0M1036b.f1779c) {
            AbstractC0321n0.m1037a(savedStateHandleController);
        }
        return abstractC0321n0M1036b;
    }

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: b */
    public final AbstractC0321n0 mo1033b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return m1032a(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.InterfaceC0327q0
    /* renamed from: e */
    public final AbstractC0321n0 mo78e(Class cls, C1125c c1125c) {
        C0323o0 c0323o0 = C0323o0.f1781d;
        LinkedHashMap linkedHashMap = c1125c.f5875a;
        String str = (String) linkedHashMap.get(c0323o0);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(AbstractC0311i0.f1755a) == null || linkedHashMap.get(AbstractC0311i0.f1756b) == null) {
            if (this.f1767f != null) {
                return m1032a(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C0323o0.f1780c);
        boolean zIsAssignableFrom = AbstractC0294a.class.isAssignableFrom(cls);
        Constructor constructorM1035a = (!zIsAssignableFrom || application == null) ? AbstractC0319m0.m1035a(cls, AbstractC0319m0.f1770b) : AbstractC0319m0.m1035a(cls, AbstractC0319m0.f1769a);
        return constructorM1035a == null ? this.f1765d.mo78e(cls, c1125c) : (!zIsAssignableFrom || application == null) ? AbstractC0319m0.m1036b(cls, constructorM1035a, AbstractC0311i0.m1029c(c1125c)) : AbstractC0319m0.m1036b(cls, constructorM1035a, application, AbstractC0311i0.m1029c(c1125c));
    }
}
