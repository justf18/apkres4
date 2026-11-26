package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p098m2.AbstractC1430d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f1308k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public Object f1310b;

    /* renamed from: j */
    public String f1318j;

    /* renamed from: a */
    public int f1309a = -1;

    /* renamed from: c */
    public byte[] f1311c = null;

    /* renamed from: d */
    public Parcelable f1312d = null;

    /* renamed from: e */
    public int f1313e = 0;

    /* renamed from: f */
    public int f1314f = 0;

    /* renamed from: g */
    public ColorStateList f1315g = null;

    /* renamed from: h */
    public PorterDuff.Mode f1316h = f1308k;

    /* renamed from: i */
    public String f1317i = null;

    public final String toString() {
        String str;
        int iIntValue;
        if (this.f1309a == -1) {
            return String.valueOf(this.f1310b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1309a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1309a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1310b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1310b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1318j);
                sb.append(" id=");
                int i7 = this.f1309a;
                if (i7 == -1) {
                    int i8 = Build.VERSION.SDK_INT;
                    Object obj = this.f1310b;
                    if (i8 >= 28) {
                        iIntValue = AbstractC1430d.m3428a(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f1313e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iIntValue)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1313e);
                if (this.f1314f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1314f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1310b);
                break;
        }
        if (this.f1315g != null) {
            sb.append(" tint=");
            sb.append(this.f1315g);
        }
        if (this.f1316h != f1308k) {
            sb.append(" mode=");
            sb.append(this.f1316h);
        }
        sb.append(")");
        return sb.toString();
    }
}
