package com.adapty.p007ui.internal.cache;

import android.net.Uri;
import com.adapty.p007ui.AdaptyUI;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LjI1;", "Ljava/io/File;", "result", "LTi2;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MediaFetchService$loadImage$2 extends EI0 implements Function1 {
    final /* synthetic */ Function1 $handleResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFetchService$loadImage$2(Function1 function1) {
        super(1);
        this.$handleResult = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        m36462invoke(((C11574jI1) obj).f49919a);
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36462invoke(Object obj) {
        Function1 function1 = this.$handleResult;
        if (obj instanceof C11411iI1) {
            return;
        }
        try {
            File file = (File) obj;
            if (function1 != null) {
                Uri fromFile = Uri.fromFile(file);
                AbstractC10379bz0.m10864p(fromFile, "fromFile(file)");
                function1.invoke(new AdaptyUI.FlowConfiguration.Asset.Image(new AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri(fromFile), null, 2, null));
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }
}
