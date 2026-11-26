package p192z4;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.g */
/* loaded from: classes.dex */
public final class C2313g extends AbstractC0046c {
    public static final Parcelable.Creator<C2313g> CREATOR = new C0045b(19);

    /* renamed from: e */
    public String f9437e;

    /* renamed from: f */
    public int f9438f;

    public C2313g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9437e = parcel.readString();
        this.f9438f = parcel.readInt();
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeString(this.f9437e);
        parcel.writeInt(this.f9438f);
    }
}
