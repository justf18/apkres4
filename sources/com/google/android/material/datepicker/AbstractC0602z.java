package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.z */
/* loaded from: classes.dex */
public abstract class AbstractC0602z {

    /* renamed from: a */
    public static final AtomicReference f3462a = new AtomicReference();

    /* renamed from: a */
    public static Calendar m1949a(Calendar calendar) {
        Calendar calendarM1951c = m1951c(calendar);
        Calendar calendarM1951c2 = m1951c(null);
        calendarM1951c2.set(calendarM1951c.get(1), calendarM1951c.get(2), calendarM1951c.get(5));
        return calendarM1951c2;
    }

    /* renamed from: b */
    public static Calendar m1950b() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    /* renamed from: c */
    public static Calendar m1951c(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
