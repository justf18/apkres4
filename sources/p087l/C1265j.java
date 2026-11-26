package p087l;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.j */
/* loaded from: classes.dex */
public final class C1265j implements Parcelable {
    public static final Parcelable.Creator<C1265j> CREATOR = new C0079a(16);

    /* renamed from: c */
    public int f6284c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f6284c);
    }
}
