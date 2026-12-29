package p000;

import android.content.ClipData;
import android.content.ClipDescription;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetStringOptions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: oy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7859oy implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f54444a;

    /* renamed from: b */
    public final /* synthetic */ C8071ry f54445b;

    public /* synthetic */ C7859oy(C8071ry c8071ry, int i) {
        this.f54444a = i;
        this.f54445b = c8071ry;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String obj2;
        ClipData newPlainText;
        int i = this.f54444a;
        String str = null;
        C8071ry c8071ry = this.f54445b;
        boolean z = false;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                GetStringOptions getStringOptions = (GetStringOptions) objArr[0];
                ClipData.Item m34042d = C8071ry.m34042d(c8071ry, c8071ry.m34043e());
                int i2 = AbstractC7774ny.f53667a[getStringOptions.getPreferredFormat().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (m34042d != null) {
                        str = m34042d.coerceToHtmlText(c8071ry.m34044f());
                    }
                } else if (m34042d != null) {
                    ReactApplicationContext m34044f = c8071ry.m34044f();
                    String str2 = AbstractC8137sy.f57397a;
                    if (m34042d.getText() != null || m34042d.getHtmlText() == null) {
                        obj2 = m34042d.coerceToText(m34044f).toString();
                    } else {
                        String htmlText = m34042d.getHtmlText();
                        AbstractC10379bz0.m10864p(htmlText, "getHtmlText(...)");
                        Spanned fromHtml = Html.fromHtml(htmlText, 0);
                        AbstractC10379bz0.m10864p(fromHtml, "fromHtml(...)");
                        char[] cArr = new char[fromHtml.length()];
                        TextUtils.getChars(fromHtml, 0, fromHtml.length(), cArr, 0);
                        obj2 = new String(cArr);
                    }
                    str = obj2;
                }
                return str == null ? "" : str;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                String str3 = (String) objArr2[0];
                int i3 = AbstractC7774ny.f53667a[((SetStringOptions) objArr2[1]).getInputFormat().ordinal()];
                if (i3 == 1) {
                    newPlainText = ClipData.newPlainText(null, str3);
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str4 = AbstractC8137sy.f57397a;
                    Spanned fromHtml2 = Html.fromHtml(str3, 0);
                    AbstractC10379bz0.m10864p(fromHtml2, "fromHtml(...)");
                    char[] cArr2 = new char[fromHtml2.length()];
                    TextUtils.getChars(fromHtml2, 0, fromHtml2.length(), cArr2, 0);
                    newPlainText = ClipData.newHtmlText(null, new String(cArr2), str3);
                }
                c8071ry.m34043e().setPrimaryClip(newPlainText);
                return Boolean.TRUE;
            case 2:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                ClipDescription primaryClipDescription = c8071ry.m34043e().getPrimaryClipDescription();
                if (primaryClipDescription != null) {
                    String str5 = AbstractC8137sy.f57397a;
                    if (!primaryClipDescription.hasMimeType("text/plain") && !primaryClipDescription.hasMimeType("text/html")) {
                        r7 = false;
                    }
                    z = r7;
                }
                return Boolean.valueOf(z);
            default:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                ClipDescription primaryClipDescription2 = c8071ry.m34043e().getPrimaryClipDescription();
                return Boolean.valueOf(primaryClipDescription2 != null && primaryClipDescription2.hasMimeType("image/*"));
        }
    }
}
