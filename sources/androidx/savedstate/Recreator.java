package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.AbstractC0321n0;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0331s0;
import androidx.lifecycle.InterfaceC0332t;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p107n3.C1501d;
import p107n3.InterfaceC1499b;
import p107n3.InterfaceC1503f;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Recreator implements InterfaceC0328r {

    /* renamed from: c */
    public final InterfaceC1503f f2220c;

    public Recreator(InterfaceC1503f interfaceC1503f) {
        this.f2220c = interfaceC1503f;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (enumC0318m != EnumC0318m.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        interfaceC0332t.getLifecycle().mo1039b(this);
        InterfaceC1503f interfaceC1503f = this.f2220c;
        Bundle bundleM3595a = interfaceC1503f.getSavedStateRegistry().m3595a("androidx.savedstate.Restarter");
        if (bundleM3595a == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM3595a.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        int size = stringArrayList.size();
        int i7 = 0;
        while (i7 < size) {
            String str = stringArrayList.get(i7);
            i7++;
            String str2 = str;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(InterfaceC1499b.class);
                AbstractC2326h.m5098d("{\n                Class.…class.java)\n            }", clsAsSubclass);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        AbstractC2326h.m5098d("{\n                constr…wInstance()\n            }", objNewInstance);
                        if (!(interfaceC1503f instanceof InterfaceC0331s0)) {
                            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                        }
                        C0329r0 viewModelStore = ((InterfaceC0331s0) interfaceC1503f).getViewModelStore();
                        C1501d savedStateRegistry = interfaceC1503f.getSavedStateRegistry();
                        viewModelStore.getClass();
                        LinkedHashMap linkedHashMap = viewModelStore.f1786a;
                        Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                        while (it.hasNext()) {
                            String str3 = (String) it.next();
                            AbstractC2326h.m5099e("key", str3);
                            AbstractC0321n0 abstractC0321n0 = (AbstractC0321n0) linkedHashMap.get(str3);
                            AbstractC2326h.m5096b(abstractC0321n0);
                            AbstractC0311i0.m1027a(abstractC0321n0, savedStateRegistry, interfaceC1503f.getLifecycle());
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            savedStateRegistry.m3598d();
                        }
                    } catch (Exception e7) {
                        throw new RuntimeException("Failed to instantiate " + str2, e7);
                    }
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e8);
                }
            } catch (ClassNotFoundException e9) {
                throw new RuntimeException(AbstractC2233g0.m4895b("Class ", str2, " wasn't found"), e9);
            }
        }
    }
}
