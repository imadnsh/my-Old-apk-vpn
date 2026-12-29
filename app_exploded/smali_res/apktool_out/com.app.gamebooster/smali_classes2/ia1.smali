.class public final Lia1;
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

    iput-object p1, p0, Lia1;->i:Lqa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lia1;->h:Ljava/lang/Object;

    iget p1, p0, Lia1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lia1;->j:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lia1;->i:Lqa1;

    invoke-virtual {v1, p1, v0, p1, p0}, Lqa1;->d(Lda1;ZLYb1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
