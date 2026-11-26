package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.C0080b;
import androidx.activity.result.C0088j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p016c.AbstractC0547b;
import p016c.C0546a;
import p075j2.AbstractC1121d;
import p093l5.C1381d;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1448n;
import p101m5.AbstractC1457w;
import p101m5.C1455u;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.b0 */
/* loaded from: classes.dex */
public final class C0250b0 extends AbstractC0547b {

    /* renamed from: a */
    public final /* synthetic */ int f1512a;

    public /* synthetic */ C0250b0(int i7) {
        this.f1512a = i7;
    }

    @Override // p016c.AbstractC0547b
    /* renamed from: a */
    public final Intent mo904a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f1512a) {
            case 0:
                C0088j c0088j = (C0088j) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = c0088j.f177d;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        c0088j = new C0088j(c0088j.f176c, null, c0088j.f178e, c0088j.f179f);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c0088j);
                if (AbstractC0258f0.m910z(2)) {
                    intent.toString();
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC2326h.m5099e("input", strArr);
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                AbstractC2326h.m5098d("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", intentPutExtra);
                return intentPutExtra;
            default:
                Intent intent3 = (Intent) obj;
                AbstractC2326h.m5099e("input", intent3);
                return intent3;
        }
    }

    @Override // p016c.AbstractC0547b
    /* renamed from: b */
    public C0546a mo905b(Context context, Object obj) {
        switch (this.f1512a) {
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC2326h.m5099e("input", strArr);
                if (strArr.length == 0) {
                    return new C0546a(C1455u.f6720c);
                }
                for (String str : strArr) {
                    if (AbstractC1121d.m2979a(context, str) != 0) {
                        return null;
                    }
                }
                int iM3550U = AbstractC1457w.m3550U(strArr.length);
                if (iM3550U < 16) {
                    iM3550U = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM3550U);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C0546a(linkedHashMap);
            default:
                return super.mo905b(context, obj);
        }
    }

    @Override // p016c.AbstractC0547b
    /* renamed from: c */
    public final Object mo906c(Intent intent, int i7) {
        switch (this.f1512a) {
            case 0:
                return new C0080b(intent, i7);
            case 1:
                if (i7 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i8 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i8 == 0));
                        }
                        ArrayList arrayListM3479e0 = AbstractC1444j.m3479e0(stringArrayExtra);
                        Iterator it = arrayListM3479e0.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList2 = new ArrayList(Math.min(AbstractC1448n.m3547Y(arrayListM3479e0), AbstractC1448n.m3547Y(arrayList)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList2.add(new C1381d(it.next(), it2.next()));
                        }
                        return AbstractC1457w.m3551V(arrayList2);
                    }
                }
                return C1455u.f6720c;
            default:
                return new C0080b(intent, i7);
        }
    }
}
