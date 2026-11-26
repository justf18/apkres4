package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.h0 */
/* loaded from: classes.dex */
public final class C0262h0 implements Parcelable {
    public static final Parcelable.Creator<C0262h0> CREATOR = new C0079a(4);

    /* renamed from: c */
    public ArrayList f1565c;

    /* renamed from: d */
    public ArrayList f1566d;

    /* renamed from: e */
    public C0249b[] f1567e;

    /* renamed from: f */
    public int f1568f;

    /* renamed from: g */
    public String f1569g;

    /* renamed from: h */
    public ArrayList f1570h;

    /* renamed from: i */
    public ArrayList f1571i;

    /* renamed from: j */
    public ArrayList f1572j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeTypedList(this.f1565c);
        parcel.writeStringList(this.f1566d);
        parcel.writeTypedArray(this.f1567e, i7);
        parcel.writeInt(this.f1568f);
        parcel.writeString(this.f1569g);
        parcel.writeStringList(this.f1570h);
        parcel.writeTypedList(this.f1571i);
        parcel.writeTypedList(this.f1572j);
    }
}
