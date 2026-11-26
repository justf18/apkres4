package p129q2;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.p008ui.platform.C0191u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p012b2.C0482g0;
import p025d0.C0683m;
import p083k2.AbstractC1181b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q2.b */
/* loaded from: classes.dex */
public abstract class AbstractC1696b {

    /* renamed from: a */
    public static final C0191u f7306a = new C0191u(2);

    /* renamed from: a */
    public static C0683m m3969a(Context context, C0482g0 c0482g0) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Cursor cursorM3968a;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) c0482g0.f2674b;
        String str2 = (String) c0482g0.f2675c;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        C0191u c0191u = f7306a;
        Collections.sort(arrayList, c0191u);
        List listM3074j = (List) c0482g0.f2677e;
        if (listM3074j == null) {
            listM3074j = AbstractC1181b.m3074j(resources, 0);
        }
        int i7 = 0;
        loop1: while (true) {
            cursorM3968a = null;
            if (i7 >= listM3074j.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listM3074j.get(i7));
            Collections.sort(arrayList2, c0191u);
            if (arrayList.size() == arrayList2.size()) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    if (!Arrays.equals((byte[]) arrayList.get(i8), (byte[]) arrayList2.get(i8))) {
                        break;
                    }
                }
                break loop1;
            }
            i7++;
        }
        if (providerInfoResolveContentProvider == null) {
            return new C0683m(1, (C1701g[]) null);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str3).appendPath("file").build();
        try {
            cursorM3968a = AbstractC1695a.m3968a(context.getContentResolver(), uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{(String) c0482g0.f2676d}, null, null);
            if (cursorM3968a != null && cursorM3968a.getCount() > 0) {
                int columnIndex = cursorM3968a.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorM3968a.getColumnIndex("_id");
                int columnIndex3 = cursorM3968a.getColumnIndex("file_id");
                int columnIndex4 = cursorM3968a.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorM3968a.getColumnIndex("font_weight");
                int columnIndex6 = cursorM3968a.getColumnIndex("font_italic");
                while (cursorM3968a.moveToNext()) {
                    arrayList3.add(new C1701g(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorM3968a.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorM3968a.getLong(columnIndex3)), columnIndex4 != -1 ? cursorM3968a.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorM3968a.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorM3968a.getInt(columnIndex6) == 1, columnIndex != -1 ? cursorM3968a.getInt(columnIndex) : 0));
                }
            }
            if (cursorM3968a != null) {
                cursorM3968a.close();
            }
            return new C0683m(0, (C1701g[]) arrayList3.toArray(new C1701g[0]));
        } catch (Throwable th) {
            if (cursorM3968a != null) {
                cursorM3968a.close();
            }
            throw th;
        }
    }
}
