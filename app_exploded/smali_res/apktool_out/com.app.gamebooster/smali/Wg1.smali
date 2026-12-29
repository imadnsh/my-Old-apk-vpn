.class public final LWg1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lbh1;

.field public g:Ljava/lang/String;

.field public h:LQg1;

.field public i:J

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lbh1;

.field public l:I


# direct methods
.method public constructor <init>(Lbh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LWg1;->k:Lbh1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, LWg1;->j:Ljava/lang/Object;

    iget p1, p0, LWg1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LWg1;->l:I

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    iget-object v0, p0, LWg1;->k:Lbh1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v6, p0

    invoke-virtual/range {v0 .. v6}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
