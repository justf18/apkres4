package androidx.compose.p008ui.platform;

import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.p008ui.viewinterop.AndroidViewHolder;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p011b1.C0453s;
import p042f1.C0806f;
import p042f1.C0810j;
import p042f1.C0813m;
import p042f1.C0816p;
import p065i0.InterfaceC0993n;
import p093l5.InterfaceC1378a;
import p112o0.C1536d;
import p187z.C2251m0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC0148j0 implements InterfaceC0142h2 {

    /* renamed from: a */
    public static final C1536d f809a = new C1536d(0.0f, 0.0f, 10.0f, 10.0f);

    /* renamed from: b */
    public static final Class[] f810b = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* renamed from: a */
    public static final boolean m452a(C0810j c0810j) {
        Object obj = c0810j.m2429h().f5080c.get(C0813m.f5112i);
        if (obj == null) {
            obj = null;
        }
        return obj == null;
    }

    /* renamed from: b */
    public static final boolean m453b(Object obj) {
        if (obj instanceof InterfaceC0993n) {
            InterfaceC0993n interfaceC0993n = (InterfaceC0993n) obj;
            if (interfaceC0993n.mo2783a() == C2251m0.f9239e || interfaceC0993n.mo2783a() == C2251m0.f9241g || interfaceC0993n.mo2783a() == C2251m0.f9240f) {
                Object value = interfaceC0993n.getValue();
                if (value == null) {
                    return true;
                }
                return m453b(value);
            }
        } else {
            if ((obj instanceof InterfaceC1378a) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i7 = 0; i7 < 7; i7++) {
                if (f810b[i7].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static final float m454c(float[] fArr, int i7, float[] fArr2, int i8) {
        int i9 = i7 * 4;
        return (fArr[i9 + 3] * fArr2[12 + i8]) + (fArr[i9 + 2] * fArr2[8 + i8]) + (fArr[i9 + 1] * fArr2[4 + i8]) + (fArr[i9] * fArr2[i8]);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd A[EDGE_INSN: B:41:0x00cd->B:44:0x00e3 BREAK  A[LOOP:1: B:38:0x00c2->B:42:0x00d0]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m455d(android.graphics.Region r18, p042f1.C0810j r19, java.util.LinkedHashMap r20, p042f1.C0810j r21, android.graphics.Region r22) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.AbstractC0148j0.m455d(android.graphics.Region, f1.j, java.util.LinkedHashMap, f1.j, android.graphics.Region):void");
    }

    /* renamed from: e */
    public static final boolean m456e(float[] fArr, float[] fArr2) {
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[2];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = fArr[6];
        float f14 = fArr[7];
        float f15 = fArr[8];
        float f16 = fArr[9];
        float f17 = fArr[10];
        float f18 = fArr[11];
        float f19 = fArr[12];
        float f20 = fArr[13];
        float f21 = fArr[14];
        float f22 = fArr[15];
        float f23 = (f7 * f12) - (f8 * f11);
        float f24 = (f7 * f13) - (f9 * f11);
        float f25 = (f7 * f14) - (f10 * f11);
        float f26 = (f8 * f13) - (f9 * f12);
        float f27 = (f8 * f14) - (f10 * f12);
        float f28 = (f9 * f14) - (f10 * f13);
        float f29 = (f15 * f20) - (f16 * f19);
        float f30 = (f15 * f21) - (f17 * f19);
        float f31 = (f15 * f22) - (f18 * f19);
        float f32 = (f16 * f21) - (f17 * f20);
        float f33 = (f16 * f22) - (f18 * f20);
        float f34 = (f17 * f22) - (f18 * f21);
        float f35 = (f28 * f29) + (((f26 * f31) + ((f25 * f32) + ((f23 * f34) - (f24 * f33)))) - (f27 * f30));
        if (f35 == 0.0f) {
            return false;
        }
        float f36 = 1.0f / f35;
        fArr2[0] = ((f14 * f32) + ((f12 * f34) - (f13 * f33))) * f36;
        fArr2[1] = (((f9 * f33) + ((-f8) * f34)) - (f10 * f32)) * f36;
        fArr2[2] = ((f22 * f26) + ((f20 * f28) - (f21 * f27))) * f36;
        fArr2[3] = (((f17 * f27) + ((-f16) * f28)) - (f18 * f26)) * f36;
        float f37 = -f11;
        fArr2[4] = (((f13 * f31) + (f37 * f34)) - (f14 * f30)) * f36;
        fArr2[5] = ((f10 * f30) + ((f34 * f7) - (f9 * f31))) * f36;
        float f38 = -f19;
        fArr2[6] = (((f21 * f25) + (f38 * f28)) - (f22 * f24)) * f36;
        fArr2[7] = ((f18 * f24) + ((f28 * f15) - (f17 * f25))) * f36;
        fArr2[8] = ((f14 * f29) + ((f11 * f33) - (f12 * f31))) * f36;
        fArr2[9] = (((f31 * f8) + ((-f7) * f33)) - (f10 * f29)) * f36;
        fArr2[10] = ((f22 * f23) + ((f19 * f27) - (f20 * f25))) * f36;
        fArr2[11] = (((f25 * f16) + ((-f15) * f27)) - (f18 * f23)) * f36;
        fArr2[12] = (((f12 * f30) + (f37 * f32)) - (f13 * f29)) * f36;
        fArr2[13] = ((f9 * f29) + ((f7 * f32) - (f8 * f30))) * f36;
        fArr2[14] = (((f20 * f24) + (f38 * f26)) - (f21 * f23)) * f36;
        fArr2[15] = ((f17 * f23) + ((f15 * f26) - (f16 * f24))) * f36;
        return true;
    }

    /* renamed from: f */
    public static final boolean m457f(C0453s c0453s, C0453s c0453s2) {
        C0453s c0453sM1566m = c0453s2.m1566m();
        if (c0453sM1566m == null) {
            return false;
        }
        return c0453sM1566m.equals(c0453s) || m457f(c0453s, c0453sM1566m);
    }

    /* renamed from: g */
    public static final boolean m458g(C0810j c0810j) {
        C0806f c0806f = c0810j.f5088d;
        if (c0806f.f5081d) {
            return true;
        }
        Set setKeySet = c0806f.f5080c.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((C0816p) it.next()).f5134c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static final void m459h(float[] fArr, float[] fArr2) {
        float fM454c = m454c(fArr2, 0, fArr, 0);
        float fM454c2 = m454c(fArr2, 0, fArr, 1);
        float fM454c3 = m454c(fArr2, 0, fArr, 2);
        float fM454c4 = m454c(fArr2, 0, fArr, 3);
        float fM454c5 = m454c(fArr2, 1, fArr, 0);
        float fM454c6 = m454c(fArr2, 1, fArr, 1);
        float fM454c7 = m454c(fArr2, 1, fArr, 2);
        float fM454c8 = m454c(fArr2, 1, fArr, 3);
        float fM454c9 = m454c(fArr2, 2, fArr, 0);
        float fM454c10 = m454c(fArr2, 2, fArr, 1);
        float fM454c11 = m454c(fArr2, 2, fArr, 2);
        float fM454c12 = m454c(fArr2, 2, fArr, 3);
        float fM454c13 = m454c(fArr2, 3, fArr, 0);
        float fM454c14 = m454c(fArr2, 3, fArr, 1);
        float fM454c15 = m454c(fArr2, 3, fArr, 2);
        float fM454c16 = m454c(fArr2, 3, fArr, 3);
        fArr[0] = fM454c;
        fArr[1] = fM454c2;
        fArr[2] = fM454c3;
        fArr[3] = fM454c4;
        fArr[4] = fM454c5;
        fArr[5] = fM454c6;
        fArr[6] = fM454c7;
        fArr[7] = fM454c8;
        fArr[8] = fM454c9;
        fArr[9] = fM454c10;
        fArr[10] = fM454c11;
        fArr[11] = fM454c12;
        fArr[12] = fM454c13;
        fArr[13] = fM454c14;
        fArr[14] = fM454c15;
        fArr[15] = fM454c16;
    }

    /* renamed from: i */
    public static final AndroidViewHolder m460i(AndroidViewsHandler androidViewsHandler, int i7) {
        Object next;
        Iterator<T> it = androidViewsHandler.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C0453s) ((Map.Entry) next).getKey()).f2478d == i7) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    /* renamed from: j */
    public static final String m461j(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* renamed from: k */
    public static void m462k(View view) {
        try {
            if (!ViewLayer.f688u) {
                ViewLayer.f688u = true;
                if (Build.VERSION.SDK_INT < 28) {
                    ViewLayer.f686s = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    ViewLayer.f687t = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    ViewLayer.f686s = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    ViewLayer.f687t = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = ViewLayer.f686s;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = ViewLayer.f687t;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = ViewLayer.f687t;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = ViewLayer.f686s;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            ViewLayer.f689v = true;
        }
    }
}
