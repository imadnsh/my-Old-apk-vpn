.class public final Lfa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lqa1;

.field public g:Lda1;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lqa1;

.field public j:I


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

    iput-object p1, p0, Lfa1;->i:Lqa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lfa1;->h:Ljava/lang/Object;

    iget p1, p0, Lfa1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lfa1;->j:I

    iget-object p1, p0, Lfa1;->i:Lqa1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lqa1;->a(Lda1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
