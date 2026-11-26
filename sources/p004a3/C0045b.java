package p004a3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.C0404y0;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p014b4.C0513h;
import p021c5.C0562f;
import p028d3.C0722d;
import p029d4.C0726c;
import p037e4.C0748b;
import p043f2.C0823g;
import p046f5.C0832a;
import p062h5.C0966z;
import p087l.C1264i3;
import p087l.C1313s2;
import p138r4.C1762b;
import p138r4.C1791w;
import p152t3.C1957k;
import p160u4.C2015i;
import p160u4.C2018l;
import p166v3.C2043n;
import p192z4.C2307a;
import p192z4.C2313g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a3.b */
/* loaded from: classes.dex */
public final class C0045b implements Parcelable.ClassLoaderCreator {

    /* renamed from: a */
    public final /* synthetic */ int f88a;

    public /* synthetic */ C0045b(int i7) {
        this.f88a = i7;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f88a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0046c.f89d;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0404y0(parcel, classLoader);
            case 2:
                return new C0513h(parcel, classLoader);
            case 3:
                return new C0562f(parcel, classLoader);
            case 4:
                return new C0722d(parcel, classLoader);
            case 5:
                return new C0726c(parcel, classLoader);
            case 6:
                return new C0748b(parcel, classLoader);
            case 7:
                return new C0823g(parcel, classLoader);
            case 8:
                return new C0832a(parcel, classLoader);
            case 9:
                return new C0966z(parcel, classLoader);
            case 10:
                return new C1313s2(parcel, classLoader);
            case 11:
                return new C1264i3(parcel, classLoader);
            case 12:
                return new C1762b(parcel, classLoader);
            case 13:
                return new C1791w(parcel, classLoader);
            case 14:
                return new C1957k(parcel, classLoader);
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return new C2015i(parcel, classLoader);
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return new C2018l(parcel, classLoader);
            case 17:
                C2043n c2043n = new C2043n(parcel, classLoader);
                c2043n.f8091c = parcel.readInt();
                c2043n.f8092d = parcel.readInt();
                c2043n.f8093e = parcel.readParcelable(classLoader);
                return c2043n;
            case 18:
                return new C2307a(parcel, classLoader);
            default:
                return new C2313g(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f88a) {
            case 0:
                return new AbstractC0046c[i7];
            case 1:
                return new C0404y0[i7];
            case 2:
                return new C0513h[i7];
            case 3:
                return new C0562f[i7];
            case 4:
                return new C0722d[i7];
            case 5:
                return new C0726c[i7];
            case 6:
                return new C0748b[i7];
            case 7:
                return new C0823g[i7];
            case 8:
                return new C0832a[i7];
            case 9:
                return new C0966z[i7];
            case 10:
                return new C1313s2[i7];
            case 11:
                return new C1264i3[i7];
            case 12:
                return new C1762b[i7];
            case 13:
                return new C1791w[i7];
            case 14:
                return new C1957k[i7];
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return new C2015i[i7];
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return new C2018l[i7];
            case 17:
                return new C2043n[i7];
            case 18:
                return new C2307a[i7];
            default:
                return new C2313g[i7];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f88a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0046c.f89d;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0404y0(parcel, null);
            case 2:
                return new C0513h(parcel, null);
            case 3:
                return new C0562f(parcel, null);
            case 4:
                return new C0722d(parcel, null);
            case 5:
                return new C0726c(parcel, null);
            case 6:
                return new C0748b(parcel, null);
            case 7:
                return new C0823g(parcel, null);
            case 8:
                return new C0832a(parcel, null);
            case 9:
                return new C0966z(parcel, null);
            case 10:
                return new C1313s2(parcel, null);
            case 11:
                return new C1264i3(parcel, null);
            case 12:
                return new C1762b(parcel, null);
            case 13:
                return new C1791w(parcel, null);
            case 14:
                return new C1957k(parcel, null);
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return new C2015i(parcel, null);
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return new C2018l(parcel, null);
            case 17:
                C2043n c2043n = new C2043n(parcel, null);
                c2043n.f8091c = parcel.readInt();
                c2043n.f8092d = parcel.readInt();
                c2043n.f8093e = parcel.readParcelable(null);
                return c2043n;
            case 18:
                return new C2307a(parcel, null);
            default:
                return new C2313g(parcel, null);
        }
    }
}
