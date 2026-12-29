package p000;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import kotlin.jvm.functions.Function2;

/* renamed from: Mo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9331Mo1 extends P32 implements Function2 {

    /* renamed from: f */
    public C11537j41 f9642f;

    /* renamed from: g */
    public C9385No1 f9643g;

    /* renamed from: h */
    public CharSequence f9644h;

    /* renamed from: i */
    public long f9645i;

    /* renamed from: j */
    public int f9646j;

    /* renamed from: k */
    public /* synthetic */ Object f9647k;

    /* renamed from: l */
    public final /* synthetic */ CharSequence f9648l;

    /* renamed from: m */
    public final /* synthetic */ long f9649m;

    /* renamed from: n */
    public final /* synthetic */ C9385No1 f9650n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9331Mo1(long j, InterfaceC8489yF interfaceC8489yF, C9385No1 c9385No1, CharSequence charSequence) {
        super(2, interfaceC8489yF);
        this.f9648l = charSequence;
        this.f9649m = j;
        this.f9650n = c9385No1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9331Mo1 c9331Mo1 = new C9331Mo1(this.f9649m, interfaceC8489yF, this.f9650n, this.f9648l);
        c9331Mo1.f9647k = obj;
        return c9331Mo1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9331Mo1) create((TextClassifier) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        TextSelection.Request.Builder defaultLocales;
        TextSelection.Request build;
        TextSelection suggestSelection;
        long j;
        TextClassification textClassification;
        C11537j41 c11537j41;
        CharSequence charSequence;
        TextSelection textSelection;
        C9385No1 c9385No1;
        TextClassification textClassification2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9646j;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            TextClassifier textClassifier = (TextClassifier) this.f9647k;
            AbstractC8953Fo1.m2412u();
            long j2 = this.f9649m;
            int m35091f = C13512v92.m35091f(j2);
            int m35090e = C13512v92.m35090e(j2);
            CharSequence charSequence2 = this.f9648l;
            TextSelection.Request.Builder m2409r = AbstractC8953Fo1.m2409r(charSequence2, m35091f, m35090e);
            C9385No1 c9385No12 = this.f9650n;
            defaultLocales = m2409r.setDefaultLocales(c9385No12.m5037b());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            build = defaultLocales.build();
            suggestSelection = textClassifier.suggestSelection(build);
            long m10785g = AbstractC10369bv2.m10785g(suggestSelection.getSelectionStartIndex(), suggestSelection.getSelectionEndIndex());
            if (i2 >= 31) {
                textClassification = suggestSelection.getTextClassification();
                if (textClassification != null) {
                    C11537j41 c11537j412 = c9385No12.f10444e;
                    this.f9647k = suggestSelection;
                    this.f9642f = c11537j412;
                    this.f9643g = c9385No12;
                    this.f9644h = charSequence2;
                    this.f9645i = m10785g;
                    this.f9646j = 1;
                    if (c11537j412.m31419e(this) != enumC1281TG) {
                        c11537j41 = c11537j412;
                        charSequence = charSequence2;
                        textSelection = suggestSelection;
                        c9385No1 = c9385No12;
                        j = m10785g;
                        textClassification2 = textSelection.getTextClassification();
                        AbstractC10379bz0.m10862n(textClassification2);
                        c9385No1.f10446g.setValue(new Y62(charSequence, j, textClassification2));
                    }
                    return enumC1281TG;
                }
            }
            this.f9645i = m10785g;
            this.f9646j = 2;
            if (C9385No1.m5036a(this.f9650n, this.f9648l, m10785g, textClassifier, this) != enumC1281TG) {
                j = m10785g;
            }
            return enumC1281TG;
        }
        if (i == 1) {
            j = this.f9645i;
            charSequence = this.f9644h;
            c9385No1 = this.f9643g;
            c11537j41 = this.f9642f;
            textSelection = (TextSelection) this.f9647k;
            AbstractC13426uh0.m34954S(obj);
            try {
                textClassification2 = textSelection.getTextClassification();
                AbstractC10379bz0.m10862n(textClassification2);
                c9385No1.f10446g.setValue(new Y62(charSequence, j, textClassification2));
            } finally {
                c11537j41.m31421g(null);
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.f9645i;
            AbstractC13426uh0.m34954S(obj);
        }
        return new C13512v92(j);
    }
}
