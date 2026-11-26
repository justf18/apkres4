package p187z;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import p101m5.AbstractC1447m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.z0 */
/* loaded from: classes.dex */
public final class C2290z0 {

    /* renamed from: a */
    public final ArrayList f9358a;

    public C2290z0(int i7) {
        switch (i7) {
            case 1:
                this.f9358a = new ArrayList();
                break;
            default:
                this.f9358a = new ArrayList();
                break;
        }
    }

    /* renamed from: a */
    public void m5062a(int i7) {
        ArrayList arrayList = this.f9358a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i7 || ((Number) arrayList.get(arrayList.size() - 1)).intValue() == i7)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i7));
            while (size > 0) {
                int i8 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i8)).intValue();
                if (i7 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i8;
            }
            arrayList.set(size, Integer.valueOf(i7));
        }
    }

    /* renamed from: b */
    public int m5063b() {
        int iIntValue;
        ArrayList arrayList = this.f9358a;
        if (arrayList.size() <= 0) {
            AbstractC2253n.m4974p("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            if (arrayList.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            arrayList.set(0, arrayList.get(AbstractC1447m.m3543U(arrayList)));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i7 = 0;
            while (i7 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i7)).intValue();
                int i8 = (i7 + 1) * 2;
                int i9 = i8 - 1;
                int iIntValue4 = ((Number) arrayList.get(i9)).intValue();
                if (i8 >= size || (iIntValue = ((Number) arrayList.get(i8)).intValue()) <= iIntValue4) {
                    if (iIntValue4 > iIntValue3) {
                        arrayList.set(i7, Integer.valueOf(iIntValue4));
                        arrayList.set(i9, Integer.valueOf(iIntValue3));
                        i7 = i9;
                    }
                } else if (iIntValue > iIntValue3) {
                    arrayList.set(i7, Integer.valueOf(iIntValue));
                    arrayList.set(i8, Integer.valueOf(iIntValue3));
                    i7 = i8;
                }
            }
        }
        return iIntValue2;
    }
}
