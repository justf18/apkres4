package p028d3;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d3.d */
/* loaded from: classes.dex */
public final class C0722d extends AbstractC0046c {
    public static final Parcelable.Creator<C0722d> CREATOR = new C0045b(4);

    /* renamed from: e */
    public int f4620e;

    /* renamed from: f */
    public int f4621f;

    /* renamed from: g */
    public int f4622g;

    /* renamed from: h */
    public int f4623h;

    /* renamed from: i */
    public int f4624i;

    public C0722d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4620e = 0;
        this.f4620e = parcel.readInt();
        this.f4621f = parcel.readInt();
        this.f4622g = parcel.readInt();
        this.f4623h = parcel.readInt();
        this.f4624i = parcel.readInt();
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f4620e);
        parcel.writeInt(this.f4621f);
        parcel.writeInt(this.f4622g);
        parcel.writeInt(this.f4623h);
        parcel.writeInt(this.f4624i);
    }
}
