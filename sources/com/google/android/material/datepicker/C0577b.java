package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.Arrays;
import java.util.Objects;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
public final class C0577b implements Parcelable {
    public static final Parcelable.Creator<C0577b> CREATOR = new C0079a(10);

    /* renamed from: c */
    public final C0594r f3372c;

    /* renamed from: d */
    public final C0594r f3373d;

    /* renamed from: e */
    public final C0580d f3374e;

    /* renamed from: f */
    public final C0594r f3375f;

    /* renamed from: g */
    public final int f3376g;

    /* renamed from: h */
    public final int f3377h;

    /* renamed from: i */
    public final int f3378i;

    public C0577b(C0594r c0594r, C0594r c0594r2, C0580d c0580d, C0594r c0594r3, int i7) {
        Objects.requireNonNull(c0594r, "start cannot be null");
        Objects.requireNonNull(c0594r2, "end cannot be null");
        Objects.requireNonNull(c0580d, "validator cannot be null");
        this.f3372c = c0594r;
        this.f3373d = c0594r2;
        this.f3375f = c0594r3;
        this.f3376g = i7;
        this.f3374e = c0580d;
        if (c0594r3 != null && c0594r.f3442c.compareTo(c0594r3.f3442c) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c0594r3 != null && c0594r3.f3442c.compareTo(c0594r2.f3442c) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i7 < 0 || i7 > AbstractC0602z.m1951c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f3378i = c0594r.m1945d(c0594r2) + 1;
        this.f3377h = (c0594r2.f3444e - c0594r.f3444e) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0577b)) {
            return false;
        }
        C0577b c0577b = (C0577b) obj;
        return this.f3372c.equals(c0577b.f3372c) && this.f3373d.equals(c0577b.f3373d) && AbstractC1841b.m4190a(this.f3375f, c0577b.f3375f) && this.f3376g == c0577b.f3376g && this.f3374e.equals(c0577b.f3374e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3372c, this.f3373d, this.f3375f, Integer.valueOf(this.f3376g), this.f3374e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f3372c, 0);
        parcel.writeParcelable(this.f3373d, 0);
        parcel.writeParcelable(this.f3375f, 0);
        parcel.writeParcelable(this.f3374e, 0);
        parcel.writeInt(this.f3376g);
    }
}
