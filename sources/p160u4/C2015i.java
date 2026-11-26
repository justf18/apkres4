package p160u4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u4.i */
/* loaded from: classes.dex */
public final class C2015i extends AbstractC0046c {
    public static final Parcelable.Creator<C2015i> CREATOR = new C0045b(15);

    /* renamed from: e */
    public Bundle f8009e;

    public C2015i(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f8009e = parcel.readBundle(classLoader == null ? C2015i.class.getClassLoader() : classLoader);
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeBundle(this.f8009e);
    }
}
