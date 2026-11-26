package androidx.emoji2.text;

import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C0589m;
import com.google.android.material.navigation.NavigationBarItemView;
import java.util.ArrayList;
import java.util.List;
import p001a0.C0001a;
import p030d5.AbstractC0731c;
import p083k2.AbstractC1181b;
import p121p1.AbstractC1593j;
import p166v3.C2042m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.j */
/* loaded from: classes.dex */
public final class RunnableC0230j implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f1417c;

    /* renamed from: d */
    public int f1418d;

    /* renamed from: e */
    public final Object f1419e;

    public /* synthetic */ RunnableC0230j(int i7, int i8, Object obj) {
        this.f1417c = i8;
        this.f1419e = obj;
        this.f1418d = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0386p0 abstractC0386p0;
        AbstractC0386p0 abstractC0386p02;
        int i7 = this.f1417c;
        Object obj = this.f1419e;
        switch (i7) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i8 = 0;
                if (this.f1418d == 1) {
                    while (i8 < size) {
                        ((AbstractC0229i) arrayList.get(i8)).mo826b();
                        i8++;
                    }
                    break;
                } else {
                    while (i8 < size) {
                        ((AbstractC0229i) arrayList.get(i8)).mo825a();
                        i8++;
                    }
                    break;
                }
            case 1:
                RecyclerView recyclerView = ((C0589m) obj).f3406a0;
                int i9 = this.f1418d;
                if (!recyclerView.f1909x && (abstractC0386p0 = recyclerView.f1891o) != null) {
                    abstractC0386p0.mo1136x0(recyclerView, i9);
                    break;
                }
                break;
            case 2:
                ((AbstractC0731c) obj).f4685i.m1696B(this.f1418d, 4);
                break;
            case 3:
                int i10 = this.f1418d;
                AbstractC1181b abstractC1181b = (AbstractC1181b) ((C0001a) obj).f9d;
                if (abstractC1181b != null) {
                    abstractC1181b.mo3078g(i10);
                    break;
                }
                break;
            case 4:
                int i11 = this.f1418d;
                int[] iArr = NavigationBarItemView.f3577I;
                ((NavigationBarItemView) obj).m1987i(i11);
                break;
            default:
                RecyclerView recyclerView2 = (RecyclerView) obj;
                int i12 = this.f1418d;
                if (!recyclerView2.f1909x && (abstractC0386p02 = recyclerView2.f1891o) != null) {
                    abstractC0386p02.mo1136x0(recyclerView2, i12);
                    break;
                }
                break;
        }
    }

    public RunnableC0230j(int i7, C2042m c2042m) {
        this.f1417c = 5;
        this.f1418d = i7;
        this.f1419e = c2042m;
    }

    public RunnableC0230j(List list, int i7, Throwable th) {
        this.f1417c = 0;
        AbstractC1593j.m3777k("initCallbacks cannot be null", list);
        this.f1419e = new ArrayList(list);
        this.f1418d = i7;
    }

    public RunnableC0230j(AbstractC0731c abstractC0731c) {
        this.f1417c = 2;
        this.f1419e = abstractC0731c;
        this.f1418d = -1;
    }
}
