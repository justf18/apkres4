package p027d2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.HttpUrl;
import okhttp3.internal.p118ws.WebSocketProtocol;
import org.xmlpull.v1.XmlPullParserException;
import p000a.AbstractC0000a;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.n */
/* loaded from: classes.dex */
public final class C0710n {

    /* renamed from: g */
    public static final int[] f4555g = {0, 4, 8};

    /* renamed from: h */
    public static final SparseIntArray f4556h;

    /* renamed from: i */
    public static final SparseIntArray f4557i;

    /* renamed from: a */
    public String f4558a;

    /* renamed from: b */
    public String f4559b = HttpUrl.FRAGMENT_ENCODE_SET;

    /* renamed from: c */
    public int f4560c = 0;

    /* renamed from: d */
    public final HashMap f4561d = new HashMap();

    /* renamed from: e */
    public boolean f4562e = true;

    /* renamed from: f */
    public final HashMap f4563f = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4556h = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f4557i = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* renamed from: d */
    public static C0705i m2268d(Context context, XmlResourceParser xmlResourceParser) throws NumberFormatException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        C0705i c0705i = new C0705i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, AbstractC0714r.f4586f);
        m2274o(c0705i, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return c0705i;
    }

    /* renamed from: f */
    public static int[] m2269f(Barrier barrier, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i7 = 0;
        int i8 = 0;
        while (i7 < strArrSplit.length) {
            String strTrim = strArrSplit[i7].trim();
            Object obj = null;
            try {
                iIntValue = AbstractC0713q.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.f1255o;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.f1255o.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i8] = iIntValue;
            i7++;
            i8++;
        }
        return i8 != strArrSplit.length ? Arrays.copyOf(iArr, i8) : iArr;
    }

    /* renamed from: g */
    public static C0705i m2270g(Context context, AttributeSet attributeSet, boolean z6) throws NumberFormatException {
        C0705i c0705i = new C0705i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z6 ? AbstractC0714r.f4586f : AbstractC0714r.f4582b);
        if (z6) {
            m2274o(c0705i, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i7 = 0;
            while (true) {
                C0706j c0706j = c0705i.f4448e;
                if (i7 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i7);
                    C0708l c0708l = c0705i.f4446c;
                    C0709m c0709m = c0705i.f4449f;
                    C0707k c0707k = c0705i.f4447d;
                    if (index != 1 && 23 != index && 24 != index) {
                        c0707k.f4522a = true;
                        c0706j.f4481b = true;
                        c0708l.f4535a = true;
                        c0709m.f4541a = true;
                    }
                    SparseIntArray sparseIntArray = f4556h;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            c0706j.f4511q = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4511q);
                            break;
                        case 2:
                            c0706j.f4462J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4462J);
                            break;
                        case 3:
                            c0706j.f4509p = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4509p);
                            break;
                        case 4:
                            c0706j.f4507o = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4507o);
                            break;
                        case 5:
                            c0706j.f4520z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            c0706j.f4456D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0706j.f4456D);
                            break;
                        case 7:
                            c0706j.f4457E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0706j.f4457E);
                            break;
                        case 8:
                            c0706j.f4463K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4463K);
                            break;
                        case 9:
                            c0706j.f4517w = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4517w);
                            break;
                        case 10:
                            c0706j.f4516v = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4516v);
                            break;
                        case 11:
                            c0706j.f4469Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4469Q);
                            break;
                        case 12:
                            c0706j.f4470R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4470R);
                            break;
                        case 13:
                            c0706j.f4466N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4466N);
                            break;
                        case 14:
                            c0706j.f4468P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4468P);
                            break;
                        case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                            c0706j.f4471S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4471S);
                            break;
                        case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                            c0706j.f4467O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4467O);
                            break;
                        case 17:
                            c0706j.f4487e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0706j.f4487e);
                            break;
                        case 18:
                            c0706j.f4489f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0706j.f4489f);
                            break;
                        case 19:
                            c0706j.f4491g = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4491g);
                            break;
                        case 20:
                            c0706j.f4518x = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4518x);
                            break;
                        case 21:
                            c0706j.f4485d = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0706j.f4485d);
                            break;
                        case 22:
                            int i8 = typedArrayObtainStyledAttributes.getInt(index, c0708l.f4536b);
                            c0708l.f4536b = i8;
                            c0708l.f4536b = f4555g[i8];
                            break;
                        case 23:
                            c0706j.f4483c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0706j.f4483c);
                            break;
                        case 24:
                            c0706j.f4459G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4459G);
                            break;
                        case 25:
                            c0706j.f4495i = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4495i);
                            break;
                        case 26:
                            c0706j.f4497j = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4497j);
                            break;
                        case 27:
                            c0706j.f4458F = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4458F);
                            break;
                        case 28:
                            c0706j.f4460H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4460H);
                            break;
                        case 29:
                            c0706j.f4499k = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4499k);
                            break;
                        case 30:
                            c0706j.f4501l = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4501l);
                            break;
                        case 31:
                            c0706j.f4464L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4464L);
                            break;
                        case 32:
                            c0706j.f4514t = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4514t);
                            break;
                        case 33:
                            c0706j.f4515u = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4515u);
                            break;
                        case 34:
                            c0706j.f4461I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4461I);
                            break;
                        case 35:
                            c0706j.f4505n = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4505n);
                            break;
                        case 36:
                            c0706j.f4503m = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4503m);
                            break;
                        case 37:
                            c0706j.f4519y = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4519y);
                            break;
                        case 38:
                            c0705i.f4444a = typedArrayObtainStyledAttributes.getResourceId(index, c0705i.f4444a);
                            break;
                        case 39:
                            c0706j.f4474V = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4474V);
                            break;
                        case 40:
                            c0706j.f4473U = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4473U);
                            break;
                        case 41:
                            c0706j.f4475W = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4475W);
                            break;
                        case 42:
                            c0706j.f4476X = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4476X);
                            break;
                        case 43:
                            c0708l.f4538d = typedArrayObtainStyledAttributes.getFloat(index, c0708l.f4538d);
                            break;
                        case 44:
                            c0709m.f4553m = true;
                            c0709m.f4554n = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4554n);
                            break;
                        case 45:
                            c0709m.f4543c = typedArrayObtainStyledAttributes.getFloat(index, c0709m.f4543c);
                            break;
                        case 46:
                            c0709m.f4544d = typedArrayObtainStyledAttributes.getFloat(index, c0709m.f4544d);
                            break;
                        case 47:
                            c0709m.f4545e = typedArrayObtainStyledAttributes.getFloat(index, c0709m.f4545e);
                            break;
                        case 48:
                            c0709m.f4546f = typedArrayObtainStyledAttributes.getFloat(index, c0709m.f4546f);
                            break;
                        case 49:
                            c0709m.f4547g = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4547g);
                            break;
                        case 50:
                            c0709m.f4548h = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4548h);
                            break;
                        case 51:
                            c0709m.f4550j = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4550j);
                            break;
                        case 52:
                            c0709m.f4551k = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4551k);
                            break;
                        case 53:
                            c0709m.f4552l = typedArrayObtainStyledAttributes.getDimension(index, c0709m.f4552l);
                            break;
                        case 54:
                            c0706j.f4477Y = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4477Y);
                            break;
                        case 55:
                            c0706j.f4478Z = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4478Z);
                            break;
                        case 56:
                            c0706j.f4480a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4480a0);
                            break;
                        case 57:
                            c0706j.f4482b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4482b0);
                            break;
                        case 58:
                            c0706j.f4484c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4484c0);
                            break;
                        case 59:
                            c0706j.f4486d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4486d0);
                            break;
                        case 60:
                            c0709m.f4542b = typedArrayObtainStyledAttributes.getFloat(index, c0709m.f4542b);
                            break;
                        case 61:
                            c0706j.f4453A = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4453A);
                            break;
                        case 62:
                            c0706j.f4454B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4454B);
                            break;
                        case 63:
                            c0706j.f4455C = typedArrayObtainStyledAttributes.getFloat(index, c0706j.f4455C);
                            break;
                        case WebSocketProtocol.B0_FLAG_RSV1 /* 64 */:
                            c0707k.f4523b = m2271l(typedArrayObtainStyledAttributes, index, c0707k.f4523b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                c0707k.f4525d = C2069e.f8183d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                                break;
                            } else {
                                c0707k.f4525d = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            }
                        case 66:
                            c0707k.f4527f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            c0707k.f4529h = typedArrayObtainStyledAttributes.getFloat(index, c0707k.f4529h);
                            break;
                        case 68:
                            c0708l.f4539e = typedArrayObtainStyledAttributes.getFloat(index, c0708l.f4539e);
                            break;
                        case 69:
                            c0706j.f4488e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            c0706j.f4490f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            break;
                        case 72:
                            c0706j.f4492g0 = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4492g0);
                            break;
                        case 73:
                            c0706j.f4494h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4494h0);
                            break;
                        case 74:
                            c0706j.f4500k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            c0706j.f4508o0 = typedArrayObtainStyledAttributes.getBoolean(index, c0706j.f4508o0);
                            break;
                        case 76:
                            c0707k.f4526e = typedArrayObtainStyledAttributes.getInt(index, c0707k.f4526e);
                            break;
                        case 77:
                            c0706j.f4502l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            c0708l.f4537c = typedArrayObtainStyledAttributes.getInt(index, c0708l.f4537c);
                            break;
                        case 79:
                            c0707k.f4528g = typedArrayObtainStyledAttributes.getFloat(index, c0707k.f4528g);
                            break;
                        case 80:
                            c0706j.f4504m0 = typedArrayObtainStyledAttributes.getBoolean(index, c0706j.f4504m0);
                            break;
                        case 81:
                            c0706j.f4506n0 = typedArrayObtainStyledAttributes.getBoolean(index, c0706j.f4506n0);
                            break;
                        case 82:
                            c0707k.f4524c = typedArrayObtainStyledAttributes.getInteger(index, c0707k.f4524c);
                            break;
                        case 83:
                            c0709m.f4549i = m2271l(typedArrayObtainStyledAttributes, index, c0709m.f4549i);
                            break;
                        case 84:
                            c0707k.f4531j = typedArrayObtainStyledAttributes.getInteger(index, c0707k.f4531j);
                            break;
                        case 85:
                            c0707k.f4530i = typedArrayObtainStyledAttributes.getFloat(index, c0707k.f4530i);
                            break;
                        case 86:
                            int i9 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i9 != 1) {
                                if (i9 != 3) {
                                    c0707k.f4533l = typedArrayObtainStyledAttributes.getInteger(index, c0707k.f4534m);
                                    break;
                                } else {
                                    String string = typedArrayObtainStyledAttributes.getString(index);
                                    c0707k.f4532k = string;
                                    if (string.indexOf("/") <= 0) {
                                        c0707k.f4533l = -1;
                                        break;
                                    } else {
                                        c0707k.f4534m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                        c0707k.f4533l = -2;
                                        break;
                                    }
                                }
                            } else {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c0707k.f4534m = resourceId;
                                if (resourceId == -1) {
                                    break;
                                } else {
                                    c0707k.f4533l = -2;
                                    break;
                                }
                            }
                        case 87:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 88:
                        case 89:
                        case 90:
                        default:
                            Integer.toHexString(index);
                            sparseIntArray.get(index);
                            break;
                        case 91:
                            c0706j.f4512r = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4512r);
                            break;
                        case 92:
                            c0706j.f4513s = m2271l(typedArrayObtainStyledAttributes, index, c0706j.f4513s);
                            break;
                        case 93:
                            c0706j.f4465M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4465M);
                            break;
                        case 94:
                            c0706j.f4472T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0706j.f4472T);
                            break;
                        case 95:
                            m2272m(c0706j, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            m2272m(c0706j, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            c0706j.f4510p0 = typedArrayObtainStyledAttributes.getInt(index, c0706j.f4510p0);
                            break;
                    }
                    i7++;
                } else if (c0706j.f4500k0 != null) {
                    c0706j.f4498j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0705i;
    }

    /* renamed from: l */
    public static int m2271l(TypedArray typedArray, int i7, int i8) {
        int resourceId = typedArray.getResourceId(i7, i8);
        return resourceId == -1 ? typedArray.getInt(i7, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2272m(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p027d2.C0710n.m2272m(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    /* renamed from: n */
    public static void m2273n(C0699c c0699c, String str) throws NumberFormatException {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i7 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                i7 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f7 = Float.parseFloat(strSubstring3);
                        float f8 = Float.parseFloat(strSubstring4);
                        if (f7 > 0.0f && f8 > 0.0f) {
                            if (i7 == 1) {
                                Math.abs(f8 / f7);
                            } else {
                                Math.abs(f7 / f8);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c0699c.f4346G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: o */
    public static void m2274o(C0705i c0705i, TypedArray typedArray) throws NumberFormatException {
        char c7;
        int indexCount = typedArray.getIndexCount();
        C0704h c0704h = new C0704h();
        c0704h.f4432a = new int[10];
        c0704h.f4433b = new int[10];
        int i7 = 0;
        c0704h.f4434c = 0;
        c0704h.f4435d = new int[10];
        c0704h.f4436e = new float[10];
        c0704h.f4437f = 0;
        c0704h.f4438g = new int[5];
        c0704h.f4439h = new String[5];
        c0704h.f4440i = 0;
        c0704h.f4441j = new int[4];
        c0704h.f4442k = new boolean[4];
        c0704h.f4443l = 0;
        c0705i.f4451h = c0704h;
        C0707k c0707k = c0705i.f4447d;
        c0707k.f4522a = false;
        C0706j c0706j = c0705i.f4448e;
        c0706j.f4481b = false;
        C0708l c0708l = c0705i.f4446c;
        c0708l.f4535a = false;
        C0709m c0709m = c0705i.f4449f;
        c0709m.f4541a = false;
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArray.getIndex(i8);
            int i9 = f4557i.get(index);
            SparseIntArray sparseIntArray = f4556h;
            switch (i9) {
                case 2:
                    c7 = 5;
                    c0704h.m2253b(2, typedArray.getDimensionPixelSize(index, c0706j.f4462J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    c7 = 5;
                    break;
                case 5:
                    c7 = 5;
                    c0704h.m2254c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0704h.m2253b(6, typedArray.getDimensionPixelOffset(index, c0706j.f4456D));
                    c7 = 5;
                    break;
                case 7:
                    c0704h.m2253b(7, typedArray.getDimensionPixelOffset(index, c0706j.f4457E));
                    c7 = 5;
                    break;
                case 8:
                    c0704h.m2253b(8, typedArray.getDimensionPixelSize(index, c0706j.f4463K));
                    c7 = 5;
                    break;
                case 11:
                    c0704h.m2253b(11, typedArray.getDimensionPixelSize(index, c0706j.f4469Q));
                    c7 = 5;
                    break;
                case 12:
                    c0704h.m2253b(12, typedArray.getDimensionPixelSize(index, c0706j.f4470R));
                    c7 = 5;
                    break;
                case 13:
                    c0704h.m2253b(13, typedArray.getDimensionPixelSize(index, c0706j.f4466N));
                    c7 = 5;
                    break;
                case 14:
                    c0704h.m2253b(14, typedArray.getDimensionPixelSize(index, c0706j.f4468P));
                    c7 = 5;
                    break;
                case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                    c0704h.m2253b(15, typedArray.getDimensionPixelSize(index, c0706j.f4471S));
                    c7 = 5;
                    break;
                case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                    c0704h.m2253b(16, typedArray.getDimensionPixelSize(index, c0706j.f4467O));
                    c7 = 5;
                    break;
                case 17:
                    c0704h.m2253b(17, typedArray.getDimensionPixelOffset(index, c0706j.f4487e));
                    c7 = 5;
                    break;
                case 18:
                    c0704h.m2253b(18, typedArray.getDimensionPixelOffset(index, c0706j.f4489f));
                    c7 = 5;
                    break;
                case 19:
                    c0704h.m2252a(19, typedArray.getFloat(index, c0706j.f4491g));
                    c7 = 5;
                    break;
                case 20:
                    c0704h.m2252a(20, typedArray.getFloat(index, c0706j.f4518x));
                    c7 = 5;
                    break;
                case 21:
                    c0704h.m2253b(21, typedArray.getLayoutDimension(index, c0706j.f4485d));
                    c7 = 5;
                    break;
                case 22:
                    c0704h.m2253b(22, f4555g[typedArray.getInt(index, c0708l.f4536b)]);
                    c7 = 5;
                    break;
                case 23:
                    c0704h.m2253b(23, typedArray.getLayoutDimension(index, c0706j.f4483c));
                    c7 = 5;
                    break;
                case 24:
                    c0704h.m2253b(24, typedArray.getDimensionPixelSize(index, c0706j.f4459G));
                    c7 = 5;
                    break;
                case 27:
                    c0704h.m2253b(27, typedArray.getInt(index, c0706j.f4458F));
                    c7 = 5;
                    break;
                case 28:
                    c0704h.m2253b(28, typedArray.getDimensionPixelSize(index, c0706j.f4460H));
                    c7 = 5;
                    break;
                case 31:
                    c0704h.m2253b(31, typedArray.getDimensionPixelSize(index, c0706j.f4464L));
                    c7 = 5;
                    break;
                case 34:
                    c0704h.m2253b(34, typedArray.getDimensionPixelSize(index, c0706j.f4461I));
                    c7 = 5;
                    break;
                case 37:
                    c0704h.m2252a(37, typedArray.getFloat(index, c0706j.f4519y));
                    c7 = 5;
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, c0705i.f4444a);
                    c0705i.f4444a = resourceId;
                    c0704h.m2253b(38, resourceId);
                    c7 = 5;
                    break;
                case 39:
                    c0704h.m2252a(39, typedArray.getFloat(index, c0706j.f4474V));
                    c7 = 5;
                    break;
                case 40:
                    c0704h.m2252a(40, typedArray.getFloat(index, c0706j.f4473U));
                    c7 = 5;
                    break;
                case 41:
                    c0704h.m2253b(41, typedArray.getInt(index, c0706j.f4475W));
                    c7 = 5;
                    break;
                case 42:
                    c0704h.m2253b(42, typedArray.getInt(index, c0706j.f4476X));
                    c7 = 5;
                    break;
                case 43:
                    c0704h.m2252a(43, typedArray.getFloat(index, c0708l.f4538d));
                    c7 = 5;
                    break;
                case 44:
                    c0704h.m2255d(44, true);
                    c0704h.m2252a(44, typedArray.getDimension(index, c0709m.f4554n));
                    c7 = 5;
                    break;
                case 45:
                    c0704h.m2252a(45, typedArray.getFloat(index, c0709m.f4543c));
                    c7 = 5;
                    break;
                case 46:
                    c0704h.m2252a(46, typedArray.getFloat(index, c0709m.f4544d));
                    c7 = 5;
                    break;
                case 47:
                    c0704h.m2252a(47, typedArray.getFloat(index, c0709m.f4545e));
                    c7 = 5;
                    break;
                case 48:
                    c0704h.m2252a(48, typedArray.getFloat(index, c0709m.f4546f));
                    c7 = 5;
                    break;
                case 49:
                    c0704h.m2252a(49, typedArray.getDimension(index, c0709m.f4547g));
                    c7 = 5;
                    break;
                case 50:
                    c0704h.m2252a(50, typedArray.getDimension(index, c0709m.f4548h));
                    c7 = 5;
                    break;
                case 51:
                    c0704h.m2252a(51, typedArray.getDimension(index, c0709m.f4550j));
                    c7 = 5;
                    break;
                case 52:
                    c0704h.m2252a(52, typedArray.getDimension(index, c0709m.f4551k));
                    c7 = 5;
                    break;
                case 53:
                    c0704h.m2252a(53, typedArray.getDimension(index, c0709m.f4552l));
                    c7 = 5;
                    break;
                case 54:
                    c0704h.m2253b(54, typedArray.getInt(index, c0706j.f4477Y));
                    c7 = 5;
                    break;
                case 55:
                    c0704h.m2253b(55, typedArray.getInt(index, c0706j.f4478Z));
                    c7 = 5;
                    break;
                case 56:
                    c0704h.m2253b(56, typedArray.getDimensionPixelSize(index, c0706j.f4480a0));
                    c7 = 5;
                    break;
                case 57:
                    c0704h.m2253b(57, typedArray.getDimensionPixelSize(index, c0706j.f4482b0));
                    c7 = 5;
                    break;
                case 58:
                    c0704h.m2253b(58, typedArray.getDimensionPixelSize(index, c0706j.f4484c0));
                    c7 = 5;
                    break;
                case 59:
                    c0704h.m2253b(59, typedArray.getDimensionPixelSize(index, c0706j.f4486d0));
                    c7 = 5;
                    break;
                case 60:
                    c0704h.m2252a(60, typedArray.getFloat(index, c0709m.f4542b));
                    c7 = 5;
                    break;
                case 62:
                    c0704h.m2253b(62, typedArray.getDimensionPixelSize(index, c0706j.f4454B));
                    c7 = 5;
                    break;
                case 63:
                    c0704h.m2252a(63, typedArray.getFloat(index, c0706j.f4455C));
                    c7 = 5;
                    break;
                case WebSocketProtocol.B0_FLAG_RSV1 /* 64 */:
                    c0704h.m2253b(64, m2271l(typedArray, index, c0707k.f4523b));
                    c7 = 5;
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0704h.m2254c(65, typedArray.getString(index));
                    } else {
                        c0704h.m2254c(65, C2069e.f8183d[typedArray.getInteger(index, i7)]);
                    }
                    c7 = 5;
                    break;
                case 66:
                    i7 = 0;
                    c0704h.m2253b(66, typedArray.getInt(index, 0));
                    c7 = 5;
                    break;
                case 67:
                    c0704h.m2252a(67, typedArray.getFloat(index, c0707k.f4529h));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 68:
                    c0704h.m2252a(68, typedArray.getFloat(index, c0708l.f4539e));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 69:
                    c0704h.m2252a(69, typedArray.getFloat(index, 1.0f));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 70:
                    c0704h.m2252a(70, typedArray.getFloat(index, 1.0f));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 71:
                    c7 = 5;
                    break;
                case 72:
                    c0704h.m2253b(72, typedArray.getInt(index, c0706j.f4492g0));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 73:
                    c0704h.m2253b(73, typedArray.getDimensionPixelSize(index, c0706j.f4494h0));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 74:
                    c0704h.m2254c(74, typedArray.getString(index));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 75:
                    c0704h.m2255d(75, typedArray.getBoolean(index, c0706j.f4508o0));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 76:
                    c0704h.m2253b(76, typedArray.getInt(index, c0707k.f4526e));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 77:
                    c0704h.m2254c(77, typedArray.getString(index));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 78:
                    c0704h.m2253b(78, typedArray.getInt(index, c0708l.f4537c));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 79:
                    c0704h.m2252a(79, typedArray.getFloat(index, c0707k.f4528g));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 80:
                    c0704h.m2255d(80, typedArray.getBoolean(index, c0706j.f4504m0));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 81:
                    c0704h.m2255d(81, typedArray.getBoolean(index, c0706j.f4506n0));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 82:
                    c0704h.m2253b(82, typedArray.getInteger(index, c0707k.f4524c));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 83:
                    c0704h.m2253b(83, m2271l(typedArray, index, c0709m.f4549i));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 84:
                    c0704h.m2253b(84, typedArray.getInteger(index, c0707k.f4531j));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 85:
                    c0704h.m2252a(85, typedArray.getFloat(index, c0707k.f4530i));
                    i7 = 0;
                    c7 = 5;
                    break;
                case 86:
                    int i10 = typedArray.peekValue(index).type;
                    if (i10 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        c0707k.f4534m = resourceId2;
                        c0704h.m2253b(89, resourceId2);
                        if (c0707k.f4534m != -1) {
                            c0707k.f4533l = -2;
                            c0704h.m2253b(88, -2);
                        }
                    } else if (i10 == 3) {
                        String string = typedArray.getString(index);
                        c0707k.f4532k = string;
                        c0704h.m2254c(90, string);
                        if (c0707k.f4532k.indexOf("/") > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            c0707k.f4534m = resourceId3;
                            c0704h.m2253b(89, resourceId3);
                            c0707k.f4533l = -2;
                            c0704h.m2253b(88, -2);
                        } else {
                            c0707k.f4533l = -1;
                            c0704h.m2253b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, c0707k.f4534m);
                        c0707k.f4533l = integer;
                        c0704h.m2253b(88, integer);
                    }
                    i7 = 0;
                    c7 = 5;
                    break;
                case 87:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    c7 = 5;
                    break;
                case 93:
                    c0704h.m2253b(93, typedArray.getDimensionPixelSize(index, c0706j.f4465M));
                    c7 = 5;
                    break;
                case 94:
                    c0704h.m2253b(94, typedArray.getDimensionPixelSize(index, c0706j.f4472T));
                    c7 = 5;
                    break;
                case 95:
                    m2272m(c0704h, typedArray, index, i7);
                    c7 = 5;
                    break;
                case 96:
                    m2272m(c0704h, typedArray, index, 1);
                    c7 = 5;
                    break;
                case 97:
                    c0704h.m2253b(97, typedArray.getInt(index, c0706j.f4510p0));
                    c7 = 5;
                    break;
                case 98:
                    if (MotionLayout.f1065J0) {
                        int resourceId4 = typedArray.getResourceId(index, c0705i.f4444a);
                        c0705i.f4444a = resourceId4;
                        if (resourceId4 == -1) {
                            c0705i.f4445b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        c0705i.f4445b = typedArray.getString(index);
                    } else {
                        c0705i.f4444a = typedArray.getResourceId(index, c0705i.f4444a);
                    }
                    c7 = 5;
                    break;
                case 99:
                    c0704h.m2255d(99, typedArray.getBoolean(index, c0706j.f4493h));
                    c7 = 5;
                    break;
            }
        }
    }

    /* renamed from: a */
    public final void m2275a(MotionLayout motionLayout) {
        C0705i c0705i;
        int childCount = motionLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = motionLayout.getChildAt(i7);
            int id = childAt.getId();
            Integer numValueOf = Integer.valueOf(id);
            HashMap map = this.f4563f;
            if (!map.containsKey(numValueOf)) {
                AbstractC0000a.m4I(childAt);
            } else {
                if (this.f4562e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id)) && (c0705i = (C0705i) map.get(Integer.valueOf(id))) != null) {
                    C0697a.m2238e(childAt, c0705i.f4450g);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m2276b(ConstraintLayout constraintLayout) {
        m2277c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: c */
    public final void m2277c(ConstraintLayout constraintLayout) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f4563f;
        HashSet hashSet = new HashSet(map.keySet());
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = constraintLayout.getChildAt(i7);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                AbstractC0000a.m4I(childAt);
            } else {
                if (this.f4562e && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0705i c0705i = (C0705i) map.get(Integer.valueOf(id));
                    if (c0705i != null) {
                        C0708l c0708l = c0705i.f4446c;
                        C0706j c0706j = c0705i.f4448e;
                        C0709m c0709m = c0705i.f4449f;
                        if (childAt instanceof Barrier) {
                            c0706j.f4496i0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(c0706j.f4492g0);
                            barrier.setMargin(c0706j.f4494h0);
                            barrier.setAllowsGoneWidget(c0706j.f4508o0);
                            int[] iArr = c0706j.f4498j0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0706j.f4500k0;
                                if (str != null) {
                                    int[] iArrM2269f = m2269f(barrier, str);
                                    c0706j.f4498j0 = iArrM2269f;
                                    barrier.setReferencedIds(iArrM2269f);
                                }
                            }
                        }
                        C0699c c0699c = (C0699c) childAt.getLayoutParams();
                        c0699c.m2243a();
                        c0705i.m2257a(c0699c);
                        C0697a.m2238e(childAt, c0705i.f4450g);
                        childAt.setLayoutParams(c0699c);
                        if (c0708l.f4537c == 0) {
                            childAt.setVisibility(c0708l.f4536b);
                        }
                        childAt.setAlpha(c0708l.f4538d);
                        childAt.setRotation(c0709m.f4542b);
                        childAt.setRotationX(c0709m.f4543c);
                        childAt.setRotationY(c0709m.f4544d);
                        childAt.setScaleX(c0709m.f4545e);
                        childAt.setScaleY(c0709m.f4546f);
                        if (c0709m.f4549i != -1) {
                            if (((View) childAt.getParent()).findViewById(c0709m.f4549i) != null) {
                                float bottom = (r5.getBottom() + r5.getTop()) / 2.0f;
                                float right = (r5.getRight() + r5.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - childAt.getLeft());
                                    childAt.setPivotY(bottom - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(c0709m.f4547g)) {
                                childAt.setPivotX(c0709m.f4547g);
                            }
                            if (!Float.isNaN(c0709m.f4548h)) {
                                childAt.setPivotY(c0709m.f4548h);
                            }
                        }
                        childAt.setTranslationX(c0709m.f4550j);
                        childAt.setTranslationY(c0709m.f4551k);
                        childAt.setTranslationZ(c0709m.f4552l);
                        if (c0709m.f4553m) {
                            childAt.setElevation(c0709m.f4554n);
                        }
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0705i c0705i2 = (C0705i) map.get(num);
            if (c0705i2 != null) {
                C0706j c0706j2 = c0705i2.f4448e;
                if (c0706j2.f4496i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = c0706j2.f4498j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0706j2.f4500k0;
                        if (str2 != null) {
                            int[] iArrM2269f2 = m2269f(barrier2, str2);
                            c0706j2.f4498j0 = iArrM2269f2;
                            barrier2.setReferencedIds(iArrM2269f2);
                        }
                    }
                    barrier2.setType(c0706j2.f4492g0);
                    barrier2.setMargin(c0706j2.f4494h0);
                    C0716t c0716t = ConstraintLayout.f1242t;
                    C0699c c0699c2 = new C0699c();
                    barrier2.m730q();
                    c0705i2.m2257a(c0699c2);
                    constraintLayout.addView(barrier2, c0699c2);
                }
                if (c0706j2.f4479a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    C0716t c0716t2 = ConstraintLayout.f1242t;
                    C0699c c0699c3 = new C0699c();
                    c0705i2.m2257a(c0699c3);
                    constraintLayout.addView(guideline, c0699c3);
                }
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt2 = constraintLayout.getChildAt(i8);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo682g(constraintLayout);
            }
        }
    }

    /* renamed from: e */
    public final void m2278e(ConstraintLayout constraintLayout) {
        int i7;
        HashMap map;
        HashMap map2;
        C0710n c0710n = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map3 = c0710n.f4563f;
        map3.clear();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = constraintLayout.getChildAt(i8);
            C0699c c0699c = (C0699c) childAt.getLayoutParams();
            int id = childAt.getId();
            if (c0710n.f4562e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map3.containsKey(Integer.valueOf(id))) {
                map3.put(Integer.valueOf(id), new C0705i());
            }
            C0705i c0705i = (C0705i) map3.get(Integer.valueOf(id));
            if (c0705i == null) {
                i7 = childCount;
                map = map3;
            } else {
                C0708l c0708l = c0705i.f4446c;
                C0706j c0706j = c0705i.f4448e;
                C0709m c0709m = c0705i.f4449f;
                HashMap map4 = new HashMap();
                Class<?> cls = childAt.getClass();
                HashMap map5 = c0710n.f4561d;
                for (String str : map5.keySet()) {
                    C0697a c0697a = (C0697a) map5.get(str);
                    int i9 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2 = map3;
                            try {
                                map4.put(str, new C0697a(c0697a, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e7) {
                                e = e7;
                                e.printStackTrace();
                                childCount = i9;
                                map3 = map2;
                            } catch (NoSuchMethodException e8) {
                                e = e8;
                                e.printStackTrace();
                                childCount = i9;
                                map3 = map2;
                            } catch (InvocationTargetException e9) {
                                e = e9;
                                e.printStackTrace();
                                childCount = i9;
                                map3 = map2;
                            }
                        } else {
                            map2 = map3;
                            map4.put(str, new C0697a(c0697a, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e10) {
                        e = e10;
                        map2 = map3;
                    } catch (NoSuchMethodException e11) {
                        e = e11;
                        map2 = map3;
                    } catch (InvocationTargetException e12) {
                        e = e12;
                        map2 = map3;
                    }
                    childCount = i9;
                    map3 = map2;
                }
                i7 = childCount;
                map = map3;
                c0705i.f4450g = map4;
                c0705i.m2259c(id, c0699c);
                c0708l.f4536b = childAt.getVisibility();
                c0708l.f4538d = childAt.getAlpha();
                c0709m.f4542b = childAt.getRotation();
                c0709m.f4543c = childAt.getRotationX();
                c0709m.f4544d = childAt.getRotationY();
                c0709m.f4545e = childAt.getScaleX();
                c0709m.f4546f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    c0709m.f4547g = pivotX;
                    c0709m.f4548h = pivotY;
                }
                c0709m.f4550j = childAt.getTranslationX();
                c0709m.f4551k = childAt.getTranslationY();
                c0709m.f4552l = childAt.getTranslationZ();
                if (c0709m.f4553m) {
                    c0709m.f4554n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    c0706j.f4508o0 = barrier.getAllowsGoneWidget();
                    c0706j.f4498j0 = barrier.getReferencedIds();
                    c0706j.f4492g0 = barrier.getType();
                    c0706j.f4494h0 = barrier.getMargin();
                }
            }
            i8++;
            c0710n = this;
            childCount = i7;
            map3 = map;
        }
    }

    /* renamed from: h */
    public final C0705i m2279h(int i7) {
        Integer numValueOf = Integer.valueOf(i7);
        HashMap map = this.f4563f;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i7), new C0705i());
        }
        return (C0705i) map.get(Integer.valueOf(i7));
    }

    /* renamed from: i */
    public final C0705i m2280i(int i7) {
        Integer numValueOf = Integer.valueOf(i7);
        HashMap map = this.f4563f;
        if (map.containsKey(numValueOf)) {
            return (C0705i) map.get(Integer.valueOf(i7));
        }
        return null;
    }

    /* renamed from: j */
    public final void m2281j(Context context, int i7) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        XmlResourceParser xml = context.getResources().getXml(i7);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0705i c0705iM2270g = m2270g(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0705iM2270g.f4448e.f4479a = true;
                    }
                    this.f4563f.put(Integer.valueOf(c0705iM2270g.f4444a), c0705iM2270g);
                }
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ab, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2282k(android.content.Context r8, android.content.res.XmlResourceParser r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p027d2.C0710n.m2282k(android.content.Context, android.content.res.XmlResourceParser):void");
    }
}
