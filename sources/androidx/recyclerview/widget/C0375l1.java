package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.l1 */
/* loaded from: classes.dex */
public final class C0375l1 implements Parcelable {
    public static final Parcelable.Creator<C0375l1> CREATOR = new C0079a(9);

    /* renamed from: c */
    public int f2050c;

    /* renamed from: d */
    public int f2051d;

    /* renamed from: e */
    public int f2052e;

    /* renamed from: f */
    public int[] f2053f;

    /* renamed from: g */
    public int f2054g;

    /* renamed from: h */
    public int[] f2055h;

    /* renamed from: i */
    public ArrayList f2056i;

    /* renamed from: j */
    public boolean f2057j;

    /* renamed from: k */
    public boolean f2058k;

    /* renamed from: l */
    public boolean f2059l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f2050c);
        parcel.writeInt(this.f2051d);
        parcel.writeInt(this.f2052e);
        if (this.f2052e > 0) {
            parcel.writeIntArray(this.f2053f);
        }
        parcel.writeInt(this.f2054g);
        if (this.f2054g > 0) {
            parcel.writeIntArray(this.f2055h);
        }
        parcel.writeInt(this.f2057j ? 1 : 0);
        parcel.writeInt(this.f2058k ? 1 : 0);
        parcel.writeInt(this.f2059l ? 1 : 0);
        parcel.writeList(this.f2056i);
    }
}
