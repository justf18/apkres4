package com.sekolah.cbt;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ServerConfig$SupabaseEndpoint {
    public static final int $stable = 0;
    private final String anonKey;
    private final String url;

    public ServerConfig$SupabaseEndpoint(String str, String str2) {
        AbstractC2326h.m5099e("url", str);
        AbstractC2326h.m5099e("anonKey", str2);
        this.url = str;
        this.anonKey = str2;
    }

    public static /* synthetic */ ServerConfig$SupabaseEndpoint copy$default(ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = serverConfig$SupabaseEndpoint.url;
        }
        if ((i7 & 2) != 0) {
            str2 = serverConfig$SupabaseEndpoint.anonKey;
        }
        return serverConfig$SupabaseEndpoint.copy(str, str2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.anonKey;
    }

    public final ServerConfig$SupabaseEndpoint copy(String str, String str2) {
        AbstractC2326h.m5099e("url", str);
        AbstractC2326h.m5099e("anonKey", str2);
        return new ServerConfig$SupabaseEndpoint(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerConfig$SupabaseEndpoint)) {
            return false;
        }
        ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint = (ServerConfig$SupabaseEndpoint) obj;
        return AbstractC2326h.m5095a(this.url, serverConfig$SupabaseEndpoint.url) && AbstractC2326h.m5095a(this.anonKey, serverConfig$SupabaseEndpoint.anonKey);
    }

    public final String getAnonKey() {
        return this.anonKey;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.anonKey.hashCode() + (this.url.hashCode() * 31);
    }

    public String toString() {
        return "SupabaseEndpoint(url=" + this.url + ", anonKey=" + this.anonKey + ")";
    }
}
