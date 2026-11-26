package p114o3;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.fragment.app.C0277p;
import com.sekolah.cbt.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o3.a */
/* loaded from: classes.dex */
public final class C1545a {

    /* renamed from: d */
    public static volatile C1545a f6930d;

    /* renamed from: e */
    public static final Object f6931e = new Object();

    /* renamed from: c */
    public final Context f6934c;

    /* renamed from: b */
    public final HashSet f6933b = new HashSet();

    /* renamed from: a */
    public final HashMap f6932a = new HashMap();

    public C1545a(Context context) {
        this.f6934c = context.getApplicationContext();
    }

    /* renamed from: c */
    public static C1545a m3673c(Context context) {
        if (f6930d == null) {
            synchronized (f6931e) {
                try {
                    if (f6930d == null) {
                        f6930d = new C1545a(context);
                    }
                } finally {
                }
            }
        }
        return f6930d;
    }

    /* renamed from: a */
    public final void m3674a(Bundle bundle) throws ClassNotFoundException {
        HashSet hashSet;
        String string = this.f6934c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f6933b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC1546b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m3675b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e7) {
                throw new C0277p(e7);
            }
        }
    }

    /* renamed from: b */
    public final Object m3675b(Class cls, HashSet hashSet) {
        Object objMo798b;
        HashMap map = this.f6932a;
        if (AbstractC1593j.m3758P()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo798b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC1546b interfaceC1546b = (InterfaceC1546b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo797a = interfaceC1546b.mo797a();
                if (!listMo797a.isEmpty()) {
                    for (Class cls2 : listMo797a) {
                        if (!map.containsKey(cls2)) {
                            m3675b(cls2, hashSet);
                        }
                    }
                }
                objMo798b = interfaceC1546b.mo798b(this.f6934c);
                hashSet.remove(cls);
                map.put(cls, objMo798b);
            } catch (Throwable th2) {
                throw new C0277p(th2);
            }
        }
        Trace.endSection();
        return objMo798b;
    }
}
