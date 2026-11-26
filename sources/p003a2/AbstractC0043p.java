package p003a2;

import android.view.View;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import p121p1.AbstractC1593j;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.p */
/* loaded from: classes.dex */
public abstract class AbstractC0043p {

    /* renamed from: a */
    public AbstractC1593j f82a;

    /* renamed from: b */
    public String f83b;

    /* renamed from: c */
    public float[] f84c;

    /* renamed from: d */
    public boolean f85d;

    /* renamed from: e */
    public long f86e;

    /* renamed from: f */
    public float f87f;

    public AbstractC0043p() {
        this.f84c = new float[3];
        this.f85d = false;
        this.f87f = Float.NaN;
    }

    /* renamed from: a */
    public final float m125a(float f7, long j7, View view, C2069e c2069e) {
        float[] fArr = this.f84c;
        this.f82a.mo3799D(f7, fArr);
        boolean z6 = true;
        float f8 = fArr[1];
        if (f8 == 0.0f) {
            this.f85d = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f87f)) {
            float fM4627c = c2069e.m4627c(view, this.f83b);
            this.f87f = fM4627c;
            if (Float.isNaN(fM4627c)) {
                this.f87f = 0.0f;
            }
        }
        float f9 = (float) (((((j7 - this.f86e) * 1.0E-9d) * f8) + this.f87f) % 1.0d);
        this.f87f = f9;
        String str = this.f83b;
        HashMap map = (HashMap) c2069e.f8185b;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f9;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f9});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f9});
            map.put(view, map3);
        }
        this.f86e = j7;
        float f10 = fArr[0];
        float fSin = (((float) Math.sin(this.f87f * 6.2831855f)) * f10) + fArr[2];
        if (f10 == 0.0f && f8 == 0.0f) {
            z6 = false;
        }
        this.f85d = z6;
        return fSin;
    }

    /* renamed from: b */
    public abstract boolean mo123b(float f7, long j7, View view, C2069e c2069e);

    /* renamed from: c */
    public void mo124c(int i7) {
        System.err.println("Error no points added to " + this.f83b);
    }

    public final String toString() {
        String str = this.f83b;
        new DecimalFormat("##.##");
        return str;
    }
}
