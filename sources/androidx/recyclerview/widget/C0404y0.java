package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.y0 */
/* loaded from: classes.dex */
public final class C0404y0 extends AbstractC0046c {
    public static final Parcelable.Creator<C0404y0> CREATOR = new C0045b(1);

    /* renamed from: e */
    public Parcelable f2212e;

    public C0404y0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2212e = parcel.readParcelable(classLoader == null ? AbstractC0386p0.class.getClassLoader() : classLoader);
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeParcelable(this.f2212e, 0);
    }
}
