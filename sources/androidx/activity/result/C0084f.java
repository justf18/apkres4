package androidx.activity.result;

import java.util.HashMap;
import p016c.AbstractC0547b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.result.f */
/* loaded from: classes.dex */
public final class C0084f extends AbstractC0082d {

    /* renamed from: a */
    public final /* synthetic */ String f162a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0547b f163b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0087i f164c;

    public C0084f(AbstractC0087i abstractC0087i, String str, AbstractC0547b abstractC0547b) {
        this.f164c = abstractC0087i;
        this.f162a = str;
        this.f163b = abstractC0547b;
    }

    /* renamed from: a */
    public final void m171a(Object obj) throws Exception {
        AbstractC0087i abstractC0087i = this.f164c;
        HashMap map = abstractC0087i.f170b;
        String str = this.f162a;
        Integer num = (Integer) map.get(str);
        AbstractC0547b abstractC0547b = this.f163b;
        if (num != null) {
            abstractC0087i.f172d.add(str);
            try {
                abstractC0087i.mo158b(num.intValue(), abstractC0547b, obj);
                return;
            } catch (Exception e7) {
                abstractC0087i.f172d.remove(str);
                throw e7;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC0547b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }
}
