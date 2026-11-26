package p030d5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d5.e */
/* loaded from: classes.dex */
public final class C0733e extends AbsSavedState {
    public static final Parcelable.Creator<C0733e> CREATOR = new C0079a(14);

    /* renamed from: c */
    public float f4705c;

    /* renamed from: d */
    public int f4706d;

    public C0733e(C0730b c0730b) {
        super(c0730b);
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeFloat(this.f4705c);
        parcel.writeInt(this.f4706d);
    }

    public C0733e(Parcel parcel) {
        super(parcel.readParcelable(C0733e.class.getClassLoader()));
        this.f4705c = parcel.readFloat();
        this.f4706d = parcel.readInt();
    }
}
