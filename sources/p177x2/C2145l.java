package p177x2;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x2.l */
/* loaded from: classes.dex */
public final class C2145l extends View.BaseSavedState {
    public static final Parcelable.Creator<C2145l> CREATOR = new C0079a(20);

    /* renamed from: c */
    public int f8723c;

    public final String toString() {
        return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f8723c + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f8723c);
    }
}
