.class public final LHs0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LOs0;

.field public g:LuK1;

.field public h:Lte0;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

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

    iput-object p1, p0, LHs0;->l:LOs0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iput-object p1, p0, LHs0;->k:Ljava/lang/Object;

    iget p1, p0, LHs0;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LHs0;->m:I

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LHs0;->l:LOs0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v8, p0

    invoke-virtual/range {v0 .. v8}, LOs0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
