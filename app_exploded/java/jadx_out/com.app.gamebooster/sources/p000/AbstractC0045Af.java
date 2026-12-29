package p000;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* renamed from: Af */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0045Af {
    /* renamed from: a */
    public static boolean m261a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC1216SE interfaceC1216SE;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC1216SE = new C0941O5(clipData, 3);
            } else {
                C1279TE c1279te = new C1279TE();
                c1279te.f14589b = clipData;
                c1279te.f14590c = 3;
                interfaceC1216SE = c1279te;
            }
            AbstractC13935xn2.m35853m(textView, interfaceC1216SE.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m262b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC1216SE interfaceC1216SE;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC1216SE = new C0941O5(clipData, 3);
        } else {
            C1279TE c1279te = new C1279TE();
            c1279te.f14589b = clipData;
            c1279te.f14590c = 3;
            interfaceC1216SE = c1279te;
        }
        AbstractC13935xn2.m35853m(view, interfaceC1216SE.build());
        return true;
    }
}
