.class public final LYr2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LVr2;

.field public g:LLc1;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LVr2;

.field public j:I


# direct methods
.method public constructor <init>(LVr2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVr2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LYr2;->i:LVr2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LYr2;->h:Ljava/lang/Object;

    iget p1, p0, LYr2;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LYr2;->j:I

    iget-object p1, p0, LYr2;->i:LVr2;

    invoke-static {p1, p0}, LVr2;->b(LVr2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
