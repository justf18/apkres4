package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.appbar.f */
/* loaded from: classes.dex */
public final class C0573f extends AbstractC0046c {
    public static final Parcelable.Creator<C0573f> CREATOR = new C0572e();

    /* renamed from: e */
    public boolean f3131e;

    /* renamed from: f */
    public boolean f3132f;

    /* renamed from: g */
    public int f3133g;

    /* renamed from: h */
    public float f3134h;

    /* renamed from: i */
    public boolean f3135i;

    public C0573f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3131e = parcel.readByte() != 0;
        this.f3132f = parcel.readByte() != 0;
        this.f3133g = parcel.readInt();
        this.f3134h = parcel.readFloat();
        this.f3135i = parcel.readByte() != 0;
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeByte(this.f3131e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3132f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f3133g);
        parcel.writeFloat(this.f3134h);
        parcel.writeByte(this.f3135i ? (byte) 1 : (byte) 0);
    }
}
