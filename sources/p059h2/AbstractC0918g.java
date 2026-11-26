package p059h2;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import androidx.activity.AbstractC0068h;
import java.util.Arrays;
import java.util.HashSet;
import p075j2.AbstractC1121d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.g */
/* loaded from: classes.dex */
public abstract class AbstractC0918g extends AbstractC1121d {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m2597d(Activity activity, String[] strArr, int i7) {
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < strArr.length; i8++) {
            if (TextUtils.isEmpty(strArr[i8])) {
                throw new IllegalArgumentException(AbstractC0068h.m152l(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i8], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i8));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i9 = 0;
            for (int i10 = 0; i10 < strArr.length; i10++) {
                if (!hashSet.contains(Integer.valueOf(i10))) {
                    strArr2[i9] = strArr[i10];
                    i9++;
                }
            }
        }
        if (activity instanceof InterfaceC0916f) {
            ((InterfaceC0916f) activity).validateRequestPermissionsRequestCode(i7);
        }
        AbstractC0910c.m2590b(activity, strArr, i7);
    }
}
