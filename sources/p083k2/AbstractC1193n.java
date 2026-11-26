package p083k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import androidx.compose.p008ui.platform.RunnableC0120d0;
import androidx.recyclerview.widget.C0378m1;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p090l2.AbstractC1357g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k2.n */
/* loaded from: classes.dex */
public abstract class AbstractC1193n {

    /* renamed from: a */
    public static final ThreadLocal f6127a = new ThreadLocal();

    /* renamed from: b */
    public static final WeakHashMap f6128b = new WeakHashMap(0);

    /* renamed from: c */
    public static final Object f6129c = new Object();

    /* renamed from: a */
    public static Typeface m3088a(Context context, int i7) {
        if (context.isRestricted()) {
            return null;
        }
        return m3089b(context, i7, new TypedValue(), 0, null, false, false);
    }

    /* renamed from: b */
    public static Typeface m3089b(Context context, int i7, TypedValue typedValue, int i8, AbstractC1181b abstractC1181b, boolean z6, boolean z7) {
        Resources resources = context.getResources();
        resources.getValue(i7, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i7) + "\" (" + Integer.toHexString(i7) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceM3338a = null;
        if (string.startsWith("res/")) {
            int i9 = typedValue.assetCookie;
            C0378m1 c0378m1 = AbstractC1357g.f6537b;
            Typeface typeface = (Typeface) c0378m1.m1321f(AbstractC1357g.m3339b(resources, i7, string, i9, i8));
            if (typeface != null) {
                if (abstractC1181b != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0120d0(8, abstractC1181b, typeface));
                }
                typefaceM3338a = typeface;
            } else if (!z7) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        InterfaceC1184e interfaceC1184eM3073i = AbstractC1181b.m3073i(resources.getXml(i7), resources);
                        if (interfaceC1184eM3073i != null) {
                            typefaceM3338a = AbstractC1357g.m3338a(context, interfaceC1184eM3073i, resources, i7, string, typedValue.assetCookie, i8, abstractC1181b, z6);
                        } else if (abstractC1181b != null) {
                            abstractC1181b.m3077a(-3);
                        }
                    } else {
                        int i10 = typedValue.assetCookie;
                        Typeface typefaceMo2518x = AbstractC1357g.f6536a.mo2518x(context, resources, i7, string, i8);
                        if (typefaceMo2518x != null) {
                            c0378m1.m1325j(AbstractC1357g.m3339b(resources, i7, string, i10, i8), typefaceMo2518x);
                        }
                        if (abstractC1181b != null) {
                            if (typefaceMo2518x != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC0120d0(8, abstractC1181b, typefaceMo2518x));
                            } else {
                                abstractC1181b.m3077a(-3);
                            }
                        }
                        typefaceM3338a = typefaceMo2518x;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (abstractC1181b != null) {
                        abstractC1181b.m3077a(-3);
                    }
                }
            }
        } else if (abstractC1181b != null) {
            abstractC1181b.m3077a(-3);
        }
        if (typefaceM3338a != null || abstractC1181b != null || z7) {
            return typefaceM3338a;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i7) + " could not be retrieved.");
    }
}
