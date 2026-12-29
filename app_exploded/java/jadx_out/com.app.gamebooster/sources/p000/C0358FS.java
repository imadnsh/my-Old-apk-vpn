package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.DevSettingsActivity;
import com.facebook.react.devsupport.HMRClient;
import com.safedk.android.utils.Logger;
import com.swmansion.reanimated.nativeProxy.NativeProxyCommon;

/* renamed from: FS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0358FS implements InterfaceC8102sS {

    /* renamed from: a */
    public final /* synthetic */ int f4251a;

    /* renamed from: b */
    public final /* synthetic */ Object f4252b;

    public /* synthetic */ C0358FS(Object obj, int i) {
        this.f4251a = i;
        this.f4252b = obj;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC8102sS
    /* renamed from: a */
    public final void mo2284a() {
        int i = this.f4251a;
        Object obj = this.f4252b;
        switch (i) {
            case 0:
                AbstractC0622JS abstractC0622JS = (AbstractC0622JS) obj;
                SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS = abstractC0622JS.f7147g;
                SharedPreferences sharedPreferences = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.f53997b;
                SharedPreferences sharedPreferences2 = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.f53997b;
                if (!sharedPreferences.getBoolean("js_dev_mode_debug", true) && sharedPreferences2.getBoolean("hot_module_replacement", true)) {
                    Context context = abstractC0622JS.f7141a;
                    Toast.makeText(context, context.getString(2131951746), 1).show();
                    sharedPreferences2.edit().putBoolean("hot_module_replacement", false).apply();
                }
                ((C7983qq) abstractC0622JS).mo622u();
                break;
            case 1:
                AbstractC0622JS abstractC0622JS2 = (AbstractC0622JS) obj;
                Activity m8097a = abstractC0622JS2.f7142b.m8097a();
                if (m8097a != null && !m8097a.isFinishing()) {
                    SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS2 = abstractC0622JS2.f7147g;
                    final C7647m c7647m = new C7647m(abstractC0622JS2, 21);
                    AbstractC10379bz0.m10865q(sharedPreferencesOnSharedPreferenceChangeListenerC7806oS2, "devSettings");
                    C1320Ts c1320Ts = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS2.f53998c;
                    String m7123Y = c1320Ts.m7123Y();
                    c1320Ts.m7139i0("");
                    String m7123Y2 = c1320Ts.m7123Y();
                    c1320Ts.m7139i0(m7123Y);
                    LinearLayout linearLayout = new LinearLayout(m8097a);
                    linearLayout.setOrientation(1);
                    int i2 = (int) (4 * m8097a.getResources().getDisplayMetrics().density);
                    int i3 = (int) (16 * m8097a.getResources().getDisplayMetrics().density);
                    linearLayout.setPadding(i3, i3, i3, i3);
                    TextView textView = new TextView(m8097a);
                    textView.setText(m8097a.getString(2131951734));
                    textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    final EditText editText = new EditText(m8097a);
                    editText.setInputType(1);
                    editText.setHint(m8097a.getString(2131951733));
                    editText.setBackgroundResource(R.drawable.edit_text);
                    editText.setHintTextColor(-3355444);
                    editText.setTextColor(-16777216);
                    editText.setText(m7123Y);
                    Button button = new Button(m8097a);
                    button.setText(m7123Y2);
                    button.setTextSize(12.0f);
                    button.setAllCaps(false);
                    button.setOnClickListener(new ViewOnClickListenerC7771nv(0, editText, m7123Y2));
                    V81 v81 = V81.f16062c;
                    String str = m8097a.getResources().getString(2131952209) + ":" + m8097a.getResources().getInteger(2131427405);
                    Button button2 = new Button(m8097a);
                    button2.setText(str);
                    button2.setTextSize(12.0f);
                    button2.setAllCaps(false);
                    button2.setOnClickListener(new ViewOnClickListenerC7771nv(1, editText, str));
                    LinearLayout linearLayout2 = new LinearLayout(m8097a);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    linearLayout2.addView(button);
                    linearLayout2.addView(button2);
                    TextView textView2 = new TextView(m8097a);
                    textView2.setText(m8097a.getString(2131951735, V81.m7575j(m8097a)));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, i2, 0, i3);
                    textView2.setLayoutParams(layoutParams);
                    Button button3 = new Button(m8097a);
                    button3.setText(m8097a.getString(2131951731));
                    Button button4 = new Button(m8097a);
                    button4.setText(m8097a.getString(2131951732));
                    linearLayout.addView(textView);
                    linearLayout.addView(editText);
                    linearLayout.addView(linearLayout2);
                    linearLayout.addView(textView2);
                    linearLayout.addView(button3);
                    linearLayout.addView(button4);
                    final AlertDialog create = new AlertDialog.Builder(m8097a).setTitle(m8097a.getString(2131951730)).setView(linearLayout).create();
                    button3.setOnClickListener(new View.OnClickListener() { // from class: ov
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            String obj2 = editText.getText().toString();
                            AbstractC0622JS abstractC0622JS3 = (AbstractC0622JS) C7647m.this.f52007b;
                            AbstractC10379bz0.m10865q(obj2, "host");
                            abstractC0622JS3.f7147g.f53998c.m7139i0(obj2);
                            ((C7983qq) abstractC0622JS3).mo622u();
                            create.dismiss();
                        }
                    });
                    button4.setOnClickListener(new ViewOnClickListenerC7924pv(create, 0));
                    create.show();
                    break;
                } else {
                    AbstractC13498v50.m35062h("ReactNative", "Unable to launch change bundle location because react activity is not available");
                    break;
                }
                break;
            case 2:
                AbstractC0622JS abstractC0622JS3 = (AbstractC0622JS) obj;
                abstractC0622JS3.f7147g.f53997b.edit().putBoolean("inspector_debug", !r1.f53997b.getBoolean("inspector_debug", false)).apply();
                abstractC0622JS3.f7142b.m8098b();
                break;
            case 3:
                AbstractC0622JS abstractC0622JS4 = (AbstractC0622JS) obj;
                SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS3 = abstractC0622JS4.f7147g;
                boolean z = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS3.f53997b.getBoolean("hot_module_replacement", true);
                SharedPreferences sharedPreferences3 = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS3.f53997b;
                SharedPreferences sharedPreferences4 = sharedPreferencesOnSharedPreferenceChangeListenerC7806oS3.f53997b;
                sharedPreferences3.edit().putBoolean("hot_module_replacement", !z).apply();
                ReactContext reactContext = abstractC0622JS4.f7146f;
                if (reactContext != null) {
                    if (z) {
                        HMRClient hMRClient = (HMRClient) reactContext.getJSModule(HMRClient.class);
                        if (hMRClient != null) {
                            hMRClient.disable();
                        }
                    } else {
                        HMRClient hMRClient2 = (HMRClient) reactContext.getJSModule(HMRClient.class);
                        if (hMRClient2 != null) {
                            hMRClient2.enable();
                        }
                    }
                }
                if (!z && !sharedPreferences4.getBoolean("js_dev_mode_debug", true)) {
                    Context context2 = abstractC0622JS4.f7141a;
                    Toast.makeText(context2, context2.getString(2131951747), 1).show();
                    sharedPreferences4.edit().putBoolean("js_dev_mode_debug", true).apply();
                    ((C7983qq) abstractC0622JS4).mo622u();
                    break;
                }
                break;
            case 4:
                AbstractC0622JS abstractC0622JS5 = (AbstractC0622JS) obj;
                SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS4 = abstractC0622JS5.f7147g;
                if (!sharedPreferencesOnSharedPreferenceChangeListenerC7806oS4.f53997b.getBoolean("fps_debug", false)) {
                    Activity m8097a2 = abstractC0622JS5.f7142b.m8097a();
                    if (m8097a2 == null) {
                        AbstractC13498v50.m35062h("ReactNative", "Unable to get reference to react activity");
                    } else if (!Settings.canDrawOverlays(m8097a2)) {
                        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + m8097a2.getPackageName()));
                        intent.setFlags(268435456);
                        AbstractC13498v50.m35073s("ReactNative", "Overlay permissions needs to be granted in order for react native apps to run in dev mode");
                        PackageManager packageManager = m8097a2.getPackageManager();
                        if (packageManager != null && intent.resolveActivity(packageManager) != null) {
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(m8097a2, intent);
                        }
                    }
                }
                sharedPreferencesOnSharedPreferenceChangeListenerC7806oS4.f53997b.edit().putBoolean("fps_debug", !sharedPreferencesOnSharedPreferenceChangeListenerC7806oS4.f53997b.getBoolean("fps_debug", false)).apply();
                break;
            case 5:
                AbstractC0622JS abstractC0622JS6 = (AbstractC0622JS) obj;
                Intent intent2 = new Intent(abstractC0622JS6.f7141a, (Class<?>) DevSettingsActivity.class);
                intent2.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(abstractC0622JS6.f7141a, intent2);
                break;
            default:
                ((NativeProxyCommon) obj).toggleSlowAnimations();
                break;
        }
    }
}
