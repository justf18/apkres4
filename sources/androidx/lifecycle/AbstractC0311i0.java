package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p001a0.C0001a;
import p076j3.C1123a;
import p076j3.C1125c;
import p076j3.C1126d;
import p107n3.C1501d;
import p107n3.InterfaceC1500c;
import p107n3.InterfaceC1503f;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2332n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC0311i0 {

    /* renamed from: a */
    public static final C0323o0 f1755a = new C0323o0();

    /* renamed from: b */
    public static final C0323o0 f1756b = new C0323o0();

    /* renamed from: c */
    public static final C0323o0 f1757c = new C0323o0();

    /* renamed from: a */
    public static final void m1027a(AbstractC0321n0 abstractC0321n0, C1501d c1501d, AbstractC0322o abstractC0322o) {
        Object obj;
        AbstractC2326h.m5099e("registry", c1501d);
        AbstractC2326h.m5099e("lifecycle", abstractC0322o);
        HashMap map = abstractC0321n0.f1777a;
        if (map == null) {
            obj = null;
        } else {
            synchronized (map) {
                obj = abstractC0321n0.f1777a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
        if (savedStateHandleController == null || savedStateHandleController.f1729e) {
            return;
        }
        savedStateHandleController.m1017a(abstractC0322o, c1501d);
        EnumC0320n enumC0320n = ((C0335v) abstractC0322o).f1794c;
        if (enumC0320n == EnumC0320n.f1772d || enumC0320n.compareTo(EnumC0320n.f1774f) >= 0) {
            c1501d.m3598d();
        } else {
            abstractC0322o.mo1038a(new LegacySavedStateHandleController$tryToAddRecreator$1(abstractC0322o, c1501d));
        }
    }

    /* renamed from: b */
    public static C0309h0 m1028b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new C0309h0();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                AbstractC2326h.m5098d("key", str);
                map.put(str, bundle2.get(str));
            }
            return new C0309h0(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = parcelableArrayList.get(i7);
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlin.String", obj);
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i7));
        }
        return new C0309h0(linkedHashMap);
    }

    /* renamed from: c */
    public static final C0309h0 m1029c(C1125c c1125c) {
        LinkedHashMap linkedHashMap = c1125c.f5875a;
        InterfaceC1503f interfaceC1503f = (InterfaceC1503f) linkedHashMap.get(f1755a);
        if (interfaceC1503f == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC0331s0 interfaceC0331s0 = (InterfaceC0331s0) linkedHashMap.get(f1756b);
        if (interfaceC0331s0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f1757c);
        String str = (String) linkedHashMap.get(C0323o0.f1781d);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC1500c interfaceC1500cM3596b = interfaceC1503f.getSavedStateRegistry().m3596b();
        C0313j0 c0313j0 = interfaceC1500cM3596b instanceof C0313j0 ? (C0313j0) interfaceC1500cM3596b : null;
        if (c0313j0 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = m1030d(interfaceC0331s0).f1762d;
        C0309h0 c0309h0 = (C0309h0) linkedHashMap2.get(str);
        if (c0309h0 != null) {
            return c0309h0;
        }
        Class[] clsArr = C0309h0.f1749f;
        if (!c0313j0.f1759b) {
            c0313j0.f1760c = c0313j0.f1758a.m3595a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            c0313j0.f1759b = true;
        }
        Bundle bundle2 = c0313j0.f1760c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c0313j0.f1760c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c0313j0.f1760c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c0313j0.f1760c = null;
        }
        C0309h0 c0309h0M1028b = m1028b(bundle3, bundle);
        linkedHashMap2.put(str, c0309h0M1028b);
        return c0309h0M1028b;
    }

    /* renamed from: d */
    public static final C0315k0 m1030d(InterfaceC0331s0 interfaceC0331s0) {
        ArrayList arrayList = new ArrayList();
        Class clsMo5093a = AbstractC2332n.m5105a(C0315k0.class).mo5093a();
        AbstractC2326h.m5097c("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", clsMo5093a);
        arrayList.add(new C1126d(clsMo5093a));
        C1126d[] c1126dArr = (C1126d[]) arrayList.toArray(new C1126d[0]);
        return (C0315k0) new C0241u(interfaceC0331s0.getViewModelStore(), new C0001a((C1126d[]) Arrays.copyOf(c1126dArr, c1126dArr.length)), interfaceC0331s0 instanceof InterfaceC0310i ? ((InterfaceC0310i) interfaceC0331s0).getDefaultViewModelCreationExtras() : C1123a.f5874b).m883u(C0315k0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* renamed from: e */
    public static final void m1031e(View view, InterfaceC0332t interfaceC0332t) {
        AbstractC2326h.m5099e("<this>", view);
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC0332t);
    }
}
