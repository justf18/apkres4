package com.google.android.material.datepicker;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import p040f.C0771g;
import p072j.AbstractC1085b;
import p080k.C1159o;
import p087l.C1249f3;
import p138r4.C1781m;
import p138r4.C1789u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.datepicker.l */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0588l implements View.OnClickListener {

    /* renamed from: c */
    public final /* synthetic */ int f3398c;

    /* renamed from: d */
    public final /* synthetic */ Object f3399d;

    public /* synthetic */ ViewOnClickListenerC0588l(int i7, Object obj) {
        this.f3398c = i7;
        this.f3399d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f3398c) {
            case 0:
                C0589m c0589m = (C0589m) this.f3399d;
                int i7 = c0589m.f3403X;
                if (i7 != 2) {
                    if (i7 == 1) {
                        c0589m.m1938z(2);
                        break;
                    }
                } else {
                    c0589m.m1938z(1);
                    break;
                }
                break;
            case 1:
                C0771g c0771g = (C0771g) this.f3399d;
                Message messageObtain = (view != c0771g.f4878i || (message3 = c0771g.f4880k) == null) ? (view != c0771g.f4881l || (message2 = c0771g.f4883n) == null) ? (view != c0771g.f4884o || (message = c0771g.f4886q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                c0771g.f4868F.obtainMessage(1, c0771g.f4871b).sendToTarget();
                break;
            case 2:
                ((AbstractC1085b) this.f3399d).mo2356a();
                break;
            case 3:
                C1249f3 c1249f3 = ((Toolbar) this.f3399d).f508O;
                C1159o c1159o = c1249f3 == null ? null : c1249f3.f6246d;
                if (c1159o != null) {
                    c1159o.collapseActionView();
                    break;
                }
                break;
            case 4:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                C1789u c1789u = (C1789u) this.f3399d;
                C1781m c1781m = c1789u.f7659g;
                boolean z6 = true;
                if (c1781m != null) {
                    c1781m.f7643c = true;
                }
                C1159o itemData = navigationMenuItemView.getItemData();
                boolean zM3034q = c1789u.f7657e.m3034q(itemData, c1789u, 0);
                if (itemData != null && itemData.isCheckable() && zM3034q) {
                    c1789u.f7659g.m4098b(itemData);
                } else {
                    z6 = false;
                }
                C1781m c1781m2 = c1789u.f7659g;
                if (c1781m2 != null) {
                    c1781m2.f7643c = false;
                }
                if (z6) {
                    c1789u.mo2999j(false);
                    break;
                }
                break;
            default:
                C1159o itemData2 = ((NavigationBarItemView) view).getItemData();
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) this.f3399d;
                if (!navigationBarMenuView.f3620G.m3034q(itemData2, navigationBarMenuView.f3619F, 0)) {
                    itemData2.setChecked(true);
                    break;
                }
                break;
        }
    }
}
