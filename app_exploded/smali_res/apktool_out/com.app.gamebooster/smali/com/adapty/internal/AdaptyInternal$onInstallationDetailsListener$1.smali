.class final Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1"
    f = "AdaptyInternal.kt"
    l = {
        0x52
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/AdaptyInternal;->setOnInstallationDetailsListener(Lcom/adapty/listeners/OnInstallationDetailsListener;)V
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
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
.field final synthetic $value:Lcom/adapty/listeners/OnInstallationDetailsListener;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/AdaptyInternal;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/AdaptyInternal;Lcom/adapty/listeners/OnInstallationDetailsListener;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/AdaptyInternal;",
            "Lcom/adapty/listeners/OnInstallationDetailsListener;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iput-object p2, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->$value:Lcom/adapty/listeners/OnInstallationDetailsListener;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;

    iget-object v0, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->$value:Lcom/adapty/listeners/OnInstallationDetailsListener;

    invoke-direct {p1, v0, v1, p2}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;-><init>(Lcom/adapty/internal/AdaptyInternal;Lcom/adapty/listeners/OnInstallationDetailsListener;LyF;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->label:I

    const/4 v2, 0x1

    sget-object v3, LTi2;->a:LTi2;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->this$0:Lcom/adapty/internal/AdaptyInternal;

    invoke-static {p1}, Lcom/adapty/internal/AdaptyInternal;->access$getUserAcquisitionInteractor$p(Lcom/adapty/internal/AdaptyInternal;)Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor;->subscribeOnInstallRegistration()Ly90;

    move-result-object p1

    new-instance v1, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1$1;

    const/4 v4, 0x0

    invoke-direct {v1, v4}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1$1;-><init>(LyF;)V

    new-instance v5, LJ90;

    invoke-direct {v5, p1, v1}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance p1, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1$2;

    iget-object v1, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->$value:Lcom/adapty/listeners/OnInstallationDetailsListener;

    invoke-direct {p1, v1, v4}, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1$2;-><init>(Lcom/adapty/listeners/OnInstallationDetailsListener;LyF;)V

    iput v2, p0, Lcom/adapty/internal/AdaptyInternal$onInstallationDetailsListener$1;->label:I

    new-instance v1, LQ90;

    const/4 v2, 0x5

    sget-object v4, Lv91;->a:Lv91;

    invoke-direct {v1, v4, p1, v2}, LQ90;-><init>(LA90;Lkotlin/jvm/functions/Function2;I)V

    invoke-interface {v5, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v3

    :goto_0
    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v3

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    return-object v3
.end method
