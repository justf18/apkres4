package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.activity.C0066f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p093l5.C1381d;
import p094l6.C1395d0;
import p094l6.InterfaceC1408p;
import p101m5.AbstractC1457w;
import p101m5.C1455u;
import p102m6.AbstractC1460c;
import p107n3.InterfaceC1500c;
import p122p2.AbstractC1600c;
import p122p2.AbstractC1601d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.h0 */
/* loaded from: classes.dex */
public final class C0309h0 {

    /* renamed from: f */
    public static final Class[] f1749f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    public final LinkedHashMap f1750a;

    /* renamed from: b */
    public final LinkedHashMap f1751b;

    /* renamed from: c */
    public final LinkedHashMap f1752c;

    /* renamed from: d */
    public final LinkedHashMap f1753d;

    /* renamed from: e */
    public final InterfaceC1500c f1754e;

    public C0309h0(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f1750a = linkedHashMap;
        this.f1751b = new LinkedHashMap();
        this.f1752c = new LinkedHashMap();
        this.f1753d = new LinkedHashMap();
        this.f1754e = new C0066f(2, this);
        linkedHashMap.putAll(map);
    }

    /* renamed from: a */
    public static Bundle m1026a(C0309h0 c0309h0) {
        LinkedHashMap linkedHashMap = c0309h0.f1750a;
        LinkedHashMap linkedHashMap2 = c0309h0.f1751b;
        AbstractC2326h.m5099e("<this>", linkedHashMap2);
        int size = linkedHashMap2.size();
        Iterator it = (size != 0 ? size != 1 ? AbstractC1457w.m3552W(linkedHashMap2) : AbstractC1457w.m3553X(linkedHashMap2) : C1455u.f6720c).entrySet().iterator();
        while (true) {
            int i7 = 0;
            if (!it.hasNext()) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                C1381d[] c1381dArr = {new C1381d("keys", arrayList), new C1381d("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i7 < 2) {
                    C1381d c1381d = c1381dArr[i7];
                    String str2 = (String) c1381d.f6598c;
                    Object obj = c1381d.f6599d;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        AbstractC2326h.m5096b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        AbstractC1600c.m3824a(bundle, str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        AbstractC1601d.m3825a(bundle, str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        AbstractC1601d.m3826b(bundle, str2, (SizeF) obj);
                    }
                    i7++;
                }
                return bundle;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            Object objMo139a = ((InterfaceC1500c) entry.getValue()).mo139a();
            AbstractC2326h.m5099e("key", str3);
            if (objMo139a != null) {
                while (i7 < 29) {
                    Class cls = f1749f[i7];
                    AbstractC2326h.m5096b(cls);
                    if (!cls.isInstance(objMo139a)) {
                        i7++;
                    }
                }
                throw new IllegalArgumentException("Can't put value with type " + objMo139a.getClass() + " into saved state");
            }
            Object obj2 = c0309h0.f1752c.get(str3);
            C0339z c0339z = obj2 instanceof C0339z ? (C0339z) obj2 : null;
            if (c0339z != null) {
                c0339z.m1056e(objMo139a);
            } else {
                linkedHashMap.put(str3, objMo139a);
            }
            InterfaceC1408p interfaceC1408p = (InterfaceC1408p) c0309h0.f1753d.get(str3);
            if (interfaceC1408p != null) {
                C1395d0 c1395d0 = (C1395d0) interfaceC1408p;
                if (objMo139a == null) {
                    objMo139a = AbstractC1460c.f6728b;
                }
                c1395d0.m3396h(null, objMo139a);
            }
        }
    }

    public C0309h0() {
        this.f1750a = new LinkedHashMap();
        this.f1751b = new LinkedHashMap();
        this.f1752c = new LinkedHashMap();
        this.f1753d = new LinkedHashMap();
        this.f1754e = new C0066f(2, this);
    }
}
