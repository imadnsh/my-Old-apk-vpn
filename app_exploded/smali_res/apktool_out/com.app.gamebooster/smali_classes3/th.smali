.class public final Lth;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lcom/onesignal/core/internal/application/impl/a;

.field public g:Ljava/lang/Object;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lcom/onesignal/core/internal/application/impl/a;

.field public k:I


# direct methods
.method public constructor <init>(Lcom/onesignal/core/internal/application/impl/a;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/internal/application/impl/a;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lth;->j:Lcom/onesignal/core/internal/application/impl/a;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lth;->i:Ljava/lang/Object;

    iget p1, p0, Lth;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lth;->k:I

    iget-object p1, p0, Lth;->j:Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, p0}, Lcom/onesignal/core/internal/application/impl/a;->k(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
