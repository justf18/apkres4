package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p062h5.C0959s;
import p062h5.C0963w;
import p072j.InterfaceC1086c;
import p078j5.ViewOnLayoutChangeListenerC1133a;
import p087l.C1288n2;
import p087l.C1308r2;
import p087l.C1312s1;
import p087l.C1313s2;
import p087l.C1317t2;
import p087l.InterfaceC1293o2;
import p087l.InterfaceC1298p2;
import p087l.InterfaceC1303q2;
import p087l.RunnableC1278l2;
import p087l.ViewOnClickListenerC1325v2;
import p087l.ViewOnFocusChangeListenerC1283m2;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p183y2.AbstractC2194a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC1086c {

    /* renamed from: i0 */
    public static final C1308r2 f404i0;

    /* renamed from: A */
    public C1317t2 f405A;

    /* renamed from: B */
    public final Rect f406B;

    /* renamed from: C */
    public final Rect f407C;

    /* renamed from: D */
    public final int[] f408D;

    /* renamed from: E */
    public final int[] f409E;

    /* renamed from: F */
    public final ImageView f410F;

    /* renamed from: G */
    public final Drawable f411G;

    /* renamed from: H */
    public final int f412H;

    /* renamed from: I */
    public final int f413I;

    /* renamed from: J */
    public final Intent f414J;

    /* renamed from: K */
    public final Intent f415K;

    /* renamed from: L */
    public final CharSequence f416L;

    /* renamed from: M */
    public View.OnFocusChangeListener f417M;

    /* renamed from: N */
    public View.OnClickListener f418N;

    /* renamed from: O */
    public boolean f419O;

    /* renamed from: P */
    public boolean f420P;

    /* renamed from: Q */
    public AbstractC2194a f421Q;

    /* renamed from: R */
    public boolean f422R;

    /* renamed from: S */
    public CharSequence f423S;

    /* renamed from: T */
    public boolean f424T;

    /* renamed from: U */
    public boolean f425U;

    /* renamed from: V */
    public int f426V;

    /* renamed from: W */
    public boolean f427W;

    /* renamed from: a0 */
    public CharSequence f428a0;

    /* renamed from: b0 */
    public boolean f429b0;

    /* renamed from: c0 */
    public int f430c0;

    /* renamed from: d0 */
    public SearchableInfo f431d0;

    /* renamed from: e0 */
    public Bundle f432e0;

    /* renamed from: f0 */
    public final RunnableC1278l2 f433f0;

    /* renamed from: g0 */
    public final RunnableC1278l2 f434g0;

    /* renamed from: h0 */
    public final WeakHashMap f435h0;

    /* renamed from: r */
    public final SearchAutoComplete f436r;

    /* renamed from: s */
    public final View f437s;

    /* renamed from: t */
    public final View f438t;

    /* renamed from: u */
    public final View f439u;

    /* renamed from: v */
    public final ImageView f440v;

    /* renamed from: w */
    public final ImageView f441w;

    /* renamed from: x */
    public final ImageView f442x;

    /* renamed from: y */
    public final ImageView f443y;

    /* renamed from: z */
    public final View f444z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: g */
        public int f445g;

        /* renamed from: h */
        public SearchView f446h;

        /* renamed from: i */
        public boolean f447i;

        /* renamed from: j */
        public final RunnableC0100d f448j;

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i7 = configuration.screenWidthDp;
            int i8 = configuration.screenHeightDp;
            if (i7 >= 960 && i8 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i7 < 600) {
                return (i7 < 640 || i8 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* renamed from: a */
        public final void m241a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC0099c.m271b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            C1308r2 c1308r2 = SearchView.f404i0;
            c1308r2.getClass();
            C1308r2.m3218a();
            Method method = c1308r2.f6406c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f445g <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f447i) {
                RunnableC0100d runnableC0100d = this.f448j;
                removeCallbacks(runnableC0100d);
                post(runnableC0100d);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z6, int i7, Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.onFocusChanged(z6, i7, rect);
            SearchView searchView = this.f446h;
            searchView.m240w(searchView.f420P);
            searchView.post(searchView.f433f0);
            if (searchView.f436r.hasFocus()) {
                searchView.m229l();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i7, KeyEvent keyEvent) {
            if (i7 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f446h.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i7, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.onWindowFocusChanged(z6);
            if (z6 && this.f446h.hasFocus() && getVisibility() == 0) {
                this.f447i = true;
                Context context = getContext();
                C1308r2 c1308r2 = SearchView.f404i0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    m241a();
                }
            }
        }

        public void setImeVisibility(boolean z6) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            RunnableC0100d runnableC0100d = this.f448j;
            if (!z6) {
                this.f447i = false;
                removeCallbacks(runnableC0100d);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f447i = true;
                    return;
                }
                this.f447i = false;
                removeCallbacks(runnableC0100d);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f446h = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i7) {
            super.setThreshold(i7);
            this.f445g = i7;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i7) {
            super(context, attributeSet, i7);
            this.f448j = new RunnableC0100d(this);
            this.f445g = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    static {
        C1308r2 c1308r2 = null;
        if (Build.VERSION.SDK_INT < 29) {
            C1308r2 c1308r22 = new C1308r2();
            c1308r22.f6404a = null;
            c1308r22.f6405b = null;
            c1308r22.f6406c = null;
            C1308r2.m3218a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                c1308r22.f6404a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                c1308r22.f6405b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                c1308r22.f6406c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            c1308r2 = c1308r22;
        }
        f404i0 = c1308r2;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f425U = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f436r;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f425U = false;
    }

    public int getImeOptions() {
        return this.f436r.getImeOptions();
    }

    public int getInputType() {
        return this.f436r.getInputType();
    }

    public int getMaxWidth() {
        return this.f426V;
    }

    public CharSequence getQuery() {
        return this.f436r.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f423S;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f431d0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f416L : getContext().getText(this.f431d0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f413I;
    }

    public int getSuggestionRowLayout() {
        return this.f412H;
    }

    public AbstractC2194a getSuggestionsAdapter() {
        return this.f421Q;
    }

    /* renamed from: j */
    public final Intent m227j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f428a0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f432e0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f431d0.getSearchActivity());
        return intent;
    }

    /* renamed from: k */
    public final Intent m228k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f432e0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* renamed from: l */
    public final void m229l() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i7 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f436r;
        if (i7 >= 29) {
            AbstractC0099c.m270a(searchAutoComplete);
            return;
        }
        C1308r2 c1308r2 = f404i0;
        c1308r2.getClass();
        C1308r2.m3218a();
        Method method = c1308r2.f6404a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        c1308r2.getClass();
        C1308r2.m3218a();
        Method method2 = c1308r2.f6405b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: m */
    public final void m230m() {
        SearchAutoComplete searchAutoComplete = this.f436r;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText(HttpUrl.FRAGMENT_ENCODE_SET);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f419O) {
            clearFocus();
            m240w(true);
        }
    }

    /* renamed from: n */
    public final void m231n(int i7) {
        String strM3255h;
        Cursor cursor = this.f421Q.f9042e;
        if (cursor != null && cursor.moveToPosition(i7)) {
            Intent intentM227j = null;
            try {
                try {
                    int i8 = ViewOnClickListenerC1325v2.f6455z;
                    String strM3255h2 = ViewOnClickListenerC1325v2.m3255h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (strM3255h2 == null) {
                        strM3255h2 = this.f431d0.getSuggestIntentAction();
                    }
                    if (strM3255h2 == null) {
                        strM3255h2 = "android.intent.action.SEARCH";
                    }
                    String strM3255h3 = ViewOnClickListenerC1325v2.m3255h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (strM3255h3 == null) {
                        strM3255h3 = this.f431d0.getSuggestIntentData();
                    }
                    if (strM3255h3 != null && (strM3255h = ViewOnClickListenerC1325v2.m3255h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        strM3255h3 = strM3255h3 + "/" + Uri.encode(strM3255h);
                    }
                    intentM227j = m227j(strM3255h2, strM3255h3 == null ? null : Uri.parse(strM3255h3), ViewOnClickListenerC1325v2.m3255h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC1325v2.m3255h(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                    cursor.getPosition();
                }
            } catch (RuntimeException unused2) {
            }
            if (intentM227j != null) {
                try {
                    getContext().startActivity(intentM227j);
                } catch (RuntimeException unused3) {
                    intentM227j.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f436r;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    /* renamed from: o */
    public final void m232o(int i7) {
        Editable text = this.f436r.getText();
        Cursor cursor = this.f421Q.f9042e;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i7)) {
            setQuery(text);
            return;
        }
        String strMo3258c = this.f421Q.mo3258c(cursor);
        if (strMo3258c != null) {
            setQuery(strMo3258c);
        } else {
            setQuery(text);
        }
    }

    @Override // p072j.InterfaceC1086c
    public final void onActionViewCollapsed() {
        setQuery(HttpUrl.FRAGMENT_ENCODE_SET, false);
        clearFocus();
        m240w(true);
        this.f436r.setImeOptions(this.f430c0);
        this.f429b0 = false;
    }

    @Override // p072j.InterfaceC1086c
    public final void onActionViewExpanded() {
        if (this.f429b0) {
            return;
        }
        this.f429b0 = true;
        SearchAutoComplete searchAutoComplete = this.f436r;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f430c0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f433f0);
        post(this.f434g0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        if (z6) {
            SearchAutoComplete searchAutoComplete = this.f436r;
            int[] iArr = this.f408D;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f409E;
            getLocationInWindow(iArr2);
            int i11 = iArr[1] - iArr2[1];
            int i12 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i12;
            int height = searchAutoComplete.getHeight() + i11;
            Rect rect = this.f406B;
            rect.set(i12, i11, width, height);
            int i13 = rect.left;
            int i14 = rect.right;
            int i15 = i10 - i8;
            Rect rect2 = this.f407C;
            rect2.set(i13, 0, i14, i15);
            C1317t2 c1317t2 = this.f405A;
            if (c1317t2 == null) {
                C1317t2 c1317t22 = new C1317t2(rect2, rect, searchAutoComplete);
                this.f405A = c1317t22;
                setTouchDelegate(c1317t22);
            } else {
                c1317t2.f6433b.set(rect2);
                Rect rect3 = c1317t2.f6435d;
                rect3.set(rect2);
                int i16 = -c1317t2.f6436e;
                rect3.inset(i16, i16);
                c1317t2.f6434c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9;
        if (this.f420P) {
            super.onMeasure(i7, i8);
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == Integer.MIN_VALUE) {
            int i10 = this.f426V;
            size = i10 > 0 ? Math.min(i10, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f426V;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i9 = this.f426V) > 0) {
            size = Math.min(i9, size);
        }
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1313s2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1313s2 c1313s2 = (C1313s2) parcelable;
        super.onRestoreInstanceState(c1313s2.f90c);
        m240w(c1313s2.f6425e);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1313s2 c1313s2 = new C1313s2(super.onSaveInstanceState());
        c1313s2.f6425e = this.f420P;
        return c1313s2;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        post(this.f433f0);
    }

    /* renamed from: p */
    public final void m233p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* renamed from: q */
    public final void m234q() {
        SearchAutoComplete searchAutoComplete = this.f436r;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f431d0 != null) {
            getContext().startActivity(m227j("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    /* renamed from: r */
    public final void m235r() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f436r.getText());
        int i7 = (!zIsEmpty || (this.f419O && !this.f429b0)) ? 0 : 8;
        ImageView imageView = this.f442x;
        imageView.setVisibility(i7);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i7, Rect rect) {
        if (this.f425U || !isFocusable()) {
            return false;
        }
        if (this.f420P) {
            return super.requestFocus(i7, rect);
        }
        boolean zRequestFocus = this.f436r.requestFocus(i7, rect);
        if (zRequestFocus) {
            m240w(false);
        }
        return zRequestFocus;
    }

    /* renamed from: s */
    public final void m236s() {
        int[] iArr = this.f436r.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f438t.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f439u.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f432e0 = bundle;
    }

    public void setIconified(boolean z6) {
        if (z6) {
            m230m();
            return;
        }
        m240w(false);
        SearchAutoComplete searchAutoComplete = this.f436r;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f418N;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z6) {
        if (this.f419O == z6) {
            return;
        }
        this.f419O = z6;
        m240w(z6);
        m237t();
    }

    public void setImeOptions(int i7) {
        this.f436r.setImeOptions(i7);
    }

    public void setInputType(int i7) {
        this.f436r.setInputType(i7);
    }

    public void setMaxWidth(int i7) {
        this.f426V = i7;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f417M = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f418N = onClickListener;
    }

    public void setQuery(CharSequence charSequence, boolean z6) {
        SearchAutoComplete searchAutoComplete = this.f436r;
        searchAutoComplete.setText(charSequence);
        if (charSequence != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f428a0 = charSequence;
        }
        if (!z6 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m234q();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f423S = charSequence;
        m237t();
    }

    public void setQueryRefinementEnabled(boolean z6) {
        this.f424T = z6;
        AbstractC2194a abstractC2194a = this.f421Q;
        if (abstractC2194a instanceof ViewOnClickListenerC1325v2) {
            ((ViewOnClickListenerC1325v2) abstractC2194a).f6464r = z6 ? 2 : 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.f431d0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f436r
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.f431d0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.f431d0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.f431d0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            y2.a r7 = r6.f421Q
            if (r7 == 0) goto L3b
            r7.mo3257b(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.f431d0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            l.v2 r7 = new l.v2
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.f431d0
            java.util.WeakHashMap r5 = r6.f435h0
            r7.<init>(r3, r6, r4, r5)
            r6.f421Q = r7
            r2.setAdapter(r7)
            y2.a r7 = r6.f421Q
            l.v2 r7 = (p087l.ViewOnClickListenerC1325v2) r7
            boolean r3 = r6.f424T
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.f6464r = r3
        L62:
            r6.m237t()
        L65:
            android.app.SearchableInfo r7 = r6.f431d0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.f431d0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.f414J
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.f431d0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.f415K
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.f427W = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.f420P
            r6.m240w(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z6) {
        this.f422R = z6;
        m240w(this.f420P);
    }

    public void setSuggestionsAdapter(AbstractC2194a abstractC2194a) {
        this.f421Q = abstractC2194a;
        this.f436r.setAdapter(abstractC2194a);
    }

    /* renamed from: t */
    public final void m237t() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        boolean z6 = this.f419O;
        SearchAutoComplete searchAutoComplete = this.f436r;
        if (z6 && (drawable = this.f411G) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    /* renamed from: u */
    public final void m238u() {
        this.f439u.setVisibility(((this.f422R || this.f427W) && !this.f420P && (this.f441w.getVisibility() == 0 || this.f443y.getVisibility() == 0)) ? 0 : 8);
    }

    /* renamed from: v */
    public final void m239v(boolean z6) {
        boolean z7 = this.f422R;
        this.f441w.setVisibility((!z7 || !(z7 || this.f427W) || this.f420P || !hasFocus() || (!z6 && this.f427W)) ? 8 : 0);
    }

    /* renamed from: w */
    public final void m240w(boolean z6) {
        this.f420P = z6;
        int i7 = 8;
        int i8 = z6 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f436r.getText());
        this.f440v.setVisibility(i8);
        m239v(!zIsEmpty);
        this.f437s.setVisibility(z6 ? 8 : 0);
        ImageView imageView = this.f410F;
        imageView.setVisibility((imageView.getDrawable() == null || this.f419O) ? 8 : 0);
        m235r();
        if (this.f427W && !this.f420P && zIsEmpty) {
            this.f441w.setVisibility(8);
            i7 = 0;
        }
        this.f443y.setVisibility(i7);
        m238u();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f406B = new Rect();
        this.f407C = new Rect();
        this.f408D = new int[2];
        this.f409E = new int[2];
        this.f433f0 = new RunnableC1278l2(this, 0);
        this.f434g0 = new RunnableC1278l2(this, 1);
        this.f435h0 = new WeakHashMap();
        ViewOnClickListenerC0097a viewOnClickListenerC0097a = new ViewOnClickListenerC0097a(this);
        ViewOnKeyListenerC0098b viewOnKeyListenerC0098b = new ViewOnKeyListenerC0098b(this);
        C1288n2 c1288n2 = new C1288n2(this);
        C0959s c0959s = new C0959s(2, this);
        C1312s1 c1312s1 = new C1312s1(1, this);
        C0963w c0963w = new C0963w(this, 1);
        int[] iArr = AbstractC0735a.f4733w;
        C0241u c0241uM845P = C0241u.m845P(context, attributeSet, iArr, i7);
        AbstractC1945z0.m4473o(this, context, iArr, attributeSet, (TypedArray) c0241uM845P.f1450e, i7);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        layoutInflaterFrom.inflate(typedArray.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f436r = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f437s = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f438t = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f439u = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f440v = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f441w = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f442x = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f443y = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f410F = imageView5;
        AbstractC1889h0.m4286q(viewFindViewById, c0241uM845P.m847A(20));
        AbstractC1889h0.m4286q(viewFindViewById2, c0241uM845P.m847A(25));
        imageView.setImageDrawable(c0241uM845P.m847A(23));
        imageView2.setImageDrawable(c0241uM845P.m847A(15));
        imageView3.setImageDrawable(c0241uM845P.m847A(12));
        imageView4.setImageDrawable(c0241uM845P.m847A(28));
        imageView5.setImageDrawable(c0241uM845P.m847A(23));
        this.f411G = c0241uM845P.m847A(22);
        AbstractC0836a.m2483c0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f412H = typedArray.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f413I = typedArray.getResourceId(13, 0);
        imageView.setOnClickListener(viewOnClickListenerC0097a);
        imageView3.setOnClickListener(viewOnClickListenerC0097a);
        imageView2.setOnClickListener(viewOnClickListenerC0097a);
        imageView4.setOnClickListener(viewOnClickListenerC0097a);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0097a);
        searchAutoComplete.addTextChangedListener(c0963w);
        searchAutoComplete.setOnEditorActionListener(c1288n2);
        searchAutoComplete.setOnItemClickListener(c0959s);
        searchAutoComplete.setOnItemSelectedListener(c1312s1);
        searchAutoComplete.setOnKeyListener(viewOnKeyListenerC0098b);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1283m2(this));
        setIconifiedByDefault(typedArray.getBoolean(18, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f416L = typedArray.getText(14);
        this.f423S = typedArray.getText(21);
        int i8 = typedArray.getInt(6, -1);
        if (i8 != -1) {
            setImeOptions(i8);
        }
        int i9 = typedArray.getInt(5, -1);
        if (i9 != -1) {
            setInputType(i9);
        }
        setFocusable(typedArray.getBoolean(1, true));
        c0241uM845P.m863S();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f414J = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f415K = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f444z = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1133a(1, this));
        }
        m240w(this.f419O);
        m237t();
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f436r;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public void setOnCloseListener(InterfaceC1293o2 interfaceC1293o2) {
    }

    public void setOnQueryTextListener(InterfaceC1298p2 interfaceC1298p2) {
    }

    public void setOnSuggestionListener(InterfaceC1303q2 interfaceC1303q2) {
    }
}
