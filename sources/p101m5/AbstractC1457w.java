package p101m5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p093l5.C1381d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.w */
/* loaded from: classes.dex */
public abstract class AbstractC1457w extends AbstractC1445k {
    /* renamed from: U */
    public static int m3550U(int i7) {
        if (i7 < 0) {
            return i7;
        }
        if (i7 < 3) {
            return i7 + 1;
        }
        if (i7 < 1073741824) {
            return (int) ((i7 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: V */
    public static Map m3551V(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return C1455u.f6720c;
        }
        if (size == 1) {
            C1381d c1381d = (C1381d) arrayList.get(0);
            AbstractC2326h.m5099e("pair", c1381d);
            Map mapSingletonMap = Collections.singletonMap(c1381d.f6598c, c1381d.f6599d);
            AbstractC2326h.m5098d("singletonMap(...)", mapSingletonMap);
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m3550U(arrayList.size()));
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList.get(i7);
            i7++;
            C1381d c1381d2 = (C1381d) obj;
            linkedHashMap.put(c1381d2.f6598c, c1381d2.f6599d);
        }
        return linkedHashMap;
    }

    /* renamed from: W */
    public static LinkedHashMap m3552W(Map map) {
        AbstractC2326h.m5099e("<this>", map);
        return new LinkedHashMap(map);
    }

    /* renamed from: X */
    public static final Map m3553X(Map map) {
        AbstractC2326h.m5099e("<this>", map);
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC2326h.m5098d("with(...)", mapSingletonMap);
        return mapSingletonMap;
    }
}
