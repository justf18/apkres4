package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.k1 */
/* loaded from: classes.dex */
public final class C0372k1 implements Parcelable {
    public static final Parcelable.Creator<C0372k1> CREATOR = new C0079a(8);

    /* renamed from: c */
    public int f2039c;

    /* renamed from: d */
    public int f2040d;

    /* renamed from: e */
    public int[] f2041e;

    /* renamed from: f */
    public boolean f2042f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f2039c + ", mGapDir=" + this.f2040d + ", mHasUnwantedGapAfter=" + this.f2042f + ", mGapPerSpan=" + Arrays.toString(this.f2041e) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f2039c);
        parcel.writeInt(this.f2040d);
        parcel.writeInt(this.f2042f ? 1 : 0);
        int[] iArr = this.f2041e;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f2041e);
        }
    }
}
