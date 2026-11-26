package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.lang.reflect.InvocationTargetException;
import p145s3.C1845b;
import p145s3.InterfaceC1846c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0079a(18);

    /* renamed from: c */
    public final InterfaceC1846c f2221c;

    public ParcelImpl(Parcel parcel) {
        this.f2221c = new C1845b(parcel).m4201g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new C1845b(parcel).m4203i(this.f2221c);
    }
}
