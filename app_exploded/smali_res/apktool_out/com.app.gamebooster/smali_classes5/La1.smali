.class public final LLa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LMa1;

.field public g:Ljava/util/Iterator;

.field public h:Ljava/lang/Integer;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LMa1;

.field public l:I


# direct methods
.method public constructor <init>(LMa1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMa1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LLa1;->k:LMa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LLa1;->j:Ljava/lang/Object;

    iget p1, p0, LLa1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LLa1;->l:I

    iget-object p1, p0, LLa1;->k:LMa1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LMa1;->b(ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
