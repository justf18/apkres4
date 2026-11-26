package p021c5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c5.f */
/* loaded from: classes.dex */
public final class C0562f extends AbstractC0046c {
    public static final Parcelable.Creator<C0562f> CREATOR = new C0045b(3);

    /* renamed from: e */
    public final int f3042e;

    public C0562f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3042e = parcel.readInt();
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f3042e);
    }

    public C0562f(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f3042e = sideSheetBehavior.f3742j;
    }
}
