.class public final LQt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPt0;

.field public g:LYs0;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LPt0;

.field public j:I


# direct methods
.method public constructor <init>(LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LQt0;->i:LPt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LQt0;->h:Ljava/lang/Object;

    iget p1, p0, LQt0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LQt0;->j:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, LQt0;->i:LPt0;

    invoke-virtual {v1, p1, v0, p0}, LPt0;->G(LYs0;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
