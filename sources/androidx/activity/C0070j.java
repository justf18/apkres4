package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.AbstractC0087i;
import androidx.activity.result.C0088j;
import p016c.AbstractC0547b;
import p016c.C0546a;
import p059h2.AbstractC0906a;
import p059h2.AbstractC0918g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.j */
/* loaded from: classes.dex */
public final class C0070j extends AbstractC0087i {

    /* renamed from: h */
    public final /* synthetic */ ComponentActivity f143h;

    public C0070j(ComponentActivity componentActivity) {
        this.f143h = componentActivity;
    }

    @Override // androidx.activity.result.AbstractC0087i
    /* renamed from: b */
    public final void mo158b(int i7, AbstractC0547b abstractC0547b, Object obj) {
        Bundle bundleExtra;
        int i8;
        ComponentActivity componentActivity = this.f143h;
        C0546a c0546aMo905b = abstractC0547b.mo905b(componentActivity, obj);
        if (c0546aMo905b != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0069i(this, i7, c0546aMo905b, 0));
            return;
        }
        Intent intentMo904a = abstractC0547b.mo904a(componentActivity, obj);
        if (intentMo904a.getExtras() != null && intentMo904a.getExtras().getClassLoader() == null) {
            intentMo904a.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (intentMo904a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentMo904a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentMo904a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo904a.getAction())) {
            String[] stringArrayExtra = intentMo904a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0918g.m2597d(componentActivity, stringArrayExtra, i7);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo904a.getAction())) {
            AbstractC0906a.m2571b(componentActivity, intentMo904a, i7, bundle);
            return;
        }
        C0088j c0088j = (C0088j) intentMo904a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            i8 = i7;
        } catch (IntentSender.SendIntentException e7) {
            e = e7;
            i8 = i7;
        }
        try {
            AbstractC0906a.m2572c(componentActivity, c0088j.f176c, i8, c0088j.f177d, c0088j.f178e, c0088j.f179f, 0, bundle);
        } catch (IntentSender.SendIntentException e8) {
            e = e8;
            new Handler(Looper.getMainLooper()).post(new RunnableC0069i(this, i8, e, 1));
        }
    }
}
