.class public final LsT0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LpT0;

.field public g:LoT0;

.field public h:Ljava/util/List;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LpT0;

.field public k:I


# direct methods
.method public constructor <init>(LpT0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpT0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LsT0;->j:LpT0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LsT0;->i:Ljava/lang/Object;

    iget p1, p0, LsT0;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LsT0;->k:I

    sget p1, LpT0;->m:I

    iget-object p1, p0, LsT0;->j:LpT0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LpT0;->d(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
