package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.activity.result.C0079a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.b */
/* loaded from: classes.dex */
public final class C0249b implements Parcelable {
    public static final Parcelable.Creator<C0249b> CREATOR = new C0079a(2);

    /* renamed from: c */
    public final int[] f1498c;

    /* renamed from: d */
    public final ArrayList f1499d;

    /* renamed from: e */
    public final int[] f1500e;

    /* renamed from: f */
    public final int[] f1501f;

    /* renamed from: g */
    public final int f1502g;

    /* renamed from: h */
    public final String f1503h;

    /* renamed from: i */
    public final int f1504i;

    /* renamed from: j */
    public final int f1505j;

    /* renamed from: k */
    public final CharSequence f1506k;

    /* renamed from: l */
    public final int f1507l;

    /* renamed from: m */
    public final CharSequence f1508m;

    /* renamed from: n */
    public final ArrayList f1509n;

    /* renamed from: o */
    public final ArrayList f1510o;

    /* renamed from: p */
    public final boolean f1511p;

    public C0249b(C0247a c0247a) {
        int size = c0247a.f1479a.size();
        this.f1498c = new int[size * 5];
        if (!c0247a.f1485g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1499d = new ArrayList(size);
        this.f1500e = new int[size];
        this.f1501f = new int[size];
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            C0276o0 c0276o0 = (C0276o0) c0247a.f1479a.get(i8);
            int i9 = i7 + 1;
            this.f1498c[i7] = c0276o0.f1634a;
            ArrayList arrayList = this.f1499d;
            AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = c0276o0.f1635b;
            arrayList.add(abstractComponentCallbacksC0279q != null ? abstractComponentCallbacksC0279q.f1668g : null);
            int[] iArr = this.f1498c;
            iArr[i9] = c0276o0.f1636c;
            iArr[i7 + 2] = c0276o0.f1637d;
            int i10 = i7 + 4;
            iArr[i7 + 3] = c0276o0.f1638e;
            i7 += 5;
            iArr[i10] = c0276o0.f1639f;
            this.f1500e[i8] = c0276o0.f1640g.ordinal();
            this.f1501f[i8] = c0276o0.f1641h.ordinal();
        }
        this.f1502g = c0247a.f1484f;
        this.f1503h = c0247a.f1486h;
        this.f1504i = c0247a.f1496r;
        this.f1505j = c0247a.f1487i;
        this.f1506k = c0247a.f1488j;
        this.f1507l = c0247a.f1489k;
        this.f1508m = c0247a.f1490l;
        this.f1509n = c0247a.f1491m;
        this.f1510o = c0247a.f1492n;
        this.f1511p = c0247a.f1493o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeIntArray(this.f1498c);
        parcel.writeStringList(this.f1499d);
        parcel.writeIntArray(this.f1500e);
        parcel.writeIntArray(this.f1501f);
        parcel.writeInt(this.f1502g);
        parcel.writeString(this.f1503h);
        parcel.writeInt(this.f1504i);
        parcel.writeInt(this.f1505j);
        TextUtils.writeToParcel(this.f1506k, parcel, 0);
        parcel.writeInt(this.f1507l);
        TextUtils.writeToParcel(this.f1508m, parcel, 0);
        parcel.writeStringList(this.f1509n);
        parcel.writeStringList(this.f1510o);
        parcel.writeInt(this.f1511p ? 1 : 0);
    }

    public C0249b(Parcel parcel) {
        this.f1498c = parcel.createIntArray();
        this.f1499d = parcel.createStringArrayList();
        this.f1500e = parcel.createIntArray();
        this.f1501f = parcel.createIntArray();
        this.f1502g = parcel.readInt();
        this.f1503h = parcel.readString();
        this.f1504i = parcel.readInt();
        this.f1505j = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1506k = (CharSequence) creator.createFromParcel(parcel);
        this.f1507l = parcel.readInt();
        this.f1508m = (CharSequence) creator.createFromParcel(parcel);
        this.f1509n = parcel.createStringArrayList();
        this.f1510o = parcel.createStringArrayList();
        this.f1511p = parcel.readInt() != 0;
    }
}
