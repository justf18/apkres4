package p046f5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0046c;
import p004a3.C0045b;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f5.a */
/* loaded from: classes.dex */
public final class C0832a extends AbstractC0046c {
    public static final Parcelable.Creator<C0832a> CREATOR = new C0045b(8);

    /* renamed from: e */
    public final C1673t f5189e;

    public C0832a(Parcelable parcelable) {
        super(parcelable);
        this.f5189e = new C1673t(0);
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f5189e + "}";
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        C1673t c1673t = this.f5189e;
        int i8 = c1673t.f7234e;
        parcel.writeInt(i8);
        String[] strArr = new String[i8];
        Bundle[] bundleArr = new Bundle[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            strArr[i9] = (String) c1673t.m3937f(i9);
            bundleArr[i9] = (Bundle) c1673t.m3940i(i9);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public C0832a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i7 = parcel.readInt();
        String[] strArr = new String[i7];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i7];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f5189e = new C1673t(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f5189e.put(strArr[i8], bundleArr[i8]);
        }
    }
}
