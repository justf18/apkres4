package p029d4;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d4.c */
/* loaded from: classes.dex */
public final class C0726c extends AbstractC0046c {
    public static final Parcelable.Creator<C0726c> CREATOR = new C0045b(5);

    /* renamed from: e */
    public final int f4633e;

    /* renamed from: f */
    public final int f4634f;

    /* renamed from: g */
    public final boolean f4635g;

    /* renamed from: h */
    public final boolean f4636h;

    /* renamed from: i */
    public final boolean f4637i;

    public C0726c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4633e = parcel.readInt();
        this.f4634f = parcel.readInt();
        this.f4635g = parcel.readInt() == 1;
        this.f4636h = parcel.readInt() == 1;
        this.f4637i = parcel.readInt() == 1;
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f4633e);
        parcel.writeInt(this.f4634f);
        parcel.writeInt(this.f4635g ? 1 : 0);
        parcel.writeInt(this.f4636h ? 1 : 0);
        parcel.writeInt(this.f4637i ? 1 : 0);
    }

    public C0726c(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f4633e = bottomSheetBehavior.f3201N;
        this.f4634f = bottomSheetBehavior.f3224g;
        this.f4635g = bottomSheetBehavior.f3218d;
        this.f4636h = bottomSheetBehavior.f3198K;
        this.f4637i = bottomSheetBehavior.f3199L;
    }
}
