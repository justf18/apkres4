package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.sekolah.cbt.R;
import p015b5.C0525f;
import p121p1.AbstractC1593j;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.c */
/* loaded from: classes.dex */
public final class C0579c {

    /* renamed from: a */
    public final C0525f f3380a;

    /* renamed from: b */
    public final C0525f f3381b;

    public C0579c(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC1593j.m3773g0(context, R.attr.materialCalendarStyle, C0589m.class.getCanonicalName()).data, AbstractC2085a.f8232B);
        C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 7);
        this.f3380a = C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f3381b = C0525f.m1740d(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListM3792v.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
