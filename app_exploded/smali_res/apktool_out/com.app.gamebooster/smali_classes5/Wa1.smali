.class public final LWa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LZa1;

.field public g:Landroid/content/Intent;

.field public h:Ljava/lang/String;

.field public i:Z

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LZa1;

.field public l:I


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

    iput-object p1, p0, LWa1;->k:LZa1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LWa1;->j:Ljava/lang/Object;

    iget p1, p0, LWa1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LWa1;->l:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, LWa1;->k:LZa1;

    invoke-virtual {v1, p1, p1, v0, p0}, LZa1;->b(Landroid/content/Context;Landroid/content/Intent;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
