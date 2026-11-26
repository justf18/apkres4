package p193z5;

import java.io.Serializable;
import p047f6.InterfaceC0833a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.b */
/* loaded from: classes.dex */
public abstract class AbstractC2320b implements InterfaceC0833a, Serializable {

    /* renamed from: c */
    public transient InterfaceC0833a f9468c;

    /* renamed from: d */
    public final Object f9469d;

    /* renamed from: e */
    public final Class f9470e;

    /* renamed from: f */
    public final String f9471f;

    /* renamed from: g */
    public final String f9472g;

    /* renamed from: h */
    public final boolean f9473h;

    public AbstractC2320b(Object obj, Class cls, String str, String str2, boolean z6) {
        this.f9469d = obj;
        this.f9470e = cls;
        this.f9471f = str;
        this.f9472g = str2;
        this.f9473h = z6;
    }

    /* renamed from: a */
    public abstract InterfaceC0833a mo3630a();

    /* renamed from: b */
    public final InterfaceC2321c m5092b() {
        boolean z6 = this.f9473h;
        Class cls = this.f9470e;
        if (!z6) {
            return AbstractC2332n.m5105a(cls);
        }
        AbstractC2332n.f9484a.getClass();
        return new C2328j(cls);
    }
}
