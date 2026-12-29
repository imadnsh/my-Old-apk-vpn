.class final Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.AuthInteractor"
    f = "AuthInteractor.kt"
    l = {
        0x58,
        0x59
    }
    m = "syncCrossPlacementInfoOnProfileChange"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/AuthInteractor;->syncCrossPlacementInfoOnProfileChange(Ljava/lang/String;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/adapty/internal/domain/AuthInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/AuthInteractor;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/AuthInteractor;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->this$0:Lcom/adapty/internal/domain/AuthInteractor;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->label:I

    iget-object p1, p0, Lcom/adapty/internal/domain/AuthInteractor$syncCrossPlacementInfoOnProfileChange$1;->this$0:Lcom/adapty/internal/domain/AuthInteractor;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lcom/adapty/internal/domain/AuthInteractor;->access$syncCrossPlacementInfoOnProfileChange(Lcom/adapty/internal/domain/AuthInteractor;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
