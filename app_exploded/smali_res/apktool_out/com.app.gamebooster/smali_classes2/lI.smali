.class public final LlI;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LmI;

.field public h:I


# direct methods
.method public constructor <init>(LmI;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LmI;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LlI;->g:LmI;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iput-object p1, p0, LlI;->f:Ljava/lang/Object;

    iget p1, p0, LlI;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LlI;->h:I

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-object v0, p0, LlI;->g:LmI;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v10, p0

    invoke-virtual/range {v0 .. v10}, LmI;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;LoI;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
