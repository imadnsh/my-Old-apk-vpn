.class public final Lcc1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ldc1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ldc1;

.field public i:I


# direct methods
.method public constructor <init>(Ldc1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldc1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcc1;->h:Ldc1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcc1;->g:Ljava/lang/Object;

    iget p1, p0, Lcc1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcc1;->i:I

    iget-object p1, p0, Lcc1;->h:Ldc1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Ldc1;->d(ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
