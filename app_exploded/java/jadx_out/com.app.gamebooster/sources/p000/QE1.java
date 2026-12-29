package p000;

import android.app.Activity;
import android.os.AsyncTask;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QE1 extends LinearLayout implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final InterfaceC0096BS f12346a;

    /* renamed from: b */
    public ListView f12347b;

    public QE1(Activity activity, InterfaceC0096BS interfaceC0096BS) {
        super(activity);
        this.f12346a = interfaceC0096BS;
        new ME1(this, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        NE1 ne1 = new NE1(this.f12346a);
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        C12425oZ1[] c12425oZ1Arr = new C12425oZ1[1];
        ListView listView = this.f12347b;
        if (listView == null) {
            AbstractC10379bz0.m10851d0("stackView");
            throw null;
        }
        Object item = listView.getAdapter().getItem(i);
        AbstractC10379bz0.m10863o(item, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.StackFrame");
        c12425oZ1Arr[0] = item;
        ne1.executeOnExecutor(executor, c12425oZ1Arr);
    }
}
