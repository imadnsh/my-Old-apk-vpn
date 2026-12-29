.class final Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.ProfileInteractor$updateProfile$2"
    f = "ProfileInteractor.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/ProfileInteractor;->updateProfile(Lcom/adapty/models/AdaptyProfileParameters;J)Ly90;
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
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adapty/internal/data/models/InstallationMeta;",
        "installationMeta",
        "Ly90;",
        "LTi2;",
        "<anonymous>",
        "(Lcom/adapty/internal/data/models/InstallationMeta;)Ly90;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $maxAttemptCount:J

.field final synthetic $params:Lcom/adapty/models/AdaptyProfileParameters;

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/ProfileInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/ProfileInteractor;JLcom/adapty/models/AdaptyProfileParameters;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/ProfileInteractor;",
            "J",
            "Lcom/adapty/models/AdaptyProfileParameters;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iput-wide p2, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$maxAttemptCount:J

    iput-object p4, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$params:Lcom/adapty/models/AdaptyProfileParameters;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iget-wide v2, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$maxAttemptCount:J

    iget-object v4, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$params:Lcom/adapty/models/AdaptyProfileParameters;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;JLcom/adapty/models/AdaptyProfileParameters;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Lcom/adapty/internal/data/models/InstallationMeta;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/InstallationMeta;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Lcom/adapty/internal/data/models/InstallationMeta;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->invoke(Lcom/adapty/internal/data/models/InstallationMeta;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->label:I

    if-nez v0, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/data/models/InstallationMeta;

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {v0}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getCacheRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getInstallationMeta()Lcom/adapty/internal/data/models/InstallationMeta;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/adapty/internal/data/models/InstallationMeta;->hasChanged(Lcom/adapty/internal/data/models/InstallationMeta;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v6, p1

    goto :goto_0

    :cond_0
    move-object v6, v1

    :goto_0
    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {p1}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getAuthInteractor$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/domain/AuthInteractor;

    move-result-object p1

    iget-wide v8, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$maxAttemptCount:J

    new-instance v2, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$1;

    iget-object v4, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iget-object v5, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->$params:Lcom/adapty/models/AdaptyProfileParameters;

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$1;-><init>(LYE1;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/internal/data/models/InstallationMeta;LyF;)V

    const/4 v12, 0x2

    const/4 v13, 0x0

    const/4 v10, 0x0

    move-object v7, p1

    move-object v11, v2

    invoke-static/range {v7 .. v13}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    new-instance v2, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1;

    invoke-direct {v2, p1, v0, v6, v3}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$invokeSuspend$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/data/models/InstallationMeta;LYE1;)V

    new-instance p1, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;

    invoke-direct {p1, v1}, Lcom/adapty/internal/domain/ProfileInteractor$updateProfile$2$3;-><init>(LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, v2, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
