package p192z4;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.a */
/* loaded from: classes.dex */
public final class C2307a extends AbstractC0046c {
    public static final Parcelable.Creator<C2307a> CREATOR = new C0045b(18);

    /* renamed from: e */
    public String f9428e;

    public C2307a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9428e = parcel.readString();
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeString(this.f9428e);
    }
}
