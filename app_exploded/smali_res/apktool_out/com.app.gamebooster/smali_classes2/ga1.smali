.class public final Lga1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lqa1;

.field public g:Lda1;

.field public h:Z

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lqa1;

.field public k:I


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

    iput-object p1, p0, Lga1;->j:Lqa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lga1;->i:Ljava/lang/Object;

    iget p1, p0, Lga1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lga1;->k:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lga1;->j:Lqa1;

    invoke-virtual {v1, p1, v0, v0, p0}, Lqa1;->b(Lda1;ZZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
