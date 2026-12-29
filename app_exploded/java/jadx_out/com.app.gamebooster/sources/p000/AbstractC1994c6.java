package p000;

import android.text.GraphemeClusterSegmentFinder;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;

/* renamed from: c6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract /* synthetic */ class AbstractC1994c6 {
    /* renamed from: A */
    public static /* bridge */ /* synthetic */ Class m10954A() {
        return DeleteGesture.class;
    }

    /* renamed from: B */
    public static /* bridge */ /* synthetic */ Class m10955B() {
        return JoinOrSplitGesture.class;
    }

    /* renamed from: C */
    public static /* bridge */ /* synthetic */ Class m10956C() {
        return InsertGesture.class;
    }

    /* renamed from: D */
    public static /* bridge */ /* synthetic */ Class m10957D() {
        return RemoveSpaceGesture.class;
    }

    /* renamed from: f */
    public static /* synthetic */ GraphemeClusterSegmentFinder m10963f(CharSequence charSequence, TextPaint textPaint) {
        return new GraphemeClusterSegmentFinder(charSequence, textPaint);
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ SegmentFinder m10964g(Object obj) {
        return (SegmentFinder) obj;
    }

    /* renamed from: h */
    public static /* bridge */ /* synthetic */ Class m10965h() {
        return SelectGesture.class;
    }

    /* renamed from: j */
    public static /* synthetic */ void m10967j() {
    }

    /* renamed from: y */
    public static /* bridge */ /* synthetic */ Class m10982y() {
        return SelectRangeGesture.class;
    }

    /* renamed from: z */
    public static /* bridge */ /* synthetic */ Class m10983z() {
        return DeleteRangeGesture.class;
    }
}
