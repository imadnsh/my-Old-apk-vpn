.class final Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.script.JSEngineWebView$put$2"
    f = "JSEngineWebView.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/script/JSEngineWebView;->put(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $name:Ljava/lang/String;

.field final synthetic $script:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;Ljava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/JSEngineWebView;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    iput-object p2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$script:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$name:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static synthetic d(Ljava/lang/String;)V
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->invokeSuspend$lambda$0(Ljava/lang/String;)V

    return-void
.end method

.method private static final invokeSuspend$lambda$0(Ljava/lang/String;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;

    iget-object v0, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$script:Ljava/lang/String;

    iget-object v2, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$name:Ljava/lang/String;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;-><init>(Lcom/adapty/ui/internal/script/JSEngineWebView;Ljava/lang/String;Ljava/lang/String;LyF;)V

    return-object p1
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTi2;->a:LTi2;

    sget-object v1, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->label:I

    if-nez v1, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->this$0:Lcom/adapty/ui/internal/script/JSEngineWebView;

    invoke-static {p1}, Lcom/adapty/ui/internal/script/JSEngineWebView;->access$getWebView$p(Lcom/adapty/ui/internal/script/JSEngineWebView;)Landroid/webkit/WebView;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$script:Ljava/lang/String;

    new-instance v2, Lcom/adapty/ui/internal/script/b;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lcom/adapty/ui/internal/script/b;-><init>(I)V

    invoke-virtual {p1, v1, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return-object p1

    :goto_0
    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2$2;

    iget-object v3, p0, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2;->$name:Ljava/lang/String;

    invoke-direct {v2, v3, p1}, Lcom/adapty/ui/internal/script/JSEngineWebView$put$2$2;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
