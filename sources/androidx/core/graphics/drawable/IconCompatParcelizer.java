package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p145s3.AbstractC1844a;
import p145s3.C1845b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC1844a abstractC1844a) {
        IconCompat iconCompat = new IconCompat();
        int i7 = iconCompat.f1309a;
        if (abstractC1844a.mo4199e(1)) {
            i7 = ((C1845b) abstractC1844a).f7773e.readInt();
        }
        iconCompat.f1309a = i7;
        byte[] bArr = iconCompat.f1311c;
        if (abstractC1844a.mo4199e(2)) {
            Parcel parcel = ((C1845b) abstractC1844a).f7773e;
            int i8 = parcel.readInt();
            if (i8 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i8];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1311c = bArr;
        iconCompat.f1312d = abstractC1844a.m4200f(iconCompat.f1312d, 3);
        int i9 = iconCompat.f1313e;
        if (abstractC1844a.mo4199e(4)) {
            i9 = ((C1845b) abstractC1844a).f7773e.readInt();
        }
        iconCompat.f1313e = i9;
        int i10 = iconCompat.f1314f;
        if (abstractC1844a.mo4199e(5)) {
            i10 = ((C1845b) abstractC1844a).f7773e.readInt();
        }
        iconCompat.f1314f = i10;
        iconCompat.f1315g = (ColorStateList) abstractC1844a.m4200f(iconCompat.f1315g, 6);
        String string = iconCompat.f1317i;
        if (abstractC1844a.mo4199e(7)) {
            string = ((C1845b) abstractC1844a).f7773e.readString();
        }
        iconCompat.f1317i = string;
        String string2 = iconCompat.f1318j;
        if (abstractC1844a.mo4199e(8)) {
            string2 = ((C1845b) abstractC1844a).f7773e.readString();
        }
        iconCompat.f1318j = string2;
        iconCompat.f1316h = PorterDuff.Mode.valueOf(iconCompat.f1317i);
        switch (iconCompat.f1309a) {
            case -1:
                Parcelable parcelable = iconCompat.f1312d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1310b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f1312d;
                if (parcelable2 != null) {
                    iconCompat.f1310b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1311c;
                iconCompat.f1310b = bArr3;
                iconCompat.f1309a = 3;
                iconCompat.f1313e = 0;
                iconCompat.f1314f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1311c, Charset.forName("UTF-16"));
                iconCompat.f1310b = str;
                if (iconCompat.f1309a == 2 && iconCompat.f1318j == null) {
                    iconCompat.f1318j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1310b = iconCompat.f1311c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC1844a abstractC1844a) {
        abstractC1844a.getClass();
        iconCompat.f1317i = iconCompat.f1316h.name();
        switch (iconCompat.f1309a) {
            case -1:
                iconCompat.f1312d = (Parcelable) iconCompat.f1310b;
                break;
            case 1:
            case 5:
                iconCompat.f1312d = (Parcelable) iconCompat.f1310b;
                break;
            case 2:
                iconCompat.f1311c = ((String) iconCompat.f1310b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1311c = (byte[]) iconCompat.f1310b;
                break;
            case 4:
            case 6:
                iconCompat.f1311c = iconCompat.f1310b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i7 = iconCompat.f1309a;
        if (-1 != i7) {
            abstractC1844a.mo4202h(1);
            ((C1845b) abstractC1844a).f7773e.writeInt(i7);
        }
        byte[] bArr = iconCompat.f1311c;
        if (bArr != null) {
            abstractC1844a.mo4202h(2);
            Parcel parcel = ((C1845b) abstractC1844a).f7773e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1312d;
        if (parcelable != null) {
            abstractC1844a.mo4202h(3);
            ((C1845b) abstractC1844a).f7773e.writeParcelable(parcelable, 0);
        }
        int i8 = iconCompat.f1313e;
        if (i8 != 0) {
            abstractC1844a.mo4202h(4);
            ((C1845b) abstractC1844a).f7773e.writeInt(i8);
        }
        int i9 = iconCompat.f1314f;
        if (i9 != 0) {
            abstractC1844a.mo4202h(5);
            ((C1845b) abstractC1844a).f7773e.writeInt(i9);
        }
        ColorStateList colorStateList = iconCompat.f1315g;
        if (colorStateList != null) {
            abstractC1844a.mo4202h(6);
            ((C1845b) abstractC1844a).f7773e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1317i;
        if (str != null) {
            abstractC1844a.mo4202h(7);
            ((C1845b) abstractC1844a).f7773e.writeString(str);
        }
        String str2 = iconCompat.f1318j;
        if (str2 != null) {
            abstractC1844a.mo4202h(8);
            ((C1845b) abstractC1844a).f7773e.writeString(str2);
        }
    }
}
