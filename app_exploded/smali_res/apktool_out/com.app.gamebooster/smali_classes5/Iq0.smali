.class public final LIq0;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJq0;

.field public h:I


# direct methods
.method public constructor <init>(LJq0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJq0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LIq0;->g:LJq0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, LIq0;->f:Ljava/lang/Object;

    iget p1, p0, LIq0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LIq0;->h:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v0, p0, LIq0;->g:LJq0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v6, p0

    invoke-virtual/range {v0 .. v6}, LJq0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;LAF;)Ljava/io/Serializable;

    move-result-object p1

    return-object p1
.end method
