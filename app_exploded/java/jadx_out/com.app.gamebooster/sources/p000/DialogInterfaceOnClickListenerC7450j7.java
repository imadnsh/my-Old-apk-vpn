package p000;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;
import androidx.fragment.app.FragmentActivity;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m32050d2 = {"Lj7;", "Landroidx/fragment/app/i;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "rh0", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@SuppressLint({"fragment_subclass_nonempty_constructor"})
/* renamed from: j7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DialogInterfaceOnClickListenerC7450j7 extends DialogInterfaceOnCancelListenerC1816i implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final DialogInterfaceOnClickListenerC8572zT f49809a;

    public DialogInterfaceOnClickListenerC7450j7() {
        this.f49809a = null;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AbstractC10379bz0.m10865q(dialogInterface, "dialog");
        DialogInterfaceOnClickListenerC8572zT dialogInterfaceOnClickListenerC8572zT = this.f49809a;
        if (dialogInterfaceOnClickListenerC8572zT != null) {
            dialogInterfaceOnClickListenerC8572zT.onClick(dialogInterface, i);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
    public final Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity requireActivity = requireActivity();
        AbstractC10379bz0.m10864p(requireActivity, "requireActivity(...)");
        Bundle requireArguments = requireArguments();
        AbstractC10379bz0.m10864p(requireArguments, "requireArguments(...)");
        TypedArray obtainStyledAttributes = requireActivity.obtainStyledAttributes(AbstractC10535cw1.f42928j);
        AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean hasValue = obtainStyledAttributes.hasValue(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        obtainStyledAttributes.recycle();
        if (!hasValue) {
            AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity);
            if (requireArguments.containsKey(C5126m4.i.f35925G0)) {
                String string = requireArguments.getString(C5126m4.i.f35925G0);
                R81.m6236m(string);
                builder.setCustomTitle(AbstractC12937rh0.m33928v(requireActivity, string));
            }
            if (requireArguments.containsKey("button_positive")) {
                builder.setPositiveButton(requireArguments.getString("button_positive"), this);
            }
            if (requireArguments.containsKey("button_negative")) {
                builder.setNegativeButton(requireArguments.getString("button_negative"), this);
            }
            if (requireArguments.containsKey("button_neutral")) {
                builder.setNeutralButton(requireArguments.getString("button_neutral"), this);
            }
            if (requireArguments.containsKey("message")) {
                builder.setMessage(requireArguments.getString("message"));
            }
            if (requireArguments.containsKey("items")) {
                builder.setItems(requireArguments.getCharSequenceArray("items"), this);
            }
            AlertDialog create = builder.create();
            AbstractC10379bz0.m10864p(create, "create(...)");
            return create;
        }
        C0942O6 c0942o6 = new C0942O6(requireActivity);
        boolean containsKey = requireArguments.containsKey(C5126m4.i.f35925G0);
        C0675K6 c0675k6 = c0942o6.f10645a;
        if (containsKey) {
            String string2 = requireArguments.getString(C5126m4.i.f35925G0);
            R81.m6236m(string2);
            c0675k6.f7641e = AbstractC12937rh0.m33928v(requireActivity, string2);
        }
        if (requireArguments.containsKey("button_positive")) {
            c0675k6.f7643g = requireArguments.getString("button_positive");
            c0675k6.f7644h = this;
        }
        if (requireArguments.containsKey("button_negative")) {
            c0675k6.f7645i = requireArguments.getString("button_negative");
            c0675k6.f7646j = this;
        }
        if (requireArguments.containsKey("button_neutral")) {
            c0675k6.f7647k = requireArguments.getString("button_neutral");
            c0675k6.f7648l = this;
        }
        if (requireArguments.containsKey("message")) {
            c0675k6.f7642f = requireArguments.getString("message");
        }
        if (requireArguments.containsKey("items")) {
            c0675k6.f7650n = requireArguments.getCharSequenceArray("items");
            c0675k6.f7652p = this;
        }
        DialogInterfaceC1008P6 create2 = c0942o6.create();
        AbstractC10379bz0.m10864p(create2, "create(...)");
        return create2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        AbstractC10379bz0.m10865q(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterfaceOnClickListenerC8572zT dialogInterfaceOnClickListenerC8572zT = this.f49809a;
        if (dialogInterfaceOnClickListenerC8572zT != null) {
            dialogInterfaceOnClickListenerC8572zT.onDismiss(dialogInterface);
        }
    }

    public DialogInterfaceOnClickListenerC7450j7(DialogInterfaceOnClickListenerC8572zT dialogInterfaceOnClickListenerC8572zT, Bundle bundle) {
        this.f49809a = dialogInterfaceOnClickListenerC8572zT;
        setArguments(bundle);
    }
}
