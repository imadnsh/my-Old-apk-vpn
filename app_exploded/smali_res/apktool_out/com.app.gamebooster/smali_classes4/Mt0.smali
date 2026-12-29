.class public final LMt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPt0;

.field public g:LYs0;

.field public h:Ljava/lang/String;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LPt0;

.field public k:I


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

    iput-object p1, p0, LMt0;->j:LPt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LMt0;->i:Ljava/lang/Object;

    iget p1, p0, LMt0;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LMt0;->k:I

    iget-object p1, p0, LMt0;->j:LPt0;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, LPt0;->A(LPt0;LYs0;Lbt0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
