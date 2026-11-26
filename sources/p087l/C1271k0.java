package p087l;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.k0 */
/* loaded from: classes.dex */
public final class C1271k0 extends View.BaseSavedState {
    public static final Parcelable.Creator<C1271k0> CREATOR = new C0079a(17);

    /* renamed from: c */
    public boolean f6322c;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeByte(this.f6322c ? (byte) 1 : (byte) 0);
    }
}
