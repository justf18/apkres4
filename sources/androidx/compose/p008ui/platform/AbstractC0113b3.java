package androidx.compose.p008ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.sekolah.cbt.R;
import java.util.LinkedHashMap;
import p001a0.C0001a;
import p071i6.AbstractC1023b0;
import p071i6.C1036f1;
import p086k6.AbstractC1210i;
import p086k6.C1203b;
import p094l6.AbstractC1412t;
import p094l6.C1389a0;
import p094l6.InterfaceC1391b0;
import p110n6.AbstractC1520n;
import p110n6.C1510d;
import p121p1.AbstractC1593j;
import p125p6.C1644d;
import p187z.AbstractC2259p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.b3 */
/* loaded from: classes.dex */
public abstract class AbstractC0113b3 {

    /* renamed from: a */
    public static final LinkedHashMap f738a = new LinkedHashMap();

    /* renamed from: a */
    public static final InterfaceC1391b0 m374a(Context context) {
        InterfaceC1391b0 interfaceC1391b0;
        LinkedHashMap linkedHashMap = f738a;
        synchronized (linkedHashMap) {
            try {
                Object objM3403e = linkedHashMap.get(context);
                if (objM3403e == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C1203b c1203bM3120a = AbstractC1210i.m3120a(-1, 0, 6);
                    C0001a c0001a = new C0001a(new C0214z2(contentResolver, uriFor, new C0108a3(c1203bM3120a, AbstractC1593j.m3780m(Looper.getMainLooper())), c1203bM3120a, context, null));
                    C1036f1 c1036f1 = new C1036f1(null);
                    C1644d c1644d = AbstractC1023b0.f5694a;
                    objM3403e = AbstractC1412t.m3403e(c0001a, new C1510d(AbstractC1593j.m3766Z(c1036f1, AbstractC1520n.f6880a)), new C1389a0(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objM3403e);
                }
                interfaceC1391b0 = (InterfaceC1391b0) objM3403e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1391b0;
    }

    /* renamed from: b */
    public static final AbstractC2259p m375b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC2259p) {
            return (AbstractC2259p) tag;
        }
        return null;
    }
}
