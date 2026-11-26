package p037e4;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e4.b */
/* loaded from: classes.dex */
public final class C0748b extends AbstractC0046c {
    public static final Parcelable.Creator<C0748b> CREATOR = new C0045b(6);

    /* renamed from: e */
    public boolean f4788e;

    public C0748b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C0748b.class.getClassLoader();
        }
        this.f4788e = parcel.readInt() == 1;
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f4788e ? 1 : 0);
    }
}
