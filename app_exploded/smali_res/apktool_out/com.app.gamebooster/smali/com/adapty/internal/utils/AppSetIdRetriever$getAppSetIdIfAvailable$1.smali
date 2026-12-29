.class final Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.utils.AppSetIdRetriever$getAppSetIdIfAvailable$1"
    f = "AppSetIdRetriever.kt"
    l = {
        0x1e,
        0x22,
        0x25,
        0x2f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/AppSetIdRetriever;->getAppSetIdIfAvailable()Ly90;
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
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LA90;",
        "",
        "LTi2;",
        "<anonymous>",
        "(LA90;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/AppSetIdRetriever;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/utils/AppSetIdRetriever;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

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

    new-instance v0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;

    iget-object v1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-direct {v0, v1, p2}, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;-><init>(Lcom/adapty/internal/utils/AppSetIdRetriever;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LA90;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->invoke(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->label:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    sget-object v6, LTi2;->a:LTi2;

    if-eqz v1, :cond_4

    if-eq v1, v5, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v6

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v6

    :cond_2
    iget-object v1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v6

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, LA90;

    iget-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getCachedAppSetId$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    iput v5, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto/16 :goto_2

    :cond_5
    iget-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)LaQ1;

    move-result-object p1

    iput-object v1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, p0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_2

    :cond_6
    :goto_0
    iget-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {p1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getCachedAppSetId$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)Ljava/lang/String;

    move-result-object p1

    const/4 v4, 0x0

    if-eqz p1, :cond_7

    iget-object v2, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {v2}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)LaQ1;

    move-result-object v2

    check-cast v2, LdQ1;

    invoke-virtual {v2}, LdQ1;->c()V

    iput-object v4, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    goto :goto_2

    :cond_7
    iget-object p1, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    :try_start_0
    invoke-static {p1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getAppContext$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/appset/AppSet;->getClient(Landroid/content/Context;)Lcom/google/android/gms/appset/AppSetIdClient;

    move-result-object p1

    invoke-interface {p1}, Lcom/google/android/gms/appset/AppSetIdClient;->getAppSetIdInfo()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/gms/tasks/Tasks;->await(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/appset/AppSetIdInfo;

    invoke-virtual {p1}, Lcom/google/android/gms/appset/AppSetIdInfo;->getId()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_1
    instance-of v3, p1, LiI1;

    if-eqz v3, :cond_8

    move-object p1, v4

    :cond_8
    check-cast p1, Ljava/lang/String;

    iget-object v3, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {v3, p1}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$setCachedAppSetId$p(Lcom/adapty/internal/utils/AppSetIdRetriever;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->this$0:Lcom/adapty/internal/utils/AppSetIdRetriever;

    invoke-static {v3}, Lcom/adapty/internal/utils/AppSetIdRetriever;->access$getSemaphore$p(Lcom/adapty/internal/utils/AppSetIdRetriever;)LaQ1;

    move-result-object v3

    check-cast v3, LdQ1;

    invoke-virtual {v3}, LdQ1;->c()V

    if-nez p1, :cond_9

    const-string p1, ""

    :cond_9
    iput-object v4, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/adapty/internal/utils/AppSetIdRetriever$getAppSetIdIfAvailable$1;->label:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_a

    :goto_2
    return-object v0

    :cond_a
    return-object v6
.end method
