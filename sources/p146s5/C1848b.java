package p146s5;

import androidx.activity.AbstractC0068h;
import java.io.Serializable;
import p101m5.AbstractC1438d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s5.b */
/* loaded from: classes.dex */
public final class C1848b extends AbstractC1438d implements InterfaceC1847a, Serializable {

    /* renamed from: c */
    public final Enum[] f7780c;

    public C1848b(Enum[] enumArr) {
        AbstractC2326h.m5099e("entries", enumArr);
        this.f7780c = enumArr;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        return this.f7780c.length;
    }

    @Override // p101m5.AbstractC1435a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r52 = (Enum) obj;
        int iOrdinal = r52.ordinal();
        Enum[] enumArr = this.f7780c;
        AbstractC2326h.m5099e("<this>", enumArr);
        return ((iOrdinal < 0 || iOrdinal > enumArr.length - 1) ? null : enumArr[iOrdinal]) == r52;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        Enum[] enumArr = this.f7780c;
        int length = enumArr.length;
        if (i7 < 0 || i7 >= length) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, length));
        }
        return enumArr[i7];
    }

    @Override // p101m5.AbstractC1438d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int iOrdinal = r42.ordinal();
        Enum[] enumArr = this.f7780c;
        AbstractC2326h.m5099e("<this>", enumArr);
        if (((iOrdinal < 0 || iOrdinal > enumArr.length + (-1)) ? null : enumArr[iOrdinal]) == r42) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p101m5.AbstractC1438d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }
}
