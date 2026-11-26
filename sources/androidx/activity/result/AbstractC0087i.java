package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.EnumC0320n;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import p016c.AbstractC0547b;
import p022c6.AbstractC0567d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.result.i */
/* loaded from: classes.dex */
public abstract class AbstractC0087i {

    /* renamed from: a */
    public final HashMap f169a = new HashMap();

    /* renamed from: b */
    public final HashMap f170b = new HashMap();

    /* renamed from: c */
    public final HashMap f171c = new HashMap();

    /* renamed from: d */
    public ArrayList f172d = new ArrayList();

    /* renamed from: e */
    public final transient HashMap f173e = new HashMap();

    /* renamed from: f */
    public final HashMap f174f = new HashMap();

    /* renamed from: g */
    public final Bundle f175g = new Bundle();

    /* renamed from: a */
    public final boolean m172a(int i7, int i8, Intent intent) {
        InterfaceC0081c interfaceC0081c;
        String str = (String) this.f169a.get(Integer.valueOf(i7));
        if (str == null) {
            return false;
        }
        C0085g c0085g = (C0085g) this.f173e.get(str);
        if (c0085g == null || (interfaceC0081c = c0085g.f165a) == null || !this.f172d.contains(str)) {
            this.f174f.remove(str);
            this.f175g.putParcelable(str, new C0080b(intent, i8));
            return true;
        }
        interfaceC0081c.mo170a(c0085g.f166b.mo906c(intent, i8));
        this.f172d.remove(str);
        return true;
    }

    /* renamed from: b */
    public abstract void mo158b(int i7, AbstractC0547b abstractC0547b, Object obj);

    /* renamed from: c */
    public final C0083e m173c(final String str, ComponentActivity componentActivity, final AbstractC0547b abstractC0547b, final InterfaceC0081c interfaceC0081c) {
        AbstractC0322o lifecycle = componentActivity.getLifecycle();
        C0335v c0335v = (C0335v) lifecycle;
        if (c0335v.f1794c.compareTo(EnumC0320n.f1774f) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + componentActivity + " is attempting to register while current state is " + c0335v.f1794c + ". LifecycleOwners must call register before they are STARTED.");
        }
        m175e(str);
        HashMap map = this.f171c;
        C0086h c0086h = (C0086h) map.get(str);
        if (c0086h == null) {
            c0086h = new C0086h(lifecycle);
        }
        InterfaceC0328r interfaceC0328r = new InterfaceC0328r() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                boolean zEquals = EnumC0318m.ON_START.equals(enumC0318m);
                String str2 = str;
                AbstractC0087i abstractC0087i = this.f158f;
                if (!zEquals) {
                    if (EnumC0318m.ON_STOP.equals(enumC0318m)) {
                        abstractC0087i.f173e.remove(str2);
                        return;
                    } else {
                        if (EnumC0318m.ON_DESTROY.equals(enumC0318m)) {
                            abstractC0087i.m176f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = abstractC0087i.f173e;
                Bundle bundle = abstractC0087i.f175g;
                HashMap map3 = abstractC0087i.f174f;
                AbstractC0547b abstractC0547b2 = abstractC0547b;
                InterfaceC0081c interfaceC0081c2 = interfaceC0081c;
                map2.put(str2, new C0085g(abstractC0547b2, interfaceC0081c2));
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    interfaceC0081c2.mo170a(obj);
                }
                C0080b c0080b = (C0080b) bundle.getParcelable(str2);
                if (c0080b != null) {
                    bundle.remove(str2);
                    interfaceC0081c2.mo170a(abstractC0547b2.mo906c(c0080b.f161d, c0080b.f160c));
                }
            }
        };
        c0086h.f167a.mo1038a(interfaceC0328r);
        c0086h.f168b.add(interfaceC0328r);
        map.put(str, c0086h);
        return new C0083e();
    }

    /* renamed from: d */
    public final C0084f m174d(String str, AbstractC0547b abstractC0547b, InterfaceC0081c interfaceC0081c) {
        m175e(str);
        this.f173e.put(str, new C0085g(abstractC0547b, interfaceC0081c));
        HashMap map = this.f174f;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            interfaceC0081c.mo170a(obj);
        }
        Bundle bundle = this.f175g;
        C0080b c0080b = (C0080b) bundle.getParcelable(str);
        if (c0080b != null) {
            bundle.remove(str);
            interfaceC0081c.mo170a(abstractC0547b.mo906c(c0080b.f161d, c0080b.f160c));
        }
        return new C0084f(this, str, abstractC0547b);
    }

    /* renamed from: e */
    public final void m175e(String str) {
        HashMap map = this.f170b;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iM1796e = AbstractC0567d.f3049c.m1796e(2147418112);
        while (true) {
            int i7 = iM1796e + 65536;
            Integer numValueOf = Integer.valueOf(i7);
            HashMap map2 = this.f169a;
            if (!map2.containsKey(numValueOf)) {
                map2.put(Integer.valueOf(i7), str);
                map.put(str, Integer.valueOf(i7));
                return;
            }
            iM1796e = AbstractC0567d.f3049c.m1796e(2147418112);
        }
    }

    /* renamed from: f */
    public final void m176f(String str) {
        Integer num;
        if (!this.f172d.contains(str) && (num = (Integer) this.f170b.remove(str)) != null) {
            this.f169a.remove(num);
        }
        this.f173e.remove(str);
        HashMap map = this.f174f;
        if (map.containsKey(str)) {
            Objects.toString(map.get(str));
            map.remove(str);
        }
        Bundle bundle = this.f175g;
        if (bundle.containsKey(str)) {
            Objects.toString(bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap map2 = this.f171c;
        C0086h c0086h = (C0086h) map2.get(str);
        if (c0086h != null) {
            ArrayList arrayList = c0086h.f168b;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                c0086h.f167a.mo1039b((InterfaceC0328r) obj);
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
