.class public final LXa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LZa1;

.field public g:Landroid/content/Context;

.field public h:Landroid/content/Intent;

.field public i:Ljava/lang/Object;

.field public j:Lua1;

.field public k:Z

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LZa1;

.field public n:I


# direct methods
.method public constructor <init>(LZa1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZa1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LXa1;->m:LZa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LXa1;->l:Ljava/lang/Object;

    iget p1, p0, LXa1;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LXa1;->n:I

    iget-object p1, p0, LXa1;->m:LZa1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, LZa1;->d(Landroid/content/Context;Landroid/content/Intent;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
