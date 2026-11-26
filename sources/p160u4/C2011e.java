package p160u4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import p138r4.C1791w;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u4.e */
/* loaded from: classes.dex */
public final class C2011e implements Parcelable {
    public static final Parcelable.Creator<C2011e> CREATOR = new C0079a(19);

    /* renamed from: c */
    public int f8004c;

    /* renamed from: d */
    public C1791w f8005d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f8004c);
        parcel.writeParcelable(this.f8005d, 0);
    }
}
