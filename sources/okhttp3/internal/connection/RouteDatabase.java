package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.Route;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class RouteDatabase {
    private final Set<Route> failedRoutes = new LinkedHashSet();

    public final synchronized void connected(Route route) {
        AbstractC2326h.m5099e("route", route);
        this.failedRoutes.remove(route);
    }

    public final synchronized void failed(Route route) {
        AbstractC2326h.m5099e("failedRoute", route);
        this.failedRoutes.add(route);
    }

    public final synchronized boolean shouldPostpone(Route route) {
        AbstractC2326h.m5099e("route", route);
        return this.failedRoutes.contains(route);
    }
}
