package p014b4;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.h */
/* loaded from: classes.dex */
public final class C0513h extends AbstractC0046c {
    public static final Parcelable.Creator<C0513h> CREATOR = new C0045b(2);

    /* renamed from: e */
    public int f2877e;

    /* renamed from: f */
    public boolean f2878f;

    public C0513h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2877e = parcel.readInt();
        this.f2878f = parcel.readInt() != 0;
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f2877e);
        parcel.writeInt(this.f2878f ? 1 : 0);
    }
}
