package p145s3;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.activity.AbstractC0068h;
import okhttp3.HttpUrl;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: s3.b */
/* loaded from: classes.dex */
public final class C1845b extends AbstractC1844a {

    /* renamed from: d */
    public final SparseIntArray f7772d;

    /* renamed from: e */
    public final Parcel f7773e;

    /* renamed from: f */
    public final int f7774f;

    /* renamed from: g */
    public final int f7775g;

    /* renamed from: h */
    public final String f7776h;

    /* renamed from: i */
    public int f7777i;

    /* renamed from: j */
    public int f7778j;

    /* renamed from: k */
    public int f7779k;

    public C1845b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), HttpUrl.FRAGMENT_ENCODE_SET, new C1659f(0), new C1659f(0), new C1659f(0));
    }

    @Override // p145s3.AbstractC1844a
    /* renamed from: a */
    public final C1845b mo4195a() {
        Parcel parcel = this.f7773e;
        int iDataPosition = parcel.dataPosition();
        int i7 = this.f7778j;
        if (i7 == this.f7774f) {
            i7 = this.f7775g;
        }
        return new C1845b(parcel, iDataPosition, i7, AbstractC0068h.m152l(new StringBuilder(), this.f7776h, "  "), this.f7769a, this.f7770b, this.f7771c);
    }

    @Override // p145s3.AbstractC1844a
    /* renamed from: e */
    public final boolean mo4199e(int i7) {
        while (this.f7778j < this.f7775g) {
            int i8 = this.f7779k;
            if (i8 == i7) {
                return true;
            }
            if (String.valueOf(i8).compareTo(String.valueOf(i7)) > 0) {
                return false;
            }
            int i9 = this.f7778j;
            Parcel parcel = this.f7773e;
            parcel.setDataPosition(i9);
            int i10 = parcel.readInt();
            this.f7779k = parcel.readInt();
            this.f7778j += i10;
        }
        return this.f7779k == i7;
    }

    @Override // p145s3.AbstractC1844a
    /* renamed from: h */
    public final void mo4202h(int i7) {
        int i8 = this.f7777i;
        SparseIntArray sparseIntArray = this.f7772d;
        Parcel parcel = this.f7773e;
        if (i8 >= 0) {
            int i9 = sparseIntArray.get(i8);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i9);
            parcel.writeInt(iDataPosition - i9);
            parcel.setDataPosition(iDataPosition);
        }
        this.f7777i = i7;
        sparseIntArray.put(i7, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i7);
    }

    public C1845b(Parcel parcel, int i7, int i8, String str, C1659f c1659f, C1659f c1659f2, C1659f c1659f3) {
        super(c1659f, c1659f2, c1659f3);
        this.f7772d = new SparseIntArray();
        this.f7777i = -1;
        this.f7779k = -1;
        this.f7773e = parcel;
        this.f7774f = i7;
        this.f7775g = i8;
        this.f7778j = i7;
        this.f7776h = str;
    }
}
