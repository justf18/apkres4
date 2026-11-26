package p191z3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.sekolah.cbt.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z3.c */
/* loaded from: classes.dex */
public final class C2306c {

    /* renamed from: a */
    public final C2305b f9417a;

    /* renamed from: b */
    public final C2305b f9418b = new C2305b();

    /* renamed from: c */
    public final float f9419c;

    /* renamed from: d */
    public final float f9420d;

    /* renamed from: e */
    public final float f9421e;

    /* renamed from: f */
    public final float f9422f;

    /* renamed from: g */
    public final float f9423g;

    /* renamed from: h */
    public final float f9424h;

    /* renamed from: i */
    public final int f9425i;

    /* renamed from: j */
    public final int f9426j;

    /* renamed from: k */
    public final int f9427k;

    public C2306c(Context context, C2305b c2305b) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        C2305b c2305b2 = c2305b == null ? new C2305b() : c2305b;
        int i7 = c2305b2.f9393c;
        if (i7 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i7);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e7) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i7));
                notFoundException.initCause(e7);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context, attributeSet, AbstractC2085a.f8261c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f9419c = typedArrayM4092m.getDimensionPixelSize(4, -1);
        this.f9425i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f9426j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f9420d = typedArrayM4092m.getDimensionPixelSize(14, -1);
        this.f9421e = typedArrayM4092m.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f9423g = typedArrayM4092m.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f9422f = typedArrayM4092m.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f9424h = typedArrayM4092m.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f9427k = typedArrayM4092m.getInt(24, 1);
        C2305b c2305b3 = this.f9418b;
        int i8 = c2305b2.f9401k;
        c2305b3.f9401k = i8 == -2 ? 255 : i8;
        int i9 = c2305b2.f9403m;
        if (i9 != -2) {
            c2305b3.f9403m = i9;
        } else if (typedArrayM4092m.hasValue(23)) {
            this.f9418b.f9403m = typedArrayM4092m.getInt(23, 0);
        } else {
            this.f9418b.f9403m = -1;
        }
        String str = c2305b2.f9402l;
        if (str != null) {
            this.f9418b.f9402l = str;
        } else if (typedArrayM4092m.hasValue(7)) {
            this.f9418b.f9402l = typedArrayM4092m.getString(7);
        }
        C2305b c2305b4 = this.f9418b;
        c2305b4.f9407q = c2305b2.f9407q;
        CharSequence charSequence = c2305b2.f9408r;
        c2305b4.f9408r = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C2305b c2305b5 = this.f9418b;
        int i10 = c2305b2.f9409s;
        c2305b5.f9409s = i10 == 0 ? R.plurals.mtrl_badge_content_description : i10;
        int i11 = c2305b2.f9410t;
        c2305b5.f9410t = i11 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i11;
        Boolean bool = c2305b2.f9412v;
        c2305b5.f9412v = Boolean.valueOf(bool == null || bool.booleanValue());
        C2305b c2305b6 = this.f9418b;
        int i12 = c2305b2.f9404n;
        c2305b6.f9404n = i12 == -2 ? typedArrayM4092m.getInt(21, -2) : i12;
        C2305b c2305b7 = this.f9418b;
        int i13 = c2305b2.f9405o;
        c2305b7.f9405o = i13 == -2 ? typedArrayM4092m.getInt(22, -2) : i13;
        C2305b c2305b8 = this.f9418b;
        Integer num = c2305b2.f9397g;
        c2305b8.f9397g = Integer.valueOf(num == null ? typedArrayM4092m.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        C2305b c2305b9 = this.f9418b;
        Integer num2 = c2305b2.f9398h;
        c2305b9.f9398h = Integer.valueOf(num2 == null ? typedArrayM4092m.getResourceId(6, 0) : num2.intValue());
        C2305b c2305b10 = this.f9418b;
        Integer num3 = c2305b2.f9399i;
        c2305b10.f9399i = Integer.valueOf(num3 == null ? typedArrayM4092m.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        C2305b c2305b11 = this.f9418b;
        Integer num4 = c2305b2.f9400j;
        c2305b11.f9400j = Integer.valueOf(num4 == null ? typedArrayM4092m.getResourceId(16, 0) : num4.intValue());
        C2305b c2305b12 = this.f9418b;
        Integer num5 = c2305b2.f9394d;
        c2305b12.f9394d = Integer.valueOf(num5 == null ? AbstractC1593j.m3792v(context, typedArrayM4092m, 1).getDefaultColor() : num5.intValue());
        C2305b c2305b13 = this.f9418b;
        Integer num6 = c2305b2.f9396f;
        c2305b13.f9396f = Integer.valueOf(num6 == null ? typedArrayM4092m.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = c2305b2.f9395e;
        if (num7 != null) {
            this.f9418b.f9395e = num7;
        } else if (typedArrayM4092m.hasValue(9)) {
            this.f9418b.f9395e = Integer.valueOf(AbstractC1593j.m3792v(context, typedArrayM4092m, 9).getDefaultColor());
        } else {
            int iIntValue = this.f9418b.f9396f.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, AbstractC2085a.f8266e0);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 3);
            AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 4);
            AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i14 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i14, 0);
            typedArrayObtainStyledAttributes.getString(i14);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, AbstractC2085a.f8240J);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f9418b.f9395e = Integer.valueOf(colorStateListM3792v.getDefaultColor());
        }
        C2305b c2305b14 = this.f9418b;
        Integer num8 = c2305b2.f9411u;
        c2305b14.f9411u = Integer.valueOf(num8 == null ? typedArrayM4092m.getInt(2, 8388661) : num8.intValue());
        C2305b c2305b15 = this.f9418b;
        Integer num9 = c2305b2.f9413w;
        c2305b15.f9413w = Integer.valueOf(num9 == null ? typedArrayM4092m.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        C2305b c2305b16 = this.f9418b;
        Integer num10 = c2305b2.f9414x;
        c2305b16.f9414x = Integer.valueOf(num10 == null ? typedArrayM4092m.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        C2305b c2305b17 = this.f9418b;
        Integer num11 = c2305b2.f9415y;
        c2305b17.f9415y = Integer.valueOf(num11 == null ? typedArrayM4092m.getDimensionPixelOffset(18, 0) : num11.intValue());
        C2305b c2305b18 = this.f9418b;
        Integer num12 = c2305b2.f9416z;
        c2305b18.f9416z = Integer.valueOf(num12 == null ? typedArrayM4092m.getDimensionPixelOffset(25, 0) : num12.intValue());
        C2305b c2305b19 = this.f9418b;
        Integer num13 = c2305b2.f9387A;
        c2305b19.f9387A = Integer.valueOf(num13 == null ? typedArrayM4092m.getDimensionPixelOffset(19, c2305b19.f9415y.intValue()) : num13.intValue());
        C2305b c2305b20 = this.f9418b;
        Integer num14 = c2305b2.f9388B;
        c2305b20.f9388B = Integer.valueOf(num14 == null ? typedArrayM4092m.getDimensionPixelOffset(26, c2305b20.f9416z.intValue()) : num14.intValue());
        C2305b c2305b21 = this.f9418b;
        Integer num15 = c2305b2.f9391E;
        c2305b21.f9391E = Integer.valueOf(num15 == null ? typedArrayM4092m.getDimensionPixelOffset(20, 0) : num15.intValue());
        C2305b c2305b22 = this.f9418b;
        Integer num16 = c2305b2.f9389C;
        c2305b22.f9389C = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C2305b c2305b23 = this.f9418b;
        Integer num17 = c2305b2.f9390D;
        c2305b23.f9390D = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C2305b c2305b24 = this.f9418b;
        Boolean bool2 = c2305b2.f9392F;
        c2305b24.f9392F = Boolean.valueOf(bool2 == null ? typedArrayM4092m.getBoolean(0, false) : bool2.booleanValue());
        typedArrayM4092m.recycle();
        Locale locale = c2305b2.f9406p;
        if (locale == null) {
            this.f9418b.f9406p = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f9418b.f9406p = locale;
        }
        this.f9417a = c2305b2;
    }
}
