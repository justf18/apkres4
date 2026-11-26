package androidx.compose.p008ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.activity.C0066f;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p034e1.C0739a;
import p049g0.AbstractC0843g;
import p057h0.AbstractC0892d;
import p057h0.InterfaceC0890b;
import p093l5.C1386i;
import p107n3.C1501d;
import p107n3.InterfaceC1503f;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2253n;
import p187z.C2218b0;
import p187z.C2219b1;
import p187z.C2225d1;
import p187z.C2244k;
import p187z.C2250m;
import p187z.C2251m0;
import p187z.C2285x1;
import p187z.InterfaceC2247l;
import p187z.InterfaceC2263q0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC0192u0 {

    /* renamed from: a */
    public static final C2218b0 f926a = new C2218b0(C0168o0.f835d);

    /* renamed from: b */
    public static final C2285x1 f927b = new C2285x1(C0168o0.f836e);

    /* renamed from: c */
    public static final C2285x1 f928c = new C2285x1(C0168o0.f837f);

    /* renamed from: d */
    public static final C2285x1 f929d = new C2285x1(C0168o0.f838g);

    /* renamed from: e */
    public static final C2285x1 f930e = new C2285x1(C0168o0.f839h);

    /* renamed from: f */
    public static final C2285x1 f931f = new C2285x1(C0168o0.f840i);

    /* renamed from: a */
    public static final void m625a(AndroidComposeView androidComposeView, InterfaceC2212e interfaceC2212e, InterfaceC2247l interfaceC2247l, int i7) {
        LinkedHashMap linkedHashMap;
        boolean z6;
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(1396852028);
        Context context = androidComposeView.getContext();
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w = c2250m.m4954w();
        C2251m0 c2251m0 = C2244k.f9192a;
        if (objM4954w == c2251m0) {
            objM4954w = AbstractC2253n.m4979u(new Configuration(context.getResources().getConfiguration()));
            c2250m.m4929L(objM4954w);
        }
        c2250m.m4941j();
        InterfaceC2263q0 interfaceC2263q0 = (InterfaceC2263q0) objM4954w;
        c2250m.m4918A(-797338989, null, null);
        boolean zM4933b = c2250m.m4933b(interfaceC2263q0);
        Object objM4954w2 = c2250m.m4954w();
        if (zM4933b || objM4954w2 == c2251m0) {
            objM4954w2 = new C0172p0(0, interfaceC2263q0);
            c2250m.m4929L(objM4954w2);
        }
        c2250m.m4941j();
        androidComposeView.setConfigurationChangeObserver((InterfaceC2210c) objM4954w2);
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w3 = c2250m.m4954w();
        if (objM4954w3 == c2251m0) {
            objM4954w3 = new C0111b1();
            c2250m.m4929L(objM4954w3);
        }
        c2250m.m4941j();
        C0111b1 c0111b1 = (C0111b1) objM4954w3;
        C0167o viewTreeOwners = androidComposeView.getViewTreeOwners();
        if (viewTreeOwners == null) {
            throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
        }
        InterfaceC1503f interfaceC1503f = viewTreeOwners.f832b;
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w4 = c2250m.m4954w();
        if (objM4954w4 == c2251m0) {
            Object parent = androidComposeView.getParent();
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.view.View", parent);
            View view = (View) parent;
            Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
            String strValueOf = tag instanceof String ? (String) tag : null;
            if (strValueOf == null) {
                strValueOf = String.valueOf(view.getId());
            }
            String str = InterfaceC0890b.class.getSimpleName() + ':' + strValueOf;
            C1501d savedStateRegistry = interfaceC1503f.getSavedStateRegistry();
            Bundle bundleM3595a = savedStateRegistry.m3595a(str);
            if (bundleM3595a != null) {
                linkedHashMap = new LinkedHashMap();
                for (String str2 : bundleM3595a.keySet()) {
                    ArrayList parcelableArrayList = bundleM3595a.getParcelableArrayList(str2);
                    AbstractC2326h.m5097c("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }", parcelableArrayList);
                    linkedHashMap.put(str2, parcelableArrayList);
                }
            } else {
                linkedHashMap = null;
            }
            C2285x1 c2285x1 = AbstractC0892d.f5329a;
            C0170o2 c0170o2 = new C0170o2(linkedHashMap);
            try {
                savedStateRegistry.m3597c(str, new C0066f(1, c0170o2));
                z6 = true;
            } catch (IllegalArgumentException unused) {
                z6 = false;
            }
            C0153k1 c0153k1 = new C0153k1(c0170o2, new C0157l1(z6, savedStateRegistry, str));
            c2250m.m4929L(c0153k1);
            objM4954w4 = c0153k1;
        }
        c2250m.m4941j();
        C0153k1 c0153k12 = (C0153k1) objM4954w4;
        AbstractC2253n.m4961c(C1386i.f6605a, new C0172p0(1, c0153k12), c2250m);
        Configuration configuration = (Configuration) interfaceC2263q0.getValue();
        c2250m.m4918A(-485908294, null, null);
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w5 = c2250m.m4954w();
        if (objM4954w5 == c2251m0) {
            objM4954w5 = new C0739a();
            c2250m.m4929L(objM4954w5);
        }
        c2250m.m4941j();
        C0739a c0739a = (C0739a) objM4954w5;
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w6 = c2250m.m4954w();
        Object obj = objM4954w6;
        if (objM4954w6 == c2251m0) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            c2250m.m4929L(configuration2);
            obj = configuration2;
        }
        c2250m.m4941j();
        Configuration configuration3 = (Configuration) obj;
        c2250m.m4918A(-492369756, null, null);
        Object objM4954w7 = c2250m.m4954w();
        if (objM4954w7 == c2251m0) {
            objM4954w7 = new ComponentCallbacks2C0188t0(configuration3, c0739a);
            c2250m.m4929L(objM4954w7);
        }
        c2250m.m4941j();
        AbstractC2253n.m4961c(c0739a, new C0128e3(1, context, (ComponentCallbacks2C0188t0) objM4954w7), c2250m);
        c2250m.m4941j();
        AbstractC2253n.m4960b(new C2219b1[]{f926a.m4885a((Configuration) interfaceC2263q0.getValue()), f927b.m4885a(context), f929d.m4885a(viewTreeOwners.f831a), f930e.m4885a(interfaceC1503f), AbstractC0892d.f5329a.m4885a(c0153k12), f931f.m4885a(androidComposeView.getView()), f928c.m4885a(c0739a)}, AbstractC0843g.m2530b(c2250m, 1471621628, new C0180r0(androidComposeView, c0111b1, interfaceC2212e)), c2250m, 56);
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C0123d3(androidComposeView, interfaceC2212e, i7);
        }
    }

    /* renamed from: b */
    public static final void m626b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
