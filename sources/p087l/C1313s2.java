package p087l;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.s2 */
/* loaded from: classes.dex */
public final class C1313s2 extends AbstractC0046c {
    public static final Parcelable.Creator<C1313s2> CREATOR = new C0045b(10);

    /* renamed from: e */
    public boolean f6425e;

    public C1313s2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6425e = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f6425e + "}";
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeValue(Boolean.valueOf(this.f6425e));
    }
}
