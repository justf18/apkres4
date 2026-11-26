package com.sekolah.cbt;

import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import p000a.AbstractC0000a;
import p101m5.AbstractC1447m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.sekolah.cbt.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC0644g0 {

    /* renamed from: a */
    public static final List f4211a;

    /* renamed from: b */
    public static final List f4212b;

    static {
        ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint = new ServerConfig$SupabaseEndpoint("https://vztlpnuzoatqfufhahxc.supabase.co", "sb_publishable_uQ5DBKhfiPupfH6U9Mat-A_T9Dvz67s");
        ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint2 = new ServerConfig$SupabaseEndpoint("https://ddarscvwzzfosjrvcxfj.supabase.co", "sb_publishable_E2tTQ18Vv9Dhlh1vGWBsSw_r9beO-7h");
        ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint3 = new ServerConfig$SupabaseEndpoint("https://vgatmagwhgwvqxsnlwmw.supabase.co", "sb_publishable_5L8wMYxeuVkO-bXqeoOCaQ_oxQfRzHF");
        f4211a = AbstractC1447m.m3544V("Kelas X", "Kelas XI", "Kelas XII");
        f4212b = AbstractC1447m.m3544V(serverConfig$SupabaseEndpoint, serverConfig$SupabaseEndpoint2, serverConfig$SupabaseEndpoint3);
    }

    /* renamed from: a */
    public static ServerConfig$SupabaseEndpoint m2184a(AppCompatActivity appCompatActivity) {
        return m2185b(appCompatActivity.getSharedPreferences("CBT_USER_DATA", 0).getInt("TINGKAT_INDEX", 0));
    }

    /* renamed from: b */
    public static ServerConfig$SupabaseEndpoint m2185b(int i7) {
        return (ServerConfig$SupabaseEndpoint) f4212b.get(AbstractC0000a.m33r(i7, 0, r0.size() - 1));
    }
}
