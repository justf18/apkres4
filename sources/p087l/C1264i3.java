package p087l;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.i3 */
/* loaded from: classes.dex */
public final class C1264i3 extends AbstractC0046c {
    public static final Parcelable.Creator<C1264i3> CREATOR = new C0045b(11);

    /* renamed from: e */
    public int f6282e;

    /* renamed from: f */
    public boolean f6283f;

    public C1264i3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6282e = parcel.readInt();
        this.f6283f = parcel.readInt() != 0;
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f6282e);
        parcel.writeInt(this.f6283f ? 1 : 0);
    }
}
