.class public final LGk2;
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

    iput-object p1, p0, LGk2;->g:LJk2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, LGk2;->f:Ljava/lang/Object;

    iget p1, p0, LGk2;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGk2;->h:I

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget-object v0, p0, LGk2;->g:LJk2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v6, p0

    invoke-virtual/range {v0 .. v6}, LJk2;->a(Ljava/lang/String;Ljava/util/Map;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
