package okhttp3;

import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public interface Interceptor {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public interface Chain {
        Call call();

        int connectTimeoutMillis();

        Connection connection();

        Response proceed(Request request);

        int readTimeoutMillis();

        Request request();

        Chain withConnectTimeout(int i7, TimeUnit timeUnit);

        Chain withReadTimeout(int i7, TimeUnit timeUnit);

        Chain withWriteTimeout(int i7, TimeUnit timeUnit);

        int writeTimeoutMillis();
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final Interceptor invoke(final InterfaceC2210c interfaceC2210c) {
            AbstractC2326h.m5099e("block", interfaceC2210c);
            return new Interceptor() { // from class: okhttp3.Interceptor$Companion$invoke$1
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    AbstractC2326h.m5099e("it", chain);
                    return (Response) interfaceC2210c.invoke(chain);
                }
            };
        }
    }

    Response intercept(Chain chain);
}
