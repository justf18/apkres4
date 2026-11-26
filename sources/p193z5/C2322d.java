package p193z5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p047f6.InterfaceC0834b;
import p049g0.C0838b;
import p063h6.AbstractC0970d;
import p093l5.C1381d;
import p101m5.AbstractC1447m;
import p101m5.AbstractC1448n;
import p101m5.AbstractC1457w;
import p179x4.AbstractC2167e;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2209b;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2211d;
import p186y5.InterfaceC2212e;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.d */
/* loaded from: classes.dex */
public final class C2322d implements InterfaceC0834b, InterfaceC2321c {

    /* renamed from: b */
    public static final Map f9474b;

    /* renamed from: c */
    public static final LinkedHashMap f9475c;

    /* renamed from: a */
    public final Class f9476a;

    static {
        List listM3544V = AbstractC1447m.m3544V(InterfaceC2208a.class, InterfaceC2210c.class, InterfaceC2212e.class, InterfaceC2213f.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, InterfaceC2209b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, C0838b.class, InterfaceC2211d.class);
        ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(listM3544V));
        int i7 = 0;
        for (Object obj : listM3544V) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                AbstractC1447m.m3546X();
                throw null;
            }
            arrayList.add(new C1381d((Class) obj, Integer.valueOf(i7)));
            i7 = i8;
        }
        f9474b = AbstractC1457w.m3551V(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        AbstractC2326h.m5098d("<get-values>(...)", collectionValues);
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            AbstractC2326h.m5096b(str);
            sb.append(AbstractC0970d.m2713L0(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f9474b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1457w.m3550U(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), AbstractC0970d.m2713L0((String) entry2.getValue()));
        }
        f9475c = linkedHashMap;
    }

    public C2322d(Class cls) {
        this.f9476a = cls;
    }

    @Override // p193z5.InterfaceC2321c
    /* renamed from: a */
    public final Class mo5093a() {
        return this.f9476a;
    }

    /* renamed from: b */
    public final String m5094b() {
        String str;
        Class cls = this.f9476a;
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f9475c;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC0970d.m2712K0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return AbstractC0970d.m2712K0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iM2720y0 = AbstractC0970d.m2720y0(simpleName, '$', 0, 6);
        if (iM2720y0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iM2720y0 + 1, simpleName.length());
        AbstractC2326h.m5098d("substring(...)", strSubstring);
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2322d) && AbstractC2167e.m4826c(this).equals(AbstractC2167e.m4826c((InterfaceC0834b) obj));
    }

    public final int hashCode() {
        return AbstractC2167e.m4826c(this).hashCode();
    }

    public final String toString() {
        return this.f9476a.toString() + " (Kotlin reflection is not available)";
    }
}
