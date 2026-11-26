package androidx.lifecycle;

import android.os.Looper;
import android.view.View;
import androidx.fragment.app.AbstractC0258f0;
import androidx.fragment.app.C0253d;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m;
import java.util.Map;
import java.util.Objects;
import p095m.C1419a;
import p103n.C1483c;
import p103n.C1484d;
import p103n.C1486f;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.z */
/* loaded from: classes.dex */
public class C0339z {

    /* renamed from: j */
    public static final Object f1806j = new Object();

    /* renamed from: a */
    public final Object f1807a = new Object();

    /* renamed from: b */
    public final C1486f f1808b = new C1486f();

    /* renamed from: c */
    public int f1809c = 0;

    /* renamed from: d */
    public boolean f1810d;

    /* renamed from: e */
    public volatile Object f1811e;

    /* renamed from: f */
    public volatile Object f1812f;

    /* renamed from: g */
    public int f1813g;

    /* renamed from: h */
    public boolean f1814h;

    /* renamed from: i */
    public boolean f1815i;

    public C0339z() {
        Object obj = f1806j;
        this.f1812f = obj;
        this.f1811e = obj;
        this.f1813g = -1;
    }

    /* renamed from: a */
    public static void m1052a(String str) {
        ((C1419a) C1419a.m3404k0().f6698a).getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC2233g0.m4895b("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: b */
    public final void m1053b(AbstractC0338y abstractC0338y) {
        if (abstractC0338y.f1803d) {
            if (!abstractC0338y.mo1016g()) {
                abstractC0338y.m1051a(false);
                return;
            }
            int i7 = abstractC0338y.f1804e;
            int i8 = this.f1813g;
            if (i7 >= i8) {
                return;
            }
            abstractC0338y.f1804e = i8;
            C0253d c0253d = abstractC0338y.f1802c;
            Object obj = this.f1811e;
            c0253d.getClass();
            InterfaceC0332t interfaceC0332t = (InterfaceC0332t) obj;
            DialogInterfaceOnCancelListenerC0271m dialogInterfaceOnCancelListenerC0271m = (DialogInterfaceOnCancelListenerC0271m) c0253d.f1521d;
            if (interfaceC0332t == null || !dialogInterfaceOnCancelListenerC0271m.f1608Y) {
                return;
            }
            View viewM1002v = dialogInterfaceOnCancelListenerC0271m.m1002v();
            if (viewM1002v.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (dialogInterfaceOnCancelListenerC0271m.f1612c0 != null) {
                if (AbstractC0258f0.m910z(3)) {
                    Objects.toString(dialogInterfaceOnCancelListenerC0271m.f1612c0);
                }
                dialogInterfaceOnCancelListenerC0271m.f1612c0.setContentView(viewM1002v);
            }
        }
    }

    /* renamed from: c */
    public final void m1054c(AbstractC0338y abstractC0338y) {
        if (this.f1814h) {
            this.f1815i = true;
            return;
        }
        this.f1814h = true;
        do {
            this.f1815i = false;
            if (abstractC0338y != null) {
                m1053b(abstractC0338y);
                abstractC0338y = null;
            } else {
                C1486f c1486f = this.f1808b;
                c1486f.getClass();
                C1484d c1484d = new C1484d(c1486f);
                c1486f.f6786e.put(c1484d, Boolean.FALSE);
                while (c1484d.hasNext()) {
                    m1053b((AbstractC0338y) ((Map.Entry) c1484d.next()).getValue());
                    if (this.f1815i) {
                        break;
                    }
                }
            }
        } while (this.f1815i);
        this.f1814h = false;
    }

    /* renamed from: d */
    public final void m1055d(C0253d c0253d) {
        Object obj;
        m1052a("observeForever");
        C0337x c0337x = new C0337x(this, c0253d);
        C1486f c1486f = this.f1808b;
        C1483c c1483cMo3579a = c1486f.mo3579a(c0253d);
        if (c1483cMo3579a != null) {
            obj = c1483cMo3579a.f6778d;
        } else {
            C1483c c1483c = new C1483c(c0253d, c0337x);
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
        AbstractC0338y abstractC0338y = (AbstractC0338y) obj;
        if (abstractC0338y instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC0338y != null) {
            return;
        }
        c0337x.m1051a(true);
    }

    /* renamed from: e */
    public final void m1056e(Object obj) {
        m1052a("setValue");
        this.f1813g++;
        this.f1811e = obj;
        m1054c(null);
    }
}
