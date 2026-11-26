package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.k0 */
/* loaded from: classes.dex */
public final class C0268k0 implements Parcelable {
    public static final Parcelable.Creator<C0268k0> CREATOR = new C0079a(5);

    /* renamed from: c */
    public final String f1587c;

    /* renamed from: d */
    public final String f1588d;

    /* renamed from: e */
    public final boolean f1589e;

    /* renamed from: f */
    public final int f1590f;

    /* renamed from: g */
    public final int f1591g;

    /* renamed from: h */
    public final String f1592h;

    /* renamed from: i */
    public final boolean f1593i;

    /* renamed from: j */
    public final boolean f1594j;

    /* renamed from: k */
    public final boolean f1595k;

    /* renamed from: l */
    public final Bundle f1596l;

    /* renamed from: m */
    public final boolean f1597m;

    /* renamed from: n */
    public final int f1598n;

    /* renamed from: o */
    public Bundle f1599o;

    public C0268k0(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        this.f1587c = abstractComponentCallbacksC0279q.getClass().getName();
        this.f1588d = abstractComponentCallbacksC0279q.f1668g;
        this.f1589e = abstractComponentCallbacksC0279q.f1676o;
        this.f1590f = abstractComponentCallbacksC0279q.f1685x;
        this.f1591g = abstractComponentCallbacksC0279q.f1686y;
        this.f1592h = abstractComponentCallbacksC0279q.f1687z;
        this.f1593i = abstractComponentCallbacksC0279q.f1648C;
        this.f1594j = abstractComponentCallbacksC0279q.f1675n;
        this.f1595k = abstractComponentCallbacksC0279q.f1647B;
        this.f1596l = abstractComponentCallbacksC0279q.f1669h;
        this.f1597m = abstractComponentCallbacksC0279q.f1646A;
        this.f1598n = abstractComponentCallbacksC0279q.f1658M.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1587c);
        sb.append(" (");
        sb.append(this.f1588d);
        sb.append(")}:");
        if (this.f1589e) {
            sb.append(" fromLayout");
        }
        int i7 = this.f1591g;
        if (i7 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i7));
        }
        String str = this.f1592h;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1593i) {
            sb.append(" retainInstance");
        }
        if (this.f1594j) {
            sb.append(" removing");
        }
        if (this.f1595k) {
            sb.append(" detached");
        }
        if (this.f1597m) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1587c);
        parcel.writeString(this.f1588d);
        parcel.writeInt(this.f1589e ? 1 : 0);
        parcel.writeInt(this.f1590f);
        parcel.writeInt(this.f1591g);
        parcel.writeString(this.f1592h);
        parcel.writeInt(this.f1593i ? 1 : 0);
        parcel.writeInt(this.f1594j ? 1 : 0);
        parcel.writeInt(this.f1595k ? 1 : 0);
        parcel.writeBundle(this.f1596l);
        parcel.writeInt(this.f1597m ? 1 : 0);
        parcel.writeBundle(this.f1599o);
        parcel.writeInt(this.f1598n);
    }

    public C0268k0(Parcel parcel) {
        this.f1587c = parcel.readString();
        this.f1588d = parcel.readString();
        this.f1589e = parcel.readInt() != 0;
        this.f1590f = parcel.readInt();
        this.f1591g = parcel.readInt();
        this.f1592h = parcel.readString();
        this.f1593i = parcel.readInt() != 0;
        this.f1594j = parcel.readInt() != 0;
        this.f1595k = parcel.readInt() != 0;
        this.f1596l = parcel.readBundle();
        this.f1597m = parcel.readInt() != 0;
        this.f1599o = parcel.readBundle();
        this.f1598n = parcel.readInt();
    }
}
