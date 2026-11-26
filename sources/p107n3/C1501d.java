package p107n3;

import android.os.Bundle;
import androidx.lifecycle.C0312j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import p040f.C0775i;
import p103n.C1482b;
import p103n.C1483c;
import p103n.C1486f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n3.d */
/* loaded from: classes.dex */
public final class C1501d {

    /* renamed from: b */
    public boolean f6820b;

    /* renamed from: c */
    public Bundle f6821c;

    /* renamed from: d */
    public boolean f6822d;

    /* renamed from: e */
    public C0775i f6823e;

    /* renamed from: a */
    public final C1486f f6819a = new C1486f();

    /* renamed from: f */
    public boolean f6824f = true;

    /* renamed from: a */
    public final Bundle m3595a(String str) {
        AbstractC2326h.m5099e("key", str);
        if (!this.f6822d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f6821c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f6821c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f6821c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f6821c = null;
        return bundle2;
    }

    /* renamed from: b */
    public final InterfaceC1500c m3596b() {
        String str;
        InterfaceC1500c interfaceC1500c;
        Iterator it = this.f6819a.iterator();
        do {
            C1482b c1482b = (C1482b) it;
            if (!c1482b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c1482b.next();
            AbstractC2326h.m5098d("components", entry);
            str = (String) entry.getKey();
            interfaceC1500c = (InterfaceC1500c) entry.getValue();
        } while (!AbstractC2326h.m5095a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC1500c;
    }

    /* renamed from: c */
    public final void m3597c(String str, InterfaceC1500c interfaceC1500c) {
        Object obj;
        AbstractC2326h.m5099e("provider", interfaceC1500c);
        C1486f c1486f = this.f6819a;
        C1483c c1483cMo3579a = c1486f.mo3579a(str);
        if (c1483cMo3579a != null) {
            obj = c1483cMo3579a.f6778d;
        } else {
            C1483c c1483c = new C1483c(str, interfaceC1500c);
            c1486f.f6787f++;
            C1483c c1483c2 = c1486f.f6785d;
            if (c1483c2 == null) {
                c1486f.f6784c = c1483c;
                c1486f.f6785d = c1483c;
            } else {
                c1483c2.f6779e = c1483c;
                c1483c.f6780f = c1483c2;
                c1486f.f6785d = c1483c;
            }
            obj = null;
        }
        if (((InterfaceC1500c) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* renamed from: d */
    public final void m3598d() throws NoSuchMethodException, SecurityException {
        if (!this.f6824f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C0775i c0775i = this.f6823e;
        if (c0775i == null) {
            c0775i = new C0775i(this);
        }
        this.f6823e = c0775i;
        try {
            C0312j.class.getDeclaredConstructor(null);
            C0775i c0775i2 = this.f6823e;
            if (c0775i2 != null) {
                ((LinkedHashSet) c0775i2.f4904b).add(C0312j.class.getName());
            }
        } catch (NoSuchMethodException e7) {
            throw new IllegalArgumentException("Class " + C0312j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
        }
    }
}
