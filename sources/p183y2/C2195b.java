package p183y2;

import android.database.Cursor;
import android.widget.Filter;
import p087l.ViewOnClickListenerC1325v2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y2.b */
/* loaded from: classes.dex */
public final class C2195b extends Filter {

    /* renamed from: a */
    public AbstractC2194a f9047a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC1325v2) this.f9047a).mo3258c((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r5) {
        /*
            r4 = this;
            y2.a r0 = r4.f9047a
            l.v2 r0 = (p087l.ViewOnClickListenerC1325v2) r0
            androidx.appcompat.widget.SearchView r1 = r0.f6459m
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            goto Lf
        Lb:
            java.lang.String r5 = r5.toString()
        Lf:
            int r2 = r1.getVisibility()
            r3 = 0
            if (r2 != 0) goto L29
            int r1 = r1.getWindowVisibility()
            if (r1 == 0) goto L1d
            goto L29
        L1d:
            android.app.SearchableInfo r1 = r0.f6460n     // Catch: java.lang.RuntimeException -> L29
            android.database.Cursor r5 = r0.m3262g(r1, r5)     // Catch: java.lang.RuntimeException -> L29
            if (r5 == 0) goto L29
            r5.getCount()     // Catch: java.lang.RuntimeException -> L29
            goto L2a
        L29:
            r5 = r3
        L2a:
            android.widget.Filter$FilterResults r0 = new android.widget.Filter$FilterResults
            r0.<init>()
            if (r5 == 0) goto L3a
            int r1 = r5.getCount()
            r0.count = r1
            r0.values = r5
            goto L3f
        L3a:
            r5 = 0
            r0.count = r5
            r0.values = r3
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p183y2.C2195b.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        AbstractC2194a abstractC2194a = this.f9047a;
        Cursor cursor = abstractC2194a.f9042e;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC1325v2) abstractC2194a).mo3257b((Cursor) obj);
    }
}
