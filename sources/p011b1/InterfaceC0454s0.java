package p011b1;

import androidx.compose.p008ui.platform.InterfaceC0117c2;
import androidx.compose.p008ui.platform.InterfaceC0122d2;
import androidx.compose.p008ui.platform.InterfaceC0124e;
import androidx.compose.p008ui.platform.InterfaceC0131f1;
import androidx.compose.p008ui.platform.InterfaceC0146i2;
import androidx.compose.p008ui.platform.InterfaceC0174p2;
import p074j1.InterfaceC1104d;
import p074j1.InterfaceC1105e;
import p082k1.C1178c;
import p088l0.C1348g;
import p088l0.InterfaceC1344c;
import p096m0.InterfaceC1421a;
import p104n0.InterfaceC1488b;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p142s0.InterfaceC1838a;
import p149t0.InterfaceC1855b;
import p170w0.InterfaceC2058h;
import p188z0.AbstractC2297f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.s0 */
/* loaded from: classes.dex */
public interface InterfaceC0454s0 {
    InterfaceC0124e getAccessibilityManager();

    InterfaceC1344c getAutofill();

    C1348g getAutofillTree();

    InterfaceC0131f1 getClipboardManager();

    InterfaceC1585b getDensity();

    InterfaceC1421a getDragAndDropManager();

    InterfaceC1488b getFocusOwner();

    InterfaceC1105e getFontFamilyResolver();

    InterfaceC1104d getFontLoader();

    InterfaceC1838a getHapticFeedBack();

    InterfaceC1855b getInputModeManager();

    EnumC1594k getLayoutDirection();

    AbstractC2297f getPlacementScope();

    InterfaceC2058h getPointerIconService();

    C0453s getRoot();

    C0457u getSharedDrawScope();

    boolean getShowLayoutBounds();

    C0458u0 getSnapshotObserver();

    InterfaceC0117c2 getSoftwareKeyboardController();

    C1178c getTextInputService();

    InterfaceC0122d2 getTextToolbar();

    InterfaceC0146i2 getViewConfiguration();

    InterfaceC0174p2 getWindowInfo();

    boolean requestFocus();

    void setShowLayoutBounds(boolean z6);
}
