package p000a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.emoji2.text.AbstractC0227g;
import androidx.emoji2.text.C0220c;
import androidx.emoji2.text.C0242v;
import androidx.emoji2.text.C0243w;
import androidx.emoji2.text.C0245y;
import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.C0345b1;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import org.xmlpull.v1.XmlSerializer;
import p001a0.C0024x;
import p011b1.C0453s;
import p011b1.InterfaceC0462w0;
import p012b2.C0482g0;
import p015b5.C0523e;
import p015b5.C0525f;
import p015b5.C0528i;
import p015b5.C0529j;
import p015b5.C0532m;
import p015b5.C0545z;
import p016c.C0546a;
import p026d1.AbstractC0692e;
import p027d2.C0697a;
import p039e6.C0756b;
import p039e6.C0758d;
import p040f.DialogC0773h;
import p042f1.C0806f;
import p042f1.C0810j;
import p042f1.C0816p;
import p044f3.C0826b;
import p081k0.AbstractC1173c;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.C1454t;
import p108n4.C1505a;
import p112o0.C1535c;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a.a */
/* loaded from: classes.dex */
public abstract class AbstractC0000a {

    /* renamed from: c */
    public static Field f0c;

    /* renamed from: d */
    public static boolean f1d;

    /* renamed from: e */
    public static Class f2e;

    /* renamed from: f */
    public static boolean f3f;

    /* renamed from: g */
    public static Field f4g;

    /* renamed from: h */
    public static boolean f5h;

    /* renamed from: i */
    public static Field f6i;

    /* renamed from: j */
    public static boolean f7j;

