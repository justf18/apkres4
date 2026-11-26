package p090l2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import p048g.AbstractC0836a;
import p083k2.C1185f;
import p083k2.C1186g;
import p129q2.C1701g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.l */
/* loaded from: classes.dex */
public final class C1362l extends AbstractC0836a {
    /* renamed from: k0 */
    public static Font m3349k0(FontFamily fontFamily, int i7) {
        FontStyle fontStyle = new FontStyle((i7 & 1) != 0 ? 700 : 400, (i7 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM3350l0 = m3350l0(fontStyle, font.getStyle());
        for (int i8 = 1; i8 < fontFamily.getSize(); i8++) {
            Font font2 = fontFamily.getFont(i8);
            int iM3350l02 = m3350l0(fontStyle, font2.getStyle());
            if (iM3350l02 < iM3350l0) {
                font = font2;
                iM3350l0 = iM3350l02;
            }
        }
        return font;
    }

    /* renamed from: l0 */
    public static int m3350l0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: C */
    public final C1701g mo2509C(int i7, C1701g[] c1701gArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: u */
    public final Typeface mo2515u(Context context, C1185f c1185f, Resources resources, int i7) throws IOException {
        try {
            FontFamily.Builder builder = null;
            for (C1186g c1186g : c1185f.f6111a) {
                try {
                    Font fontBuild = new Font.Builder(resources, c1186g.f6117f).setWeight(c1186g.f6113b).setSlant(c1186g.f6114c ? 1 : 0).setTtcIndex(c1186g.f6116e).setFontVariationSettings(c1186g.f6115d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m3349k0(fontFamilyBuild, i7).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: v */
    public final Typeface mo2516v(Context context, C1701g[] c1701gArr, int i7) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C1701g c1701g : c1701gArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c1701g.f7320a, "r", null);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c1701g.f7322c).setSlant(c1701g.f7323d ? 1 : 0).setTtcIndex(c1701g.f7321b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder != null) {
                FontFamily fontFamilyBuild = builder.build();
                return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m3349k0(fontFamilyBuild, i7).getStyle()).build();
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: w */
    public final Typeface mo2517w(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p048g.AbstractC0836a
    /* renamed from: x */
    public final Typeface mo2518x(Context context, Resources resources, int i7, String str, int i8) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i7).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
