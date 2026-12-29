.class public final LGs0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LOs0;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:LuK1;

.field public j:LIt0;

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LOs0;

.field public m:I


# direct methods
.method public constructor <init>(LOs0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOs0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LGs0;->l:LOs0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LGs0;->k:Ljava/lang/Object;

    iget p1, p0, LGs0;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGs0;->m:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LGs0;->l:LOs0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LOs0;->f(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
