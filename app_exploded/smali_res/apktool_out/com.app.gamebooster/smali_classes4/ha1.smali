.class public final Lha1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lda1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lqa1;

.field public i:I


# direct methods
.method public constructor <init>(Lqa1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqa1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lha1;->h:Lqa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lha1;->g:Ljava/lang/Object;

    iget p1, p0, Lha1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lha1;->i:I

    iget-object p1, p0, Lha1;->h:Lqa1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lqa1;->c(Lda1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
