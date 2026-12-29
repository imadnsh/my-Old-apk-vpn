package p000;

import android.adservices.measurement.MeasurementManager;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;

/* renamed from: sj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC13106sj0 {
    /* renamed from: A */
    public static /* bridge */ /* synthetic */ boolean m34381A(Object obj) {
        return obj instanceof JoinOrSplitGesture;
    }

    /* renamed from: B */
    public static /* bridge */ /* synthetic */ boolean m34382B(Object obj) {
        return obj instanceof DeleteGesture;
    }

    /* renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m34383C(Object obj) {
        return obj instanceof SelectRangeGesture;
    }

    /* renamed from: D */
    public static /* bridge */ /* synthetic */ boolean m34384D(Object obj) {
        return obj instanceof DeleteRangeGesture;
    }

    /* renamed from: d */
    public static /* bridge */ /* synthetic */ MeasurementManager m34388d(Object obj) {
        return (MeasurementManager) obj;
    }

    /* renamed from: j */
    public static /* bridge */ /* synthetic */ DeleteGesture m34394j(Object obj) {
        return (DeleteGesture) obj;
    }

    /* renamed from: k */
    public static /* bridge */ /* synthetic */ DeleteRangeGesture m34395k(Object obj) {
        return (DeleteRangeGesture) obj;
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ HandwritingGesture m34396l(Object obj) {
        return (HandwritingGesture) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ InsertGesture m34397m(Object obj) {
        return (InsertGesture) obj;
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ JoinOrSplitGesture m34398n(Object obj) {
        return (JoinOrSplitGesture) obj;
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ RemoveSpaceGesture m34399o(Object obj) {
        return (RemoveSpaceGesture) obj;
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ SelectGesture m34400p(Object obj) {
        return (SelectGesture) obj;
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ SelectRangeGesture m34401q(Object obj) {
        return (SelectRangeGesture) obj;
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ Class m34402r() {
        return MeasurementManager.class;
    }

    /* renamed from: w */
    public static /* bridge */ /* synthetic */ boolean m34407w(Object obj) {
        return obj instanceof InsertGesture;
    }

    /* renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m34410z(Object obj) {
        return obj instanceof RemoveSpaceGesture;
    }
}
