.class final Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$2$1"
    f = "UserAcquisitionInteractor.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ly90;",
        "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;",
        "<anonymous>",
        "()Ly90;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $installRegistrationData:Lcom/adapty/internal/data/models/InstallRegistrationData;

.field final synthetic $retryAttempt:LXE1;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/UserAcquisitionInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/models/InstallRegistrationData;LXE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/UserAcquisitionInteractor;",
            "Lcom/adapty/internal/data/models/InstallRegistrationData;",
            "LXE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->this$0:Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$installRegistrationData:Lcom/adapty/internal/data/models/InstallRegistrationData;

    iput-object p3, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$retryAttempt:LXE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;

    iget-object v1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->this$0:Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$installRegistrationData:Lcom/adapty/internal/data/models/InstallRegistrationData;

    iget-object v3, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$retryAttempt:LXE1;

    invoke-direct {v0, v1, v2, v3, p1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/models/InstallRegistrationData;LXE1;LyF;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->invoke(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1$1;

    iget-object v0, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->this$0:Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    iget-object v1, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$installRegistrationData:Lcom/adapty/internal/data/models/InstallRegistrationData;

    iget-object v2, p0, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1;->$retryAttempt:LXE1;

    const/4 v3, 0x0

    invoke-direct {p1, v0, v1, v2, v3}, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1$1;-><init>(Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/models/InstallRegistrationData;LXE1;LyF;)V

    new-instance v0, LfK;

    invoke-direct {v0, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    const-wide/16 v1, 0xa

    sget-object p1, Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1$2;->INSTANCE:Lcom/adapty/internal/domain/UserAcquisitionInteractor$registerInstall$2$1$2;

    invoke-static {v0, v1, v2, p1}, Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary(Ly90;JLkotlin/jvm/functions/Function1;)Ly90;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
