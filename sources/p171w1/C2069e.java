package p171w1;

import android.view.View;
import java.io.Serializable;
import java.util.HashMap;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.e */
/* loaded from: classes.dex */
public class C2069e {

    /* renamed from: c */
    public static final C2069e f8182c = new C2069e(0);

    /* renamed from: d */
    public static final String[] f8183d = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a */
    public final /* synthetic */ int f8184a;

    /* renamed from: b */
    public Serializable f8185b;

    public C2069e(int i7) {
        this.f8184a = i7;
        switch (i7) {
            case 1:
                this.f8185b = new HashMap();
                break;
            default:
                this.f8185b = "identity";
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p171w1.C2069e m4626d(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p171w1.C2069e.m4626d(java.lang.String):w1.e");
    }

    /* renamed from: b */
    public double mo4623b(double d7) {
        return 1.0d;
    }

    /* renamed from: c */
    public float m4627c(View view, String str) {
        HashMap map;
        float[] fArr;
        HashMap map2 = (HashMap) this.f8185b;
        if (map2.containsKey(view) && (map = (HashMap) map2.get(view)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    public String toString() {
        switch (this.f8184a) {
            case 0:
                return (String) this.f8185b;
            default:
                return super.toString();
        }
    }

    /* renamed from: a */
    public double mo4622a(double d7) {
        return d7;
    }
}
