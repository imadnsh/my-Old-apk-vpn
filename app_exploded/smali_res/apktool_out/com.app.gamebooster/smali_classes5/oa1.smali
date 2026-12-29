.class public final Loa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lqa1;

.field public h:I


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

    iput-object p1, p0, Loa1;->g:Lqa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Loa1;->f:Ljava/lang/Object;

    iget p1, p0, Loa1;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Loa1;->h:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Loa1;->g:Lqa1;

    invoke-virtual {v1, p1, v0, p0}, Lqa1;->f(Lda1;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
