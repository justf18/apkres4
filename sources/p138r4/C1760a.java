package p138r4;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p069i4.C1013f;
import p069i4.InterfaceC1016i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.a */
/* loaded from: classes.dex */
public final class C1760a {

    /* renamed from: a */
    public final HashMap f7534a = new HashMap();

    /* renamed from: b */
    public final HashSet f7535b = new HashSet();

    /* renamed from: c */
    public C1013f f7536c;

    /* renamed from: d */
    public boolean f7537d;

    /* renamed from: e */
    public boolean f7538e;

    /* renamed from: a */
    public final boolean m4051a(InterfaceC1774h interfaceC1774h) {
        int id = interfaceC1774h.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f7535b;
        if (hashSet.contains(numValueOf)) {
            return false;
        }
        InterfaceC1774h interfaceC1774h2 = (InterfaceC1774h) this.f7534a.get(Integer.valueOf(m4053c()));
        if (interfaceC1774h2 != null) {
            m4055e(interfaceC1774h2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!interfaceC1774h.isChecked()) {
            interfaceC1774h.setChecked(true);
        }
        return zAdd;
    }

    /* renamed from: b */
    public final ArrayList m4052b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet(this.f7535b);
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if ((childAt instanceof InterfaceC1774h) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final int m4053c() {
        if (!this.f7537d) {
            return -1;
        }
        HashSet hashSet = this.f7535b;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    /* renamed from: d */
    public final void m4054d() {
        C1013f c1013f = this.f7536c;
        if (c1013f != null) {
            new HashSet(this.f7535b);
            ChipGroup chipGroup = c1013f.f5686a;
            InterfaceC1016i interfaceC1016i = chipGroup.f3358i;
            if (interfaceC1016i != null) {
                chipGroup.f3359j.m4052b(chipGroup);
                ChipGroup chipGroup2 = ((C1013f) interfaceC1016i).f5686a;
                if (chipGroup2.f3359j.f7537d) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    /* renamed from: e */
    public final boolean m4055e(InterfaceC1774h interfaceC1774h, boolean z6) {
        int id = interfaceC1774h.getId();
        Integer numValueOf = Integer.valueOf(id);
        HashSet hashSet = this.f7535b;
        if (!hashSet.contains(numValueOf)) {
            return false;
        }
        if (z6 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            interfaceC1774h.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (interfaceC1774h.isChecked()) {
            interfaceC1774h.setChecked(false);
        }
        return zRemove;
    }
}
