package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import p145s3.AbstractC1844a;
import p145s3.C1845b;
import p145s3.InterfaceC1846c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC1844a abstractC1844a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC1846c interfaceC1846cM4201g = remoteActionCompat.f1301a;
        boolean z6 = true;
        if (abstractC1844a.mo4199e(1)) {
            interfaceC1846cM4201g = abstractC1844a.m4201g();
        }
        remoteActionCompat.f1301a = (IconCompat) interfaceC1846cM4201g;
        CharSequence charSequence = remoteActionCompat.f1302b;
        if (abstractC1844a.mo4199e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C1845b) abstractC1844a).f7773e);
        }
        remoteActionCompat.f1302b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1303c;
        if (abstractC1844a.mo4199e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C1845b) abstractC1844a).f7773e);
        }
        remoteActionCompat.f1303c = charSequence2;
        remoteActionCompat.f1304d = (PendingIntent) abstractC1844a.m4200f(remoteActionCompat.f1304d, 4);
        boolean z7 = remoteActionCompat.f1305e;
        if (abstractC1844a.mo4199e(5)) {
            z7 = ((C1845b) abstractC1844a).f7773e.readInt() != 0;
        }
        remoteActionCompat.f1305e = z7;
        boolean z8 = remoteActionCompat.f1306f;
        if (!abstractC1844a.mo4199e(6)) {
            z6 = z8;
        } else if (((C1845b) abstractC1844a).f7773e.readInt() == 0) {
            z6 = false;
        }
        remoteActionCompat.f1306f = z6;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC1844a abstractC1844a) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        abstractC1844a.getClass();
        IconCompat iconCompat = remoteActionCompat.f1301a;
        abstractC1844a.mo4202h(1);
        abstractC1844a.m4203i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1302b;
        abstractC1844a.mo4202h(2);
        Parcel parcel = ((C1845b) abstractC1844a).f7773e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1303c;
        abstractC1844a.mo4202h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1304d;
        abstractC1844a.mo4202h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z6 = remoteActionCompat.f1305e;
        abstractC1844a.mo4202h(5);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = remoteActionCompat.f1306f;
        abstractC1844a.mo4202h(6);
        parcel.writeInt(z7 ? 1 : 0);
    }
}
