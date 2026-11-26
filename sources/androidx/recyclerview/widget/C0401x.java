package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.x */
/* loaded from: classes.dex */
public final class C0401x implements Parcelable {
    public static final Parcelable.Creator<C0401x> CREATOR = new C0079a(7);

    /* renamed from: c */
    public int f2193c;

    /* renamed from: d */
    public int f2194d;

    /* renamed from: e */
    public boolean f2195e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f2193c);
        parcel.writeInt(this.f2194d);
        parcel.writeInt(this.f2195e ? 1 : 0);
    }
}
