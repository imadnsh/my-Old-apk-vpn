.class public final LIk2;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJk2;

.field public h:I


# direct methods
.method public constructor <init>(LJk2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJk2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LIk2;->g:LJk2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iput-object p1, p0, LIk2;->f:Ljava/lang/Object;

    iget p1, p0, LIk2;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LIk2;->h:I

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LIk2;->g:LJk2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v8, p0

    invoke-virtual/range {v0 .. v8}, LJk2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lst1;ZLot1;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
