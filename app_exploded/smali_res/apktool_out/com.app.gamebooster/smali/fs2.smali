.class public final Lfs2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LVr2;

.field public g:Landroid/app/Activity;

.field public h:Ljava/lang/String;

.field public i:LLc1;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LVr2;

.field public l:I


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

    iput-object p1, p0, Lfs2;->k:LVr2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lfs2;->j:Ljava/lang/Object;

    iget p1, p0, Lfs2;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lfs2;->l:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, Lfs2;->k:LVr2;

    invoke-virtual {v1, p1, p1, v0, p0}, LVr2;->i(Landroid/app/Activity;Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
