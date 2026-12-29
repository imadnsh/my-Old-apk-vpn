.class public final LBa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lva1;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Llm0;

.field public k:I

.field public l:I

.field public synthetic m:Ljava/lang/Object;

.field public final synthetic n:Lva1;

.field public o:I


# direct methods
.method public constructor <init>(Lva1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lva1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LBa1;->n:Lva1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LBa1;->m:Ljava/lang/Object;

    iget p1, p0, LBa1;->o:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LBa1;->o:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LBa1;->n:Lva1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, Lva1;->a(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
