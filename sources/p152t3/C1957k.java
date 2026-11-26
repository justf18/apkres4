package p152t3;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t3.k */
/* loaded from: classes.dex */
public final class C1957k extends AbstractC0046c {
    public static final Parcelable.Creator<C1957k> CREATOR = new C0045b(14);

    /* renamed from: e */
    public int f7906e;

    /* renamed from: f */
    public final Parcelable f7907f;

    public C1957k(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? C1957k.class.getClassLoader() : classLoader;
        this.f7906e = parcel.readInt();
        this.f7907f = parcel.readParcelable(classLoader);
    }

    public final String toString() {
        return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f7906e + "}";
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f7906e);
        parcel.writeParcelable(this.f7907f, i7);
    }
}
