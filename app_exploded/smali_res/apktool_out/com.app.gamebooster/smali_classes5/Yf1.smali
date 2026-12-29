.class public final LYf1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LVf1;

.field public g:J

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LVf1;

.field public j:I


# direct methods
.method public constructor <init>(LVf1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVf1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LYf1;->i:LVf1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LYf1;->h:Ljava/lang/Object;

    iget p1, p0, LYf1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LYf1;->j:I

    iget-object p1, p0, LYf1;->i:LVf1;

    const-wide/16 v0, 0x0

    invoke-virtual {p1, v0, v1, p0}, LVf1;->c(JLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
