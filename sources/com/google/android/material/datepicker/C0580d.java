package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: classes.dex */
public final class C0580d implements Parcelable {
    public static final Parcelable.Creator<C0580d> CREATOR = new C0079a(11);

    /* renamed from: c */
    public final long f3382c;

    public C0580d(long j7) {
        this.f3382c = j7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0580d) && this.f3382c == ((C0580d) obj).f3382c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3382c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f3382c);
    }
}
