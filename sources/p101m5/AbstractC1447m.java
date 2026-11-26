package p101m5;

import java.util.ArrayList;
import java.util.List;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.m */
/* loaded from: classes.dex */
public abstract class AbstractC1447m extends AbstractC1445k {
    /* renamed from: U */
    public static int m3543U(List list) {
        AbstractC2326h.m5099e("<this>", list);
        return list.size() - 1;
    }

    /* renamed from: V */
    public static List m3544V(Object... objArr) {
        AbstractC2326h.m5099e("elements", objArr);
        return objArr.length > 0 ? AbstractC1444j.m3469U(objArr) : C1454t.f6719c;
    }

    /* renamed from: W */
    public static ArrayList m3545W(Object... objArr) {
        AbstractC2326h.m5099e("elements", objArr);
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1442h(objArr, true));
    }

    /* renamed from: X */
    public static void m3546X() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
