package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.c0 */
/* loaded from: classes.dex */
public final class C0252c0 implements Parcelable {
    public static final Parcelable.Creator<C0252c0> CREATOR = new C0079a(3);

    /* renamed from: c */
    public String f1518c;

    /* renamed from: d */
    public int f1519d;

    public C0252c0(String str, int i7) {
        this.f1518c = str;
        this.f1519d = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1518c);
        parcel.writeInt(this.f1519d);
    }
}
