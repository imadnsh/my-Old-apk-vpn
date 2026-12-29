.class public final LGt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPt0;

.field public g:Ljava/lang/String;

.field public h:Z

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LPt0;

.field public k:I


# direct methods
.method public constructor <init>(LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LGt0;->j:LPt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LGt0;->i:Ljava/lang/Object;

    iget p1, p0, LGt0;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGt0;->k:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LGt0;->j:LPt0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LPt0;->E(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
