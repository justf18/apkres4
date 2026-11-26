package p191z3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.C0079a;
import java.util.Locale;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z3.b */
/* loaded from: classes.dex */
public final class C2305b implements Parcelable {
    public static final Parcelable.Creator<C2305b> CREATOR = new C0079a(21);

    /* renamed from: A */
    public Integer f9387A;

    /* renamed from: B */
    public Integer f9388B;

    /* renamed from: C */
    public Integer f9389C;

    /* renamed from: D */
    public Integer f9390D;

    /* renamed from: E */
    public Integer f9391E;

    /* renamed from: F */
    public Boolean f9392F;

    /* renamed from: c */
    public int f9393c;

    /* renamed from: d */
    public Integer f9394d;

    /* renamed from: e */
    public Integer f9395e;

    /* renamed from: f */
    public Integer f9396f;

    /* renamed from: g */
    public Integer f9397g;

    /* renamed from: h */
    public Integer f9398h;

    /* renamed from: i */
    public Integer f9399i;

    /* renamed from: j */
    public Integer f9400j;

    /* renamed from: l */
    public String f9402l;

    /* renamed from: p */
    public Locale f9406p;

    /* renamed from: q */
    public CharSequence f9407q;

    /* renamed from: r */
    public CharSequence f9408r;

    /* renamed from: s */
    public int f9409s;

    /* renamed from: t */
    public int f9410t;

    /* renamed from: u */
    public Integer f9411u;

    /* renamed from: w */
    public Integer f9413w;

    /* renamed from: x */
    public Integer f9414x;

    /* renamed from: y */
    public Integer f9415y;

    /* renamed from: z */
    public Integer f9416z;

    /* renamed from: k */
    public int f9401k = 255;

    /* renamed from: m */
    public int f9403m = -2;

    /* renamed from: n */
    public int f9404n = -2;

    /* renamed from: o */
    public int f9405o = -2;

    /* renamed from: v */
    public Boolean f9412v = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f9393c);
        parcel.writeSerializable(this.f9394d);
        parcel.writeSerializable(this.f9395e);
        parcel.writeSerializable(this.f9396f);
        parcel.writeSerializable(this.f9397g);
        parcel.writeSerializable(this.f9398h);
        parcel.writeSerializable(this.f9399i);
        parcel.writeSerializable(this.f9400j);
        parcel.writeInt(this.f9401k);
        parcel.writeString(this.f9402l);
        parcel.writeInt(this.f9403m);
        parcel.writeInt(this.f9404n);
        parcel.writeInt(this.f9405o);
        CharSequence charSequence = this.f9407q;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f9408r;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f9409s);
        parcel.writeSerializable(this.f9411u);
        parcel.writeSerializable(this.f9413w);
        parcel.writeSerializable(this.f9414x);
        parcel.writeSerializable(this.f9415y);
        parcel.writeSerializable(this.f9416z);
        parcel.writeSerializable(this.f9387A);
        parcel.writeSerializable(this.f9388B);
        parcel.writeSerializable(this.f9391E);
        parcel.writeSerializable(this.f9389C);
        parcel.writeSerializable(this.f9390D);
        parcel.writeSerializable(this.f9412v);
        parcel.writeSerializable(this.f9406p);
        parcel.writeSerializable(this.f9392F);
    }
}
