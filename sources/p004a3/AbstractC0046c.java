package p004a3;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a3.c */
/* loaded from: classes.dex */
public abstract class AbstractC0046c implements Parcelable {

    /* renamed from: c */
    public final Parcelable f90c;

    /* renamed from: d */
    public static final C0044a f89d = new C0044a();
    public static final Parcelable.Creator<AbstractC0046c> CREATOR = new C0045b(0);

    public AbstractC0046c() {
        this.f90c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f90c, i7);
    }

    public AbstractC0046c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f90c = parcelable == f89d ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0046c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f90c = parcelable == null ? f89d : parcelable;
    }
}
