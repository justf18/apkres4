package p166v3;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v3.n */
/* loaded from: classes.dex */
public final class C2043n extends View.BaseSavedState {
    public static final Parcelable.Creator<C2043n> CREATOR = new C0045b(17);

    /* renamed from: c */
    public int f8091c;

    /* renamed from: d */
    public int f8092d;

    /* renamed from: e */
    public Parcelable f8093e;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f8091c);
        parcel.writeInt(this.f8092d);
        parcel.writeParcelable(this.f8093e, i7);
    }
}
