.class public final LrT0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LpT0;

.field public l:I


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

    iput-object p1, p0, LrT0;->k:LpT0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LrT0;->j:Ljava/lang/Object;

    iget p1, p0, LrT0;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LrT0;->l:I

    sget p1, LpT0;->m:I

    iget-object p1, p0, LrT0;->k:LpT0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LpT0;->c(LoT0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
