.class public final LL40;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LJ40;

.field public g:LuQ;

.field public h:Lkotlin/jvm/functions/Function1;

.field public i:I

.field public j:J

.field public k:J

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LJ40;

.field public n:I


# direct methods
.method public constructor <init>(LJ40;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ40;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LL40;->m:LJ40;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LL40;->l:Ljava/lang/Object;

    iget p1, p0, LL40;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LL40;->n:I

    iget-object p1, p0, LL40;->m:LJ40;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LJ40;->a(LQA;LrS0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
