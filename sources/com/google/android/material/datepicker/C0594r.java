package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.r */
/* loaded from: classes.dex */
public final class C0594r implements Comparable, Parcelable {
    public static final Parcelable.Creator<C0594r> CREATOR = new C0079a(12);

    /* renamed from: c */
    public final Calendar f3442c;

    /* renamed from: d */
    public final int f3443d;

    /* renamed from: e */
    public final int f3444e;

    /* renamed from: f */
    public final int f3445f;

    /* renamed from: g */
    public final int f3446g;

    /* renamed from: h */
    public final long f3447h;

    /* renamed from: i */
    public String f3448i;

    public C0594r(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM1949a = AbstractC0602z.m1949a(calendar);
        this.f3442c = calendarM1949a;
        this.f3443d = calendarM1949a.get(2);
        this.f3444e = calendarM1949a.get(1);
        this.f3445f = calendarM1949a.getMaximum(7);
        this.f3446g = calendarM1949a.getActualMaximum(5);
        this.f3447h = calendarM1949a.getTimeInMillis();
    }

    /* renamed from: a */
    public static C0594r m1942a(int i7, int i8) {
        Calendar calendarM1951c = AbstractC0602z.m1951c(null);
        calendarM1951c.set(1, i7);
        calendarM1951c.set(2, i8);
        return new C0594r(calendarM1951c);
    }

    /* renamed from: b */
    public static C0594r m1943b(long j7) {
        Calendar calendarM1951c = AbstractC0602z.m1951c(null);
        calendarM1951c.setTimeInMillis(j7);
        return new C0594r(calendarM1951c);
    }

    /* renamed from: c */
    public final String m1944c() {
        if (this.f3448i == null) {
            long timeInMillis = this.f3442c.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = AbstractC0602z.f3462a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f3448i = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f3448i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f3442c.compareTo(((C0594r) obj).f3442c);
    }

    /* renamed from: d */
    public final int m1945d(C0594r c0594r) {
        if (!(this.f3442c instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (c0594r.f3443d - this.f3443d) + ((c0594r.f3444e - this.f3444e) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0594r)) {
            return false;
        }
        C0594r c0594r = (C0594r) obj;
        return this.f3443d == c0594r.f3443d && this.f3444e == c0594r.f3444e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3443d), Integer.valueOf(this.f3444e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f3444e);
        parcel.writeInt(this.f3443d);
    }
}
