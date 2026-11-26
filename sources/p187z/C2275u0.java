package p187z;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.u0 */
/* loaded from: classes.dex */
public final class C2275u0 implements Parcelable.ClassLoaderCreator {
    /* renamed from: a */
    public static C2278v0 m5055a(Parcel parcel, ClassLoader classLoader) {
        C2251m0 c2251m0;
        if (classLoader == null) {
            classLoader = C2275u0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i7 = parcel.readInt();
        if (i7 == 0) {
            c2251m0 = C2251m0.f9239e;
        } else if (i7 == 1) {
            c2251m0 = C2251m0.f9241g;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException(AbstractC2233g0.m4894a("Unsupported MutableState policy ", i7, " was restored"));
            }
            c2251m0 = C2251m0.f9240f;
        }
        return new C2278v0(value, c2251m0);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return m5055a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new C2278v0[i7];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return m5055a(parcel, null);
    }
}
