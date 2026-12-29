.class public final LGb1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LYE1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lrb1;

.field public i:I


# direct methods
.method public constructor <init>(Lrb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LGb1;->h:Lrb1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LGb1;->g:Ljava/lang/Object;

    iget p1, p0, LGb1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGb1;->i:I

    iget-object p1, p0, LGb1;->h:Lrb1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lrb1;->e(ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
