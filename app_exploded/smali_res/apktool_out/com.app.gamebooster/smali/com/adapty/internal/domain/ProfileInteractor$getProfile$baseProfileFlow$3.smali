.class final Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.ProfileInteractor$getProfile$baseProfileFlow$3"
    f = "ProfileInteractor.kt"
    l = {
        0x2a
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/ProfileInteractor;->getProfile(J)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004*\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LA90;",
        "Lcom/adapty/internal/data/models/ProfileDto;",
        "",
        "error",
        "LTi2;",
        "<anonymous>",
        "(LA90;Ljava/lang/Throwable;)V"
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

.field synthetic L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/ProfileInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/ProfileInteractor;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "Ljava/lang/Throwable;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-direct {v0, v1, p3}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->L$1:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, LyF;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->label:I

    const/4 v2, 0x1

    sget-object v3, LTi2;->a:LTi2;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    instance-of v4, v1, Lcom/adapty/internal/data/cloud/Response$Error;

    if-eqz v4, :cond_3

    move-object v4, v1

    check-cast v4, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {v4}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v4}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/internal/data/models/BackendError;->getResponseCode()I

    move-result v4

    const/16 v5, 0x190

    if-gt v5, v4, :cond_3

    const/16 v5, 0x197

    if-lt v4, v5, :cond_2

    goto :goto_0

    :cond_2
    throw v1

    :cond_3
    :goto_0
    iget-object v4, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {v4}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getCacheRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object v4

    if-eqz v4, :cond_8

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/adapty/internal/domain/ProfileInteractor$getProfile$baseProfileFlow$3;->label:I

    instance-of v1, p1, Lsa2;

    if-nez v1, :cond_7

    invoke-interface {p1, v4, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v3

    :goto_1
    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    move-object p1, v3

    :goto_2
    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    return-object v3

    :cond_7
    check-cast p1, Lsa2;

    iget-object p1, p1, Lsa2;->a:Ljava/lang/Throwable;

    throw p1

    :cond_8
    throw v1
.end method
