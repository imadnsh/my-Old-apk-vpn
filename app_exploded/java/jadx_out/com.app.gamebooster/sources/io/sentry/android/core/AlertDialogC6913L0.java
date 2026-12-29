package io.sentry.android.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.common.MimeTypes;
import io.sentry.AbstractC6855S1;
import io.sentry.C6826L;
import io.sentry.C6864U2;
import io.sentry.C6885a;
import io.sentry.C7259o2;
import io.sentry.C7319r2;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7182h0;
import io.sentry.InterfaceC7253n2;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7392h;
import java.lang.ref.WeakReference;
import p000.C0534I4;
import p000.C1141R4;
import p000.C9167Jn1;
import p000.CallableC6414d9;
import p000.ViewOnClickListenerC7924pv;

/* renamed from: io.sentry.android.core.L0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AlertDialogC6913L0 extends AlertDialog {

    /* renamed from: a */
    public boolean f47739a;

    /* renamed from: b */
    public C7307w f47740b;

    /* renamed from: c */
    public DialogInterface.OnDismissListener f47741c;

    /* renamed from: d */
    public final C7259o2 f47742d;

    /* renamed from: e */
    public C6903G0 f47743e;

    /* renamed from: f */
    public C6911K0 f47744f;

    /* renamed from: g */
    public C6926T f47745g;

    /* renamed from: h */
    public Uri f47746h;

    public AlertDialogC6913L0(Context context) {
        super(context, 0);
        Activity m30726a;
        this.f47739a = false;
        C7259o2 feedbackOptions = AbstractC6855S1.m30601d().mo30560j().getFeedbackOptions();
        C7259o2 c7259o2 = new C7259o2();
        c7259o2.f48897a = false;
        c7259o2.f48898b = true;
        c7259o2.f48899c = false;
        c7259o2.f48900d = true;
        c7259o2.f48901e = true;
        c7259o2.f48902f = true;
        c7259o2.f48903g = false;
        c7259o2.f48904h = true;
        c7259o2.f48897a = feedbackOptions.f48897a;
        c7259o2.f48898b = feedbackOptions.f48898b;
        c7259o2.f48899c = feedbackOptions.f48899c;
        c7259o2.f48900d = feedbackOptions.f48900d;
        c7259o2.f48901e = feedbackOptions.f48901e;
        c7259o2.f48902f = feedbackOptions.f48902f;
        c7259o2.f48903g = feedbackOptions.f48903g;
        c7259o2.f48904h = feedbackOptions.f48904h;
        c7259o2.f48905i = feedbackOptions.f48905i;
        c7259o2.f48906j = feedbackOptions.f48906j;
        this.f47742d = c7259o2;
        C7319r2.m31227d().m31228a("UserFeedbackWidget");
        C7259o2 feedbackOptions2 = AbstractC6855S1.m30601d().mo30560j().getFeedbackOptions();
        if (!c7259o2.f48903g || feedbackOptions2.f48905i.mo30596e() || (m30726a = m30726a(context)) == null) {
            return;
        }
        this.f47743e = new C6903G0(AbstractC6855S1.m30601d().mo30560j().getLogger());
        WeakReference weakReference = new WeakReference(m30726a);
        this.f47743e.m30714c(m30726a, new C6954g(2, this, weakReference));
        Application application = m30726a.getApplication();
        C6911K0 c6911k0 = new C6911K0(this, weakReference);
        this.f47744f = c6911k0;
        application.registerActivityLifecycleCallbacks(c6911k0);
    }

    /* renamed from: a */
    public static Activity m30726a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* renamed from: b */
    public static FeedbackShakeIntegration m30727b() {
        InterfaceC7253n2 interfaceC7253n2 = AbstractC6855S1.m30601d().mo30560j().getFeedbackOptions().f48905i;
        if (interfaceC7253n2 instanceof FeedbackShakeIntegration) {
            return (FeedbackShakeIntegration) interfaceC7253n2;
        }
        return null;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        C7279I mo30456C;
        super.onCreate(bundle);
        setContentView(2131559726);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
        setCancelable(this.f47739a);
        TextView textView = (TextView) findViewById(2131362521);
        ImageView imageView = (ImageView) findViewById(2131362520);
        final TextView textView2 = (TextView) findViewById(2131362524);
        final EditText editText = (EditText) findViewById(2131362518);
        final TextView textView3 = (TextView) findViewById(2131362523);
        final EditText editText2 = (EditText) findViewById(2131362517);
        final TextView textView4 = (TextView) findViewById(2131362522);
        final EditText editText3 = (EditText) findViewById(2131362516);
        Button button = (Button) findViewById(2131362514);
        Button button2 = (Button) findViewById(2131362513);
        final Button button3 = (Button) findViewById(2131362512);
        button3.setVisibility(8);
        final C7259o2 c7259o2 = this.f47742d;
        button3.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.H0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialogC6913L0 alertDialogC6913L0 = AlertDialogC6913L0.this;
                if (alertDialogC6913L0.f47746h != null) {
                    alertDialogC6913L0.f47746h = null;
                    c7259o2.getClass();
                    button3.setText("Add a screenshot");
                    return;
                }
                C6926T c6926t = alertDialogC6913L0.f47745g;
                if (c6926t != null) {
                    try {
                        C1141R4 c1141r4 = (C1141R4) c6926t.f47826a;
                        C0534I4 c0534i4 = C0534I4.f6173a;
                        C9167Jn1 c9167Jn1 = new C9167Jn1();
                        c9167Jn1.f7424a = c0534i4;
                        c1141r4.mo4619a(c9167Jn1);
                    } catch (LinkageError e) {
                        AbstractC6855S1.m30601d().mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to launch the screenshot picker.", e);
                    } catch (Throwable th) {
                        AbstractC7386b.m31280u(th);
                        AbstractC6855S1.m30601d().mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to launch the screenshot picker.", th);
                    }
                }
            }
        });
        if (c7259o2.f48902f) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (c7259o2.f48898b || c7259o2.f48897a) {
            textView2.setVisibility(0);
            editText.setVisibility(0);
            textView2.setText("Name");
            editText.setHint("Your Name");
            if (c7259o2.f48897a) {
                textView2.append(" (Required)");
            }
        } else {
            textView2.setVisibility(8);
            editText.setVisibility(8);
        }
        if (c7259o2.f48900d || c7259o2.f48899c) {
            textView3.setVisibility(0);
            editText2.setVisibility(0);
            textView3.setText("Email");
            editText2.setHint("your.email@example.org");
            if (c7259o2.f48899c) {
                textView3.append(" (Required)");
            }
        } else {
            textView3.setVisibility(8);
            editText2.setVisibility(8);
        }
        if (c7259o2.f48901e && (mo30456C = AbstractC6855S1.m30601d().getScope().mo30456C()) != null) {
            editText.setText(mo30456C.f48970c);
            editText2.setText(mo30456C.f48968a);
        }
        textView4.setText("Description");
        textView4.append(" (Required)");
        editText3.setHint("What's the bug? What did you expect?");
        textView.setText("Report a Bug");
        button.setText("Send Bug Report");
        button.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.I0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText editText4 = editText;
                String trim = editText4.getText().toString().trim();
                EditText editText5 = editText2;
                String trim2 = editText5.getText().toString().trim();
                EditText editText6 = editText3;
                String trim3 = editText6.getText().toString().trim();
                boolean isEmpty = trim.isEmpty();
                C7259o2 c7259o22 = c7259o2;
                if (isEmpty && c7259o22.f48897a) {
                    editText4.setError(textView2.getText());
                    return;
                }
                if (trim2.isEmpty() && c7259o22.f48899c) {
                    editText5.setError(textView3.getText());
                    return;
                }
                if (trim3.isEmpty()) {
                    editText6.setError(textView4.getText());
                    return;
                }
                C7292k c7292k = new C7292k(trim3);
                c7292k.f49067c = trim;
                c7292k.f49066b = trim2;
                AlertDialogC6913L0 alertDialogC6913L0 = AlertDialogC6913L0.this;
                C7307w c7307w = alertDialogC6913L0.f47740b;
                if (c7307w != null) {
                    c7292k.f49069e = c7307w;
                }
                C6826L c6826l = new C6826L();
                Uri uri = alertDialogC6913L0.f47746h;
                if (uri != null) {
                    try {
                        ContentResolver contentResolver = alertDialogC6913L0.getContext().getContentResolver();
                        String type = contentResolver.getType(uri);
                        if (type == null) {
                            type = MimeTypes.IMAGE_PNG;
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = "png";
                        }
                        c6826l.f47464b.add(new C6885a(new CallableC6414d9(21, contentResolver, uri), "screenshot.".concat(extensionFromMimeType), type));
                    } catch (Throwable th) {
                        AbstractC7386b.m31280u(th);
                        AbstractC6855S1.m30601d().mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to attach image to feedback.", th);
                    }
                }
                if (AbstractC6855S1.m30601d().mo30545A().mo30502j(c7292k, c6826l).equals(C7307w.f49159b)) {
                    c7259o22.getClass();
                } else {
                    Context context = alertDialogC6913L0.getContext();
                    c7259o22.getClass();
                    Toast.makeText(context, "Thank you for your report!", 0).show();
                }
                alertDialogC6913L0.cancel();
            }
        });
        button2.setText("Cancel");
        button2.setOnClickListener(new ViewOnClickListenerC7924pv(this, 22));
        setOnDismissListener(this.f47741c);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FeedbackShakeIntegration m30727b = m30727b();
        if (m30727b != null) {
            m30727b.m30710g(this);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        EditText editText = (EditText) findViewById(2131362516);
        editText.getText().clear();
        editText.setError(null);
        C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
        Button button = (Button) findViewById(2131362512);
        this.f47746h = null;
        C7259o2 c7259o2 = this.f47742d;
        c7259o2.getClass();
        button.setText("Add a screenshot");
        if (c7259o2.f48904h) {
            Activity m30726a = m30726a(getContext());
            if (m30726a != null) {
                c7259o2.f48906j.getClass();
                if (C7392h.m31293a(mo30560j, "androidx.activity.ComponentActivity") && C7392h.m31293a(mo30560j, "androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia")) {
                    try {
                        this.f47745g = C6926T.m30776c(m30726a, new C6948d(this, mo30560j, button));
                    } catch (LinkageError e) {
                        mo30560j.getLogger().mo30504f(EnumC7361t2.INFO, "androidx.activity is too old for the screenshot picker.", e);
                    } catch (Throwable th) {
                        AbstractC7386b.m31280u(th);
                        mo30560j.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to register the screenshot picker.", th);
                    }
                }
            }
            if (this.f47745g != null) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                mo30560j.getLogger().mo30505i(EnumC7361t2.WARNING, "Feedback screenshot button won't be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity.", new Object[0]);
            }
        }
        C7259o2 feedbackOptions = mo30560j.getFeedbackOptions();
        FeedbackShakeIntegration m30727b = m30727b();
        Activity m30726a2 = m30726a(getContext());
        if (m30727b != null && m30726a2 != null) {
            m30727b.f47697f.add(new C6945c0(m30726a2, this));
            m30727b.f47693b.m30715d();
        }
        feedbackOptions.getClass();
        mo30560j.getReplayController().mo30429C(Boolean.FALSE);
        this.f47740b = mo30560j.getReplayController().mo30436p();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        C6926T c6926t = this.f47745g;
        if (c6926t != null) {
            ((C1141R4) c6926t.f47826a).m6196b();
            this.f47745g = null;
        }
        FeedbackShakeIntegration m30727b = m30727b();
        if (m30727b != null) {
            m30727b.m30710g(this);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.f47739a = z;
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f47741c = onDismissListener;
        AbstractC6855S1.m30601d().mo30560j().getFeedbackOptions().getClass();
        super.setOnDismissListener(this.f47741c);
    }

    @Override // android.app.Dialog
    public final void show() {
        InterfaceC7182h0 m30601d = AbstractC6855S1.m30601d();
        C6864U2 mo30560j = m30601d.mo30560j();
        if (m30601d.isEnabled() && mo30560j.isEnabled()) {
            super.show();
        } else {
            mo30560j.getLogger().mo30505i(EnumC7361t2.WARNING, "Sentry is disabled. Feedback dialog won't be shown.", new Object[0]);
        }
    }
}
