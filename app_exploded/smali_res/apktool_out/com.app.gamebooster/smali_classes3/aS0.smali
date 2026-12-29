.class public final LaS0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LbS0;

.field public g:[Lkotlin/Pair;

.field public h:[Lkotlin/Pair;

.field public i:Ljava/lang/String;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LbS0;

.field public l:I


# direct methods
.method public constructor <init>(LbS0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbS0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LaS0;->k:LbS0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LaS0;->j:Ljava/lang/Object;

    iget p1, p0, LaS0;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LaS0;->l:I

    iget-object p1, p0, LaS0;->k:LbS0;

    invoke-virtual {p1, p0}, LbS0;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
