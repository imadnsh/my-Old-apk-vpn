.class final Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.PurchasesInteractor"
    f = "PurchasesInteractor.kt"
    l = {
        0xae
    }
    m = "syncUnsyncedValidateData"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/PurchasesInteractor;->syncUnsyncedValidateData(LyF;)Ljava/lang/Object;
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

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/adapty/internal/domain/PurchasesInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/PurchasesInteractor;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-virtual {p1, p0}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncUnsyncedValidateData(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
