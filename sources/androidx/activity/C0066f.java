package androidx.activity;

import android.os.Bundle;
import androidx.compose.p008ui.platform.AbstractC0148j0;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.lifecycle.C0309h0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p101m5.AbstractC1457w;
import p101m5.C1442h;
import p107n3.InterfaceC1500c;
import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C0066f implements InterfaceC1500c {

    /* renamed from: a */
    public final /* synthetic */ int f136a;

    /* renamed from: b */
    public final /* synthetic */ Object f137b;

    public /* synthetic */ C0066f(int i7, Object obj) {
        this.f136a = i7;
        this.f137b = obj;
    }

    @Override // p107n3.InterfaceC1500c
    /* renamed from: a */
    public final Bundle mo139a() {
        switch (this.f136a) {
            case 0:
                return ComponentActivity.m128b((ComponentActivity) this.f137b);
            case 1:
                C0170o2 c0170o2 = (C0170o2) this.f137b;
                LinkedHashMap linkedHashMapM3552W = AbstractC1457w.m3552W((LinkedHashMap) c0170o2.f862d);
                for (Map.Entry entry : ((LinkedHashMap) c0170o2.f863e).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (list.size() == 1) {
                        Object objInvoke = ((InterfaceC2208a) list.get(0)).invoke();
                        if (objInvoke == null) {
                            continue;
                        } else {
                            if (!AbstractC0148j0.m453b(objInvoke)) {
                                throw new IllegalStateException("item can't be saved");
                            }
                            Object[] objArr = {objInvoke};
                            linkedHashMapM3552W.put(str, objArr.length == 0 ? new ArrayList() : new ArrayList(new C1442h(objArr, true)));
                        }
                    } else {
                        int size = list.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i7 = 0; i7 < size; i7++) {
                            Object objInvoke2 = ((InterfaceC2208a) list.get(i7)).invoke();
                            if (objInvoke2 != null && !AbstractC0148j0.m453b(objInvoke2)) {
                                throw new IllegalStateException("item can't be saved");
                            }
                            arrayList.add(objInvoke2);
                        }
                        linkedHashMapM3552W.put(str, arrayList);
                    }
                }
                Bundle bundle = new Bundle();
                for (Map.Entry entry2 : linkedHashMapM3552W.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    List list2 = (List) entry2.getValue();
                    bundle.putParcelableArrayList(str2, list2 instanceof ArrayList ? (ArrayList) list2 : new ArrayList<>(list2));
                }
                return bundle;
            default:
                return C0309h0.m1026a((C0309h0) this.f137b);
        }
    }
}
