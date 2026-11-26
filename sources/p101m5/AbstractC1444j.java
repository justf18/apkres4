package p101m5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.HttpUrl;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* renamed from: m5.j */
/* loaded from: classes.dex */
public abstract class AbstractC1444j extends AbstractC1445k {
    /* renamed from: U */
    public static List m3469U(Object[] objArr) {
        AbstractC2326h.m5099e("<this>", objArr);
        List listAsList = Arrays.asList(objArr);
        AbstractC2326h.m5098d("asList(...)", listAsList);
        return listAsList;
    }

    /* renamed from: V */
    public static boolean m3470V(Object[] objArr, Object obj) {
        int i7;
        AbstractC2326h.m5099e("<this>", objArr);
        if (obj == null) {
            int length = objArr.length;
            i7 = 0;
            while (i7 < length) {
                if (objArr[i7] == null) {
                    break;
                }
                i7++;
            }
            i7 = -1;
        } else {
            int length2 = objArr.length;
            for (int i8 = 0; i8 < length2; i8++) {
                if (obj.equals(objArr[i8])) {
                    i7 = i8;
                    break;
                }
            }
            i7 = -1;
        }
        return i7 >= 0;
    }

    /* renamed from: W */
    public static void m3471W(int i7, int i8, int i9, byte[] bArr, byte[] bArr2) {
        AbstractC2326h.m5099e("<this>", bArr);
        AbstractC2326h.m5099e("destination", bArr2);
        System.arraycopy(bArr, i8, bArr2, i7, i9 - i8);
    }

    /* renamed from: X */
    public static void m3472X(int i7, int i8, int i9, int[] iArr, int[] iArr2) {
        AbstractC2326h.m5099e("<this>", iArr);
        AbstractC2326h.m5099e("destination", iArr2);
        System.arraycopy(iArr, i8, iArr2, i7, i9 - i8);
    }

    /* renamed from: Y */
    public static void m3473Y(Object[] objArr, Object[] objArr2, int i7, int i8, int i9) {
        AbstractC2326h.m5099e("<this>", objArr);
        AbstractC2326h.m5099e("destination", objArr2);
        System.arraycopy(objArr, i8, objArr2, i7, i9 - i8);
    }

    /* renamed from: Z */
    public static /* synthetic */ void m3474Z(int i7, int i8, int[] iArr, int[] iArr2) {
        if ((i8 & 8) != 0) {
            i7 = iArr.length;
        }
        m3472X(0, 0, i7, iArr, iArr2);
    }

    /* renamed from: a0 */
    public static /* synthetic */ void m3475a0(Object[] objArr, Object[] objArr2, int i7, int i8, int i9) {
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        m3473Y(objArr, objArr2, 0, i7, i8);
    }

    /* renamed from: b0 */
    public static void m3476b0(Object[] objArr, int i7, int i8) {
        AbstractC2326h.m5099e("<this>", objArr);
        Arrays.fill(objArr, i7, i8, (Object) null);
    }

    /* renamed from: c0 */
    public static void m3477c0(long[] jArr) {
        int length = jArr.length;
        AbstractC2326h.m5099e("<this>", jArr);
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    /* renamed from: e0 */
    public static ArrayList m3479e0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: f0 */
    public static String m3480f0(byte[] bArr, InterfaceC2210c interfaceC2210c) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        int i7 = 0;
        for (byte b6 : bArr) {
            i7++;
            if (i7 > 1) {
                sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
            }
            if (interfaceC2210c != null) {
                sb.append((CharSequence) interfaceC2210c.invoke(Byte.valueOf(b6)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b6));
            }
        }
        sb.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    /* renamed from: g0 */
    public static List m3481g0(Object[] objArr) {
        AbstractC2326h.m5099e("<this>", objArr);
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new C1442h(objArr, false)) : AbstractC1445k.m3484C(objArr[0]) : C1454t.f6719c;
    }
}
