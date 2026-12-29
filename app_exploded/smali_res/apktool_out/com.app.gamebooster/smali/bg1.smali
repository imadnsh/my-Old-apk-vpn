.class public final Lbg1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LVf1;

.field public g:Ljava/util/List;

.field public h:Ljava/lang/Object;

.field public i:Ljava/util/ArrayList;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LVf1;

.field public l:I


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

    iput-object p1, p0, Lbg1;->k:LVf1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lbg1;->j:Ljava/lang/Object;

    iget p1, p0, Lbg1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lbg1;->l:I

    iget-object p1, p0, Lbg1;->k:LVf1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LVf1;->f(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