    /* renamed from: A */
    public static Set m0A() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* renamed from: D */
    public static void m1D() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
        stackTraceElement.getMethodName();
    }

    /* renamed from: E */
    public static void m2E() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
    }

    /* renamed from: H */
    public static String m3H(Context context, int i7) {
        if (i7 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i7);
        } catch (Exception unused) {
            return AbstractC0068h.m148h(i7, "?");
        }
    }

    /* renamed from: I */
    public static String m4I(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: J */
    public static final Object m5J(C0806f c0806f, C0816p c0816p) {
        Object obj = c0806f.f5080c.get(c0816p);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* renamed from: L */
    public static final void m6L(C0453s c0453s) {
        AbstractC1173c abstractC1173c = c0453s.f2497w.f2400e;
        if ((abstractC1173c.f6081e & 8) != 0) {
            while (abstractC1173c != null) {
                if ((abstractC1173c.f6080d & 8) != 0) {
                    for (Object obj = abstractC1173c; obj != null; obj = null) {
                        if (obj instanceof InterfaceC0462w0) {
                        }
                    }
                }
                if ((abstractC1173c.f6081e & 8) == 0) {
                    return;
                } else {
                    abstractC1173c = abstractC1173c.f6083g;
                }
            }
        }
    }

    /* renamed from: Q */
    public static final int m7Q(int i7, int i8) {
        return (i7 >> i8) & 31;
    }

    /* renamed from: R */
    public static boolean m8R(int i7, Rect rect, Rect rect2) {
        if (i7 == 17) {
            int i8 = rect.right;
            int i9 = rect2.right;
            return (i8 > i9 || rect.left >= i9) && rect.left > rect2.left;
        }
        if (i7 == 33) {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            return (i10 > i11 || rect.top >= i11) && rect.top > rect2.top;
        }
        if (i7 == 66) {
            int i12 = rect.left;
            int i13 = rect2.left;
            return (i12 < i13 || rect.right <= i13) && rect.right < rect2.right;
        }
        if (i7 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i14 = rect.top;
        int i15 = rect2.top;
        return (i14 < i15 || rect.bottom <= i15) && rect.bottom < rect2.bottom;
    }

    /* renamed from: V */
    public static int m9V(int i7, Rect rect, Rect rect2) {
        int i8;
        int i9;
        if (i7 == 17) {
            i8 = rect.left;
            i9 = rect2.right;
        } else if (i7 == 33) {
            i8 = rect.top;
            i9 = rect2.bottom;
        } else if (i7 == 66) {
            i8 = rect2.left;
            i9 = rect.right;
        } else {
            if (i7 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i8 = rect2.top;
            i9 = rect.bottom;
        }
        return Math.max(0, i8 - i9);
    }

    /* renamed from: W */
    public static int m10W(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024 A[LOOP:0: B:4:0x000b->B:15:0x0024, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[EDGE_INSN: B:20:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:4:0x000b->B:15:0x0024], SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p042f1.C0810j m11b(p011b1.C0453s r4, boolean r5) {
        /*
            b1.i0 r0 = r4.f2497w
            k0.c r0 = r0.f2400e
            int r1 = r0.f6081e
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L27
        Lb:
            if (r0 == 0) goto L27
            int r1 = r0.f6080d
            r1 = r1 & 8
            if (r1 == 0) goto L1e
            r1 = r0
        L14:
            if (r1 == 0) goto L1e
            boolean r3 = r1 instanceof p011b1.InterfaceC0462w0
            if (r3 == 0) goto L1c
            r2 = r1
            goto L27
        L1c:
            r1 = r2
            goto L14
        L1e:
            int r1 = r0.f6081e
            r1 = r1 & 8
            if (r1 == 0) goto L27
            k0.c r0 = r0.f6083g
            goto Lb
        L27:
            p193z5.AbstractC2326h.m5096b(r2)
            b1.w0 r2 = (p011b1.InterfaceC0462w0) r2
            k0.c r2 = (p081k0.AbstractC1173c) r2
            k0.c r0 = r2.f6079c
            f1.f r1 = r4.m1564k()
            p193z5.AbstractC2326h.m5096b(r1)
            f1.j r2 = new f1.j
            r2.<init>(r0, r5, r4, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.AbstractC0000a.m11b(b1.s, boolean):f1.j");
    }

    /* renamed from: c */
    public static final void m12c(int i7, List list) {
        int size = list.size();
        if (i7 < 0 || i7 >= size) {
            throw new IndexOutOfBoundsException("Index " + i7 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    /* renamed from: d */
    public static final void m13d(int i7, int i8, List list) {
        int size = list.size();
        if (i7 > i8) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i7 + ") is greater than toIndex (" + i8 + ").");
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(AbstractC2233g0.m4894a("fromIndex (", i7, ") is less than 0."));
        }
        if (i8 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is more than than the list size (" + size + ')');
    }

    /* renamed from: e */
    public static final Object[] m14e(Object[] objArr, int i7, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC1444j.m3475a0(objArr, objArr2, 0, i7, 6);
        AbstractC1444j.m3473Y(objArr, objArr2, i7 + 2, i7, objArr.length);
        objArr2[i7] = obj;
        objArr2[i7 + 1] = obj2;
        return objArr2;
    }

    /* renamed from: f */
    public static final Object[] m15f(Object[] objArr, int i7) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC1444j.m3475a0(objArr, objArr2, 0, i7, 6);
        AbstractC1444j.m3473Y(objArr, objArr2, i7, i7 + 2, objArr.length);
        return objArr2;
    }

    /* renamed from: g */
    public static final Object[] m16g(Object[] objArr, int i7) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC1444j.m3475a0(objArr, objArr2, 0, i7, 6);
        AbstractC1444j.m3473Y(objArr, objArr2, i7, i7 + 1, objArr.length);
        return objArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m17h(int r8, android.graphics.Rect r9, android.graphics.Rect r10, android.graphics.Rect r11) {
        /*
            boolean r0 = m19i(r8, r9, r10)
            boolean r1 = m19i(r8, r9, r11)
            if (r1 != 0) goto L75
            if (r0 != 0) goto Le
            goto L75
        Le:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r2 = 33
            r3 = 66
            r4 = 17
            r5 = 1
            if (r8 == r4) goto L3c
            if (r8 == r2) goto L35
            if (r8 == r3) goto L2e
            if (r8 != r1) goto L28
            int r6 = r9.bottom
            int r7 = r11.top
            if (r6 > r7) goto L74
            goto L42
        L28:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L2e:
            int r6 = r9.right
            int r7 = r11.left
            if (r6 > r7) goto L74
            goto L42
        L35:
            int r6 = r9.top
            int r7 = r11.bottom
            if (r6 < r7) goto L74
            goto L42
        L3c:
            int r6 = r9.left
            int r7 = r11.right
            if (r6 < r7) goto L74
        L42:
            if (r8 == r4) goto L74
            if (r8 != r3) goto L47
            goto L74
        L47:
            int r10 = m9V(r8, r9, r10)
            if (r8 == r4) goto L69
            if (r8 == r2) goto L64
            if (r8 == r3) goto L5f
            if (r8 != r1) goto L59
            int r8 = r11.bottom
            int r9 = r9.bottom
        L57:
            int r8 = r8 - r9
            goto L6e
        L59:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L5f:
            int r8 = r11.right
            int r9 = r9.right
            goto L57
        L64:
            int r8 = r9.top
            int r9 = r11.top
            goto L57
        L69:
            int r8 = r9.left
            int r9 = r11.left
            goto L57
        L6e:
            int r8 = java.lang.Math.max(r5, r8)
            if (r10 >= r8) goto L75
        L74:
            return r5
        L75:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.AbstractC0000a.m17h(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /* renamed from: h0 */
    public static void m18h0(Context context, String str) throws IOException {
        if (str.equals(HttpUrl.FRAGMENT_ENCODE_SET)) {
            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                xmlSerializerNewSerializer.startTag(null, "locales");
                xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                xmlSerializerNewSerializer.endTag(null, "locales");
                xmlSerializerNewSerializer.endDocument();
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
            } catch (Exception unused) {
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException | IOException unused3) {
        }
    }

    /* renamed from: i */
    public static boolean m19i(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: i0 */
    public static C0826b m20i0(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j7;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i7 = byteBufferDuplicate.getShort() & 65535;
        if (i7 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                j7 = -1;
                break;
            }
            int i9 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j7 = byteBufferDuplicate.getInt() & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i9) {
                break;
            }
            i8++;
        }
        if (j7 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j7 - byteBufferDuplicate.position())));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j8 = byteBufferDuplicate.getInt() & 4294967295L;
            for (int i10 = 0; i10 < j8; i10++) {
                int i11 = byteBufferDuplicate.getInt();
                long j9 = byteBufferDuplicate.getInt() & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i11 || 1701669481 == i11) {
                    byteBufferDuplicate.position((int) (j9 + j7));
                    C0826b c0826b = new C0826b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    c0826b.f5160d = byteBufferDuplicate;
                    c0826b.f5157a = iPosition;
                    int i12 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    c0826b.f5158b = i12;
                    c0826b.f5159c = ((ByteBuffer) c0826b.f5160d).getShort(i12);
                    return c0826b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [m5.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* renamed from: j */
    public static final boolean m21j(ArrayList arrayList) {
        ?? arrayList2;
        long j7;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = C1454t.f6719c;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iM3543U = AbstractC1447m.m3543U(arrayList);
                int i7 = 0;
                while (i7 < iM3543U) {
                    i7++;
                    Object obj2 = arrayList.get(i7);
                    C0810j c0810j = (C0810j) obj2;
                    C0810j c0810j2 = (C0810j) obj;
                    arrayList2.add(new C1535c(AbstractC1445k.m3508g(Math.abs(C1535c.m3660b(c0810j2.m2426e().m3664a()) - C1535c.m3660b(c0810j.m2426e().m3664a())), Math.abs(C1535c.m3661c(c0810j2.m2426e().m3664a()) - C1535c.m3661c(c0810j.m2426e().m3664a())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j7 = ((C1535c) AbstractC1446l.m3530d0(arrayList2)).f6906a;
            } else {
                if (arrayList2.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object objM3530d0 = AbstractC1446l.m3530d0(arrayList2);
                int iM3543U2 = AbstractC1447m.m3543U(arrayList2);
                if (1 <= iM3543U2) {
                    int i8 = 1;
                    while (true) {
                        objM3530d0 = new C1535c(C1535c.m3662d(((C1535c) objM3530d0).f6906a, ((C1535c) arrayList2.get(i8)).f6906a));
                        if (i8 == iM3543U2) {
                            break;
                        }
                        i8++;
                    }
                }
                j7 = ((C1535c) objM3530d0).f6906a;
            }
            if (C1535c.m3661c(j7) >= C1535c.m3660b(j7)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m22j0(android.content.Context r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.lang.String r1 = ""
            java.io.FileInputStream r2 = r8.openFileInput(r0)     // Catch: java.io.FileNotFoundException -> L5a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
        L15:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            r6 = 1
            if (r5 == r6) goto L41
            r6 = 3
            if (r5 != r6) goto L28
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            if (r7 <= r4) goto L41
            goto L28
        L26:
            r8 = move-exception
            goto L47
        L28:
            if (r5 == r6) goto L15
            r6 = 4
            if (r5 != r6) goto L2e
            goto L15
        L2e:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
            if (r5 == 0) goto L15
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L4d
        L41:
            if (r2 == 0) goto L50
        L43:
            r2.close()     // Catch: java.io.IOException -> L50
            goto L50
        L47:
            if (r2 == 0) goto L4c
            r2.close()     // Catch: java.io.IOException -> L4c
        L4c:
            throw r8
        L4d:
            if (r2 == 0) goto L50
            goto L43
        L50:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L57
            goto L5a
        L57:
            r8.deleteFile(r0)
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000a.AbstractC0000a.m22j0(android.content.Context):java.lang.String");
    }

    /* renamed from: k0 */
    public static int m23k0(float f7) {
        if (Float.isNaN(f7)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f7);
    }

    /* renamed from: l0 */
    public static void m24l0(ViewGroup viewGroup, float f7) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof C0529j) {
            ((C0529j) background).m1757l(f7);
        }
    }

    /* renamed from: m */
    public static int m25m(int i7) {
        int i8 = (i7 & (~(i7 >> 31))) - 255;
        return (i8 & (i8 >> 31)) + 255;
    }

    /* renamed from: m0 */
    public static final void m26m0(C0024x c0024x, int i7, int i8) {
        int i9 = 1 << i7;
        int i10 = c0024x.f54g;
        if ((i10 & i9) == 0) {
            c0024x.f54g = i9 | i10;
            c0024x.f50c[(c0024x.f51d - c0024x.m108f().f42a) + i7] = i8;
        } else {
            throw new IllegalStateException(("Already pushed argument " + c0024x.m108f().mo97b(i7)).toString());
        }
    }

    /* renamed from: n0 */
    public static void m27n0(C0697a c0697a, View view, float[] fArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = view.getClass();
        String str = "set" + c0697a.f4332b;
        try {
            int iM4899f = AbstractC2233g0.m4899f(c0697a.f4333c);
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z6 = true;
            switch (iM4899f) {
                case 0:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((m25m((int) (fArr[3] * 255.0f)) << 24) | (m25m((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m25m((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m25m((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iM25m = (m25m((int) (fArr[3] * 255.0f)) << 24) | (m25m((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m25m((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m25m((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iM25m);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + c0697a.f4332b);
                case 5:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z6 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z6));
                    return;
                case 6:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e7) {
            m4I(view);
            e7.printStackTrace();
        } catch (NoSuchMethodException e8) {
            m4I(view);
            e8.printStackTrace();
        } catch (InvocationTargetException e9) {
            e9.printStackTrace();
        }
    }

    /* renamed from: o0 */
    public static final void m28o0(C0024x c0024x, int i7, Object obj) {
        int i8 = 1 << i7;
        int i9 = c0024x.f55h;
        if ((i9 & i8) == 0) {
            c0024x.f55h = i8 | i9;
            c0024x.f52e[(c0024x.f53f - c0024x.m108f().f43b) + i7] = obj;
        } else {
            throw new IllegalStateException(("Already pushed argument " + c0024x.m108f().mo98c(i7)).toString());
        }
    }

    /* renamed from: p */
    public static double m29p(double d7, double d8, double d9) {
        if (d8 <= d9) {
            return d7 < d8 ? d8 : d7 > d9 ? d9 : d7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d9 + " is less than minimum " + d8 + '.');
    }

    /* renamed from: p0 */
    public static void m30p0(View view, C0529j c0529j) {
        C1505a c1505a = c0529j.f2921c.f2903b;
        if (c1505a == null || !c1505a.f6832a) {
            return;
        }
        float fM4346i = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            fM4346i += AbstractC1909n0.m4346i((View) parent);
        }
        C0528i c0528i = c0529j.f2921c;
        if (c0528i.f2913l != fM4346i) {
            c0528i.f2913l = fM4346i;
            c0529j.m1767v();
        }
    }

    /* renamed from: q */
    public static float m31q(float f7, float f8, float f9) {
        if (f8 <= f9) {
            return f7 < f8 ? f8 : f7 > f9 ? f9 : f7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f9 + " is less than minimum " + f8 + '.');
    }

    /* renamed from: q0 */
    public static void m32q0(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof C0529j) {
            m30p0(viewGroup, (C0529j) background);
        }
    }

    /* renamed from: r */
    public static int m33r(int i7, int i8, int i9) {
        if (i8 <= i9) {
            return i7 < i8 ? i8 : i7 > i9 ? i9 : i7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i9 + " is less than minimum " + i8 + '.');
    }

    /* renamed from: s */
    public static int m34s(C0345b1 c0345b1, AbstractC0227g abstractC0227g, View view, View view2, AbstractC0386p0 abstractC0386p0, boolean z6) {
        if (abstractC0386p0.m1367v() == 0 || c0345b1.m1260b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z6) {
            return Math.abs(AbstractC0386p0.m1337F(view) - AbstractC0386p0.m1337F(view2)) + 1;
        }
        return Math.min(abstractC0227g.mo821l(), abstractC0227g.mo811b(view2) - abstractC0227g.mo814e(view));
    }

    /* renamed from: s0 */
    public static final void m35s0(DialogC0773h dialogC0773h, AppCompatActivity appCompatActivity) {
        Window window = dialogC0773h.getWindow();
        if (window != null) {
            window.setFlags(8, 8);
        }
        dialogC0773h.show();
        Window window2 = dialogC0773h.getWindow();
        View decorView = window2 != null ? window2.getDecorView() : null;
        if (decorView != null) {
            decorView.setSystemUiVisibility(appCompatActivity.getWindow().getDecorView().getSystemUiVisibility());
        }
        Window window3 = dialogC0773h.getWindow();
        if (window3 != null) {
            window3.clearFlags(8);
        }
    }

    /* renamed from: t */
    public static int m36t(C0345b1 c0345b1, AbstractC0227g abstractC0227g, View view, View view2, AbstractC0386p0 abstractC0386p0, boolean z6, boolean z7) {
        if (abstractC0386p0.m1367v() == 0 || c0345b1.m1260b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z7 ? Math.max(0, (c0345b1.m1260b() - Math.max(AbstractC0386p0.m1337F(view), AbstractC0386p0.m1337F(view2))) - 1) : Math.max(0, Math.min(AbstractC0386p0.m1337F(view), AbstractC0386p0.m1337F(view2)));
        if (z6) {
            return Math.round((iMax * (Math.abs(abstractC0227g.mo811b(view2) - abstractC0227g.mo814e(view)) / (Math.abs(AbstractC0386p0.m1337F(view) - AbstractC0386p0.m1337F(view2)) + 1))) + (abstractC0227g.mo820k() - abstractC0227g.mo814e(view)));
        }
        return iMax;
    }

    /* renamed from: t0 */
    public static C0756b m37t0(C0758d c0758d, int i7) {
        AbstractC2326h.m5099e("<this>", c0758d);
        boolean z6 = i7 > 0;
        Integer numValueOf = Integer.valueOf(i7);
        if (!z6) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i8 = c0758d.f4817c;
        int i9 = c0758d.f4818d;
        if (c0758d.f4819e <= 0) {
            i7 = -i7;
        }
        return new C0756b(i8, i9, i7);
    }

    /* renamed from: u */
    public static int m38u(C0345b1 c0345b1, AbstractC0227g abstractC0227g, View view, View view2, AbstractC0386p0 abstractC0386p0, boolean z6) {
        if (abstractC0386p0.m1367v() == 0 || c0345b1.m1260b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z6) {
            return c0345b1.m1260b();
        }
        return (int) (((abstractC0227g.mo811b(view2) - abstractC0227g.mo814e(view)) / (Math.abs(AbstractC0386p0.m1337F(view) - AbstractC0386p0.m1337F(view2)) + 1)) * c0345b1.m1260b());
    }

    /* renamed from: v */
    public static C0243w m39v(Context context) {
        ProviderInfo providerInfo;
        C0482g0 c0482g0;
        ApplicationInfo applicationInfo;
        C0525f c0220c = Build.VERSION.SDK_INT >= 28 ? new C0220c(1) : new C0525f(1);
        PackageManager packageManager = context.getPackageManager();
        AbstractC1593j.m3777k("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            c0482g0 = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo807k = c0220c.mo807k(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo807k) {
                    arrayList.add(signature.toByteArray());
                }
                c0482g0 = new C0482g0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e7) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e7);
            }
        }
        if (c0482g0 == null) {
            return null;
        }
        return new C0243w(new C0242v(context, c0482g0));
    }

    /* renamed from: v0 */
    public static C0758d m40v0(int i7, int i8) {
        if (i8 > Integer.MIN_VALUE) {
            return new C0758d(i7, i8 - 1, 1);
        }
        C0758d c0758d = C0758d.f4824f;
        return C0758d.f4824f;
    }

    /* renamed from: w */
    public static AbstractC0000a m41w(int i7) {
        return i7 != 0 ? i7 != 1 ? new C0532m() : new C0523e() : new C0532m();
    }

    /* renamed from: x */
    public static C0546a m42x(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new C0546a(AbstractC0692e.m2229a(view));
        }
        return null;
    }

    /* renamed from: B */
    public abstract int mo43B();

    /* renamed from: C */
    public abstract int mo44C();

    /* renamed from: F */
    public abstract int mo45F();

    /* renamed from: G */
    public abstract int mo46G();

    /* renamed from: K */
    public abstract int mo47K(View view);

    /* renamed from: M */
    public abstract int mo48M(CoordinatorLayout coordinatorLayout);

    /* renamed from: N */
    public abstract int mo49N();

    /* renamed from: O */
    public int mo50O(View view) {
        return 0;
    }

    /* renamed from: P */
    public int mo51P() {
        return 0;
    }

    /* renamed from: S */
    public abstract boolean mo52S(float f7);

    /* renamed from: T */
    public abstract boolean mo53T(View view);

    /* renamed from: U */
    public abstract boolean mo54U(float f7, float f8);

    /* renamed from: Z */
    public abstract void mo57Z(Throwable th);

    /* renamed from: a0 */
    public abstract View mo58a0(int i7);

    /* renamed from: b0 */
    public abstract boolean mo59b0();

    /* renamed from: c0 */
    public abstract void mo60c0(C0245y c0245y);

    /* renamed from: e0 */
    public abstract void mo62e0(int i7);

    /* renamed from: f0 */
    public abstract void mo63f0(View view, int i7, int i8);

    /* renamed from: g0 */
    public abstract void mo64g0(View view, float f7, float f8);

    /* renamed from: k */
    public abstract int mo65k(ViewGroup.MarginLayoutParams marginLayoutParams);

    /* renamed from: l */
    public abstract float mo66l(int i7);

    /* renamed from: n */
    public abstract int mo67n(int i7, View view);

    /* renamed from: o */
    public abstract int mo68o(int i7, View view);

    /* renamed from: r0 */
    public abstract boolean mo69r0(View view, float f7);

    /* renamed from: u0 */
    public abstract boolean mo70u0(int i7, View view);

    /* renamed from: w0 */
    public abstract void mo71w0(ViewGroup.MarginLayoutParams marginLayoutParams, int i7);

    /* renamed from: x0 */
    public abstract void mo72x0(ViewGroup.MarginLayoutParams marginLayoutParams, int i7, int i8);

    /* renamed from: y */
    public abstract int mo73y(ViewGroup.MarginLayoutParams marginLayoutParams);

    /* renamed from: z */
    public abstract void mo74z(C0545z c0545z, float f7, float f8);

    /* renamed from: Y */
    public void mo56Y() {
    }

    /* renamed from: X */
    public void mo55X(int i7, int i8) {
    }

    /* renamed from: d0 */
    public void mo61d0(int i7, View view) {
    }
}
