package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.r0 */
/* loaded from: classes.dex */
public final class C0329r0 {

    /* renamed from: a */
    public final LinkedHashMap f1786a = new LinkedHashMap();

    /* renamed from: a */
    public final void m1041a() {
        for (AbstractC0321n0 abstractC0321n0 : this.f1786a.values()) {
            abstractC0321n0.f1779c = true;
            HashMap map = abstractC0321n0.f1777a;
            if (map != null) {
                synchronized (map) {
                    try {
                        Iterator it = abstractC0321n0.f1777a.values().iterator();
                        while (it.hasNext()) {
                            AbstractC0321n0.m1037a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = abstractC0321n0.f1778b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = abstractC0321n0.f1778b.iterator();
                        while (it2.hasNext()) {
                            AbstractC0321n0.m1037a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
            }
            abstractC0321n0.mo959b();
        }
        this.f1786a.clear();
    }
}
