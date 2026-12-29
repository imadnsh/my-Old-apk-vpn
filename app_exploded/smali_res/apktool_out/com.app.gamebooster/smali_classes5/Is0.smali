.class public final LIs0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LOs0;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LOs0;

.field public i:I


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

    iput-object p1, p0, LIs0;->h:LOs0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, LIs0;->g:Ljava/lang/Object;

    iget p1, p0, LIs0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LIs0;->i:I

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v0, p0, LIs0;->h:LOs0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v7, p0

    invoke-virtual/range {v0 .. v7}, LOs0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
