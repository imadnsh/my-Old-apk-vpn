.class public final Lsh;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lcom/onesignal/core/internal/application/impl/a;

.field public h:I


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

    iput-object p1, p0, Lsh;->g:Lcom/onesignal/core/internal/application/impl/a;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lsh;->f:Ljava/lang/Object;

    iget p1, p0, Lsh;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lsh;->h:I

    iget-object p1, p0, Lsh;->g:Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, p0}, Lcom/onesignal/core/internal/application/impl/a;->j(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
