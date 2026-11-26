package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C0249b;
import androidx.fragment.app.C0252c0;
import androidx.fragment.app.C0262h0;
import androidx.fragment.app.C0268k0;
import androidx.fragment.app.C0274n0;
import androidx.recyclerview.widget.C0372k1;
import androidx.recyclerview.widget.C0375l1;
import androidx.recyclerview.widget.C0401x;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.material.datepicker.C0577b;
import com.google.android.material.datepicker.C0580d;
import com.google.android.material.datepicker.C0594r;
import java.util.ArrayList;
import java.util.Locale;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p030d5.C0730b;
import p030d5.C0733e;
import p061h4.C0940a;
import p087l.C1265j;
import p087l.C1271k0;
import p138r4.C1791w;
import p160u4.C2011e;
import p177x2.C2145l;
import p191z3.C2305b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.result.a */
/* loaded from: classes.dex */
public final class C0079a implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f159a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f159a) {
            case 0:
                return new C0080b(parcel);
            case 1:
                AbstractC2326h.m5099e("inParcel", parcel);
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC2326h.m5096b(parcelable);
                return new C0088j((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 2:
                return new C0249b(parcel);
            case 3:
                C0252c0 c0252c0 = new C0252c0();
                c0252c0.f1518c = parcel.readString();
                c0252c0.f1519d = parcel.readInt();
                return c0252c0;
            case 4:
                C0262h0 c0262h0 = new C0262h0();
                c0262h0.f1569g = null;
                c0262h0.f1570h = new ArrayList();
                c0262h0.f1571i = new ArrayList();
                c0262h0.f1565c = parcel.createTypedArrayList(C0268k0.CREATOR);
                c0262h0.f1566d = parcel.createStringArrayList();
                c0262h0.f1567e = (C0249b[]) parcel.createTypedArray(C0249b.CREATOR);
                c0262h0.f1568f = parcel.readInt();
                c0262h0.f1569g = parcel.readString();
                c0262h0.f1570h = parcel.createStringArrayList();
                c0262h0.f1571i = parcel.createTypedArrayList(Bundle.CREATOR);
                c0262h0.f1572j = parcel.createTypedArrayList(C0252c0.CREATOR);
                return c0262h0;
            case 5:
                return new C0268k0(parcel);
            case 6:
                C0274n0 c0274n0 = new C0274n0(parcel);
                c0274n0.f1622c = parcel.readString();
                return c0274n0;
            case 7:
                C0401x c0401x = new C0401x();
                c0401x.f2193c = parcel.readInt();
                c0401x.f2194d = parcel.readInt();
                c0401x.f2195e = parcel.readInt() == 1;
                return c0401x;
            case 8:
                C0372k1 c0372k1 = new C0372k1();
                c0372k1.f2039c = parcel.readInt();
                c0372k1.f2040d = parcel.readInt();
                c0372k1.f2042f = parcel.readInt() == 1;
                int i7 = parcel.readInt();
                if (i7 > 0) {
                    int[] iArr = new int[i7];
                    c0372k1.f2041e = iArr;
                    parcel.readIntArray(iArr);
                }
                return c0372k1;
            case 9:
                C0375l1 c0375l1 = new C0375l1();
                c0375l1.f2050c = parcel.readInt();
                c0375l1.f2051d = parcel.readInt();
                int i8 = parcel.readInt();
                c0375l1.f2052e = i8;
                if (i8 > 0) {
                    int[] iArr2 = new int[i8];
                    c0375l1.f2053f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i9 = parcel.readInt();
                c0375l1.f2054g = i9;
                if (i9 > 0) {
                    int[] iArr3 = new int[i9];
                    c0375l1.f2055h = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c0375l1.f2057j = parcel.readInt() == 1;
                c0375l1.f2058k = parcel.readInt() == 1;
                c0375l1.f2059l = parcel.readInt() == 1;
                c0375l1.f2056i = parcel.readArrayList(C0372k1.class.getClassLoader());
                return c0375l1;
            case 10:
                return new C0577b((C0594r) parcel.readParcelable(C0594r.class.getClassLoader()), (C0594r) parcel.readParcelable(C0594r.class.getClassLoader()), (C0580d) parcel.readParcelable(C0580d.class.getClassLoader()), (C0594r) parcel.readParcelable(C0594r.class.getClassLoader()), parcel.readInt());
            case 11:
                return new C0580d(parcel.readLong());
            case 12:
                return C0594r.m1942a(parcel.readInt(), parcel.readInt());
            case 13:
                C0730b c0730b = new C0730b(parcel);
                c0730b.f4643c = parcel.readFloat();
                c0730b.f4644d = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                c0730b.f4645e = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                c0730b.f4646f = parcel.readFloat();
                c0730b.f4647g = parcel.createBooleanArray()[0];
                return c0730b;
            case 14:
                return new C0733e(parcel);
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                C0940a c0940a = new C0940a(parcel);
                c0940a.f5391c = ((Integer) parcel.readValue(C0940a.class.getClassLoader())).intValue();
                return c0940a;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                C1265j c1265j = new C1265j();
                c1265j.f6284c = parcel.readInt();
                return c1265j;
            case 17:
                C1271k0 c1271k0 = new C1271k0(parcel);
                c1271k0.f6322c = parcel.readByte() != 0;
                return c1271k0;
            case 18:
                return new ParcelImpl(parcel);
            case 19:
                C2011e c2011e = new C2011e();
                c2011e.f8004c = parcel.readInt();
                c2011e.f8005d = (C1791w) parcel.readParcelable(C2011e.class.getClassLoader());
                return c2011e;
            case 20:
                C2145l c2145l = new C2145l(parcel);
                c2145l.f8723c = parcel.readInt();
                return c2145l;
            default:
                C2305b c2305b = new C2305b();
                c2305b.f9401k = 255;
                c2305b.f9403m = -2;
                c2305b.f9404n = -2;
                c2305b.f9405o = -2;
                c2305b.f9412v = Boolean.TRUE;
                c2305b.f9393c = parcel.readInt();
                c2305b.f9394d = (Integer) parcel.readSerializable();
                c2305b.f9395e = (Integer) parcel.readSerializable();
                c2305b.f9396f = (Integer) parcel.readSerializable();
                c2305b.f9397g = (Integer) parcel.readSerializable();
                c2305b.f9398h = (Integer) parcel.readSerializable();
                c2305b.f9399i = (Integer) parcel.readSerializable();
                c2305b.f9400j = (Integer) parcel.readSerializable();
                c2305b.f9401k = parcel.readInt();
                c2305b.f9402l = parcel.readString();
                c2305b.f9403m = parcel.readInt();
                c2305b.f9404n = parcel.readInt();
                c2305b.f9405o = parcel.readInt();
                c2305b.f9407q = parcel.readString();
                c2305b.f9408r = parcel.readString();
                c2305b.f9409s = parcel.readInt();
                c2305b.f9411u = (Integer) parcel.readSerializable();
                c2305b.f9413w = (Integer) parcel.readSerializable();
                c2305b.f9414x = (Integer) parcel.readSerializable();
                c2305b.f9415y = (Integer) parcel.readSerializable();
                c2305b.f9416z = (Integer) parcel.readSerializable();
                c2305b.f9387A = (Integer) parcel.readSerializable();
                c2305b.f9388B = (Integer) parcel.readSerializable();
                c2305b.f9391E = (Integer) parcel.readSerializable();
                c2305b.f9389C = (Integer) parcel.readSerializable();
                c2305b.f9390D = (Integer) parcel.readSerializable();
                c2305b.f9412v = (Boolean) parcel.readSerializable();
                c2305b.f9406p = (Locale) parcel.readSerializable();
                c2305b.f9392F = (Boolean) parcel.readSerializable();
                return c2305b;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f159a) {
            case 0:
                return new C0080b[i7];
            case 1:
                return new C0088j[i7];
            case 2:
                return new C0249b[i7];
            case 3:
                return new C0252c0[i7];
            case 4:
                return new C0262h0[i7];
            case 5:
                return new C0268k0[i7];
            case 6:
                return new C0274n0[i7];
            case 7:
                return new C0401x[i7];
            case 8:
                return new C0372k1[i7];
            case 9:
                return new C0375l1[i7];
            case 10:
                return new C0577b[i7];
            case 11:
                return new C0580d[i7];
            case 12:
                return new C0594r[i7];
            case 13:
                return new C0730b[i7];
            case 14:
                return new C0733e[i7];
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return new C0940a[i7];
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return new C1265j[i7];
            case 17:
                return new C1271k0[i7];
            case 18:
                return new ParcelImpl[i7];
            case 19:
                return new C2011e[i7];
            case 20:
                return new C2145l[i7];
            default:
                return new C2305b[i7];
        }
    }
}
