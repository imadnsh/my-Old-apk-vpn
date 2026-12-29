.class final Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.ProfileInteractor$setIntegrationIdentifiers$1"
    f = "ProfileInteractor.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/ProfileInteractor;->setIntegrationIdentifiers(Ljava/util/List;)Ly90;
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "<anonymous>",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $identifiers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/ProfileInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/ProfileInteractor;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyIntegrationIdentifier;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->$identifiers:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;

    iget-object v1, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    iget-object v2, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->$identifiers:Ljava/util/List;

    invoke-direct {v0, v1, v2, p1}, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;-><init>(Lcom/adapty/internal/domain/ProfileInteractor;Ljava/util/List;LyF;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->invoke(LyF;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->this$0:Lcom/adapty/internal/domain/ProfileInteractor;

    invoke-static {p1}, Lcom/adapty/internal/domain/ProfileInteractor;->access$getCloudRepository$p(Lcom/adapty/internal/domain/ProfileInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/ProfileInteractor$setIntegrationIdentifiers$1;->$identifiers:Ljava/util/List;

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->toKeyValueMap(Ljava/util/List;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/adapty/internal/data/cloud/CloudRepository;->setIntegrationIdentifiers(Ljava/util/Map;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
