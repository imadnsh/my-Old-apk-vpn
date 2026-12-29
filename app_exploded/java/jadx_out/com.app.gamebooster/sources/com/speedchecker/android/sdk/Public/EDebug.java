package com.speedchecker.android.sdk.Public;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import android.os.Process;
import androidx.core.content.FileProvider;
import com.safedk.android.utils.Logger;
import io.sentry.instrumentation.file.C7207e;
import io.sentry.instrumentation.file.C7209g;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.apache.commons.p027io.IOUtils;
import p000.C6646gi;
import p000.DialogInterfaceOnClickListenerC0841MY;
import p000.DialogInterfaceOnMultiChoiceClickListenerC0774LY;
import p000.RunnableC1464W3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EDebug {
    private static final String TAG = "MAIN_LOG";
    public static final String VISIBLE_LOG_TAG = "SPEEDCHECKER_SDK_LOG";
    private static final int chunkSize = 2048;
    private static File file;
    private static C7209g fileWriter;
    public static OLog outLog;

    public interface OLog {
        /* renamed from: l */
        void m27043l(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void _sendLogFiles(Activity activity, List<File> list) {
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (list != null && !list.isEmpty()) {
                for (File file2 : list) {
                    if (file2.isFile()) {
                        arrayList.add(FileProvider.m9579d(activity, file2, "com.speedchecker.android.sdk.logs.provider"));
                    }
                }
                Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
                intent.setType("vnd.android.cursor.dir/email");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                intent.putExtra("android.intent.extra.SUBJECT", "SDK logs");
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser(intent, "SDK Logs"));
                return;
            }
            activity.runOnUiThread(new RunnableC1464W3(activity, 14));
        } catch (Exception e) {
            m27040l(e);
        }
    }

    public static String getStackTraceString(Throwable th) {
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static void initWritableLogs(Context context) {
    }

    /* renamed from: l */
    public static synchronized void m27039l(String str, Object... objArr) {
        synchronized (EDebug.class) {
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        str = String.format(Locale.US, str, objArr);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m27038l(str);
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void sendLogFiles(Activity activity) {
        try {
            if (file == null) {
                m27038l("@ file == null Init writable EDebug before using!");
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("Choose files");
            File[] listFiles = file.getParentFile().listFiles();
            ArrayList arrayList = new ArrayList();
            for (File file2 : listFiles) {
                arrayList.add(file2.getName());
            }
            C6646gi c6646gi = new C6646gi(0);
            builder.setMultiChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), (boolean[]) null, new DialogInterfaceOnMultiChoiceClickListenerC0774LY(c6646gi));
            builder.setPositiveButton("OK", new DialogInterfaceOnClickListenerC0841MY(c6646gi, listFiles, activity));
            builder.setNegativeButton("Cancel", (DialogInterface.OnClickListener) null);
            builder.create().show();
        } catch (Exception e) {
            m27040l(e);
        }
    }

    public static void setSDKUserID(String str) {
    }

    private static synchronized void writeToLogFile(String str) {
        synchronized (EDebug.class) {
            try {
                if (file == null) {
                    return;
                }
                String str2 = "pid:" + Process.myPid() + " tid:" + Process.myTid() + " | " + str;
                try {
                    String str3 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS", Locale.US).format(new Date()) + ":[4.2.299]:" + str2 + IOUtils.LINE_SEPARATOR_UNIX;
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    if (fileWriter == null) {
                        fileWriter = new C7209g(new C7207e(C7207e.m31136c(file, null, true)));
                    }
                    fileWriter.write(str3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public static synchronized void m27042l(Throwable th, String str, Object... objArr) {
        synchronized (EDebug.class) {
            if (th != null) {
                try {
                    m27038l(getStackTraceString(th));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m27039l(str, objArr);
        }
    }

    /* renamed from: l */
    public static synchronized void m27041l(Throwable th, String str) {
        synchronized (EDebug.class) {
            if (th != null) {
                try {
                    m27038l(getStackTraceString(th));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m27038l(str);
        }
    }

    /* renamed from: l */
    public static synchronized void m27040l(Throwable th) {
        synchronized (EDebug.class) {
            m27038l(getStackTraceString(th));
        }
    }

    /* renamed from: l */
    public static synchronized void m27038l(String str) {
        synchronized (EDebug.class) {
            if (str != null) {
                if (!str.isEmpty()) {
                }
            }
        }
    }
}
