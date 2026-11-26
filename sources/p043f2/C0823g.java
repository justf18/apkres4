package p043f2;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f2.g */
/* loaded from: classes.dex */
public final class C0823g extends AbstractC0046c {
    public static final Parcelable.Creator<C0823g> CREATOR = new C0045b(7);

    /* renamed from: e */
    public SparseArray f5154e;

    public C0823g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i7 = parcel.readInt();
        int[] iArr = new int[i7];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f5154e = new SparseArray(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f5154e.append(iArr[i8], parcelableArray[i8]);
        }
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        SparseArray sparseArray = this.f5154e;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = this.f5154e.keyAt(i8);
            parcelableArr[i8] = (Parcelable) this.f5154e.valueAt(i8);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i7);
    }
}
