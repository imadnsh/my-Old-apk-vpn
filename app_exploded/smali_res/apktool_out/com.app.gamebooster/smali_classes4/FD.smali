.class public final LFD;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LGD;

.field public g:Ljava/lang/String;

.field public h:Ltp0;

.field public i:LuK1;

.field public j:Lj41;

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LGD;

.field public m:I


# direct methods
.method public constructor <init>(LGD;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LGD;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LFD;->l:LGD;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LFD;->k:Ljava/lang/Object;

    iget p1, p0, LFD;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LFD;->m:I

    iget-object p1, p0, LFD;->l:LGD;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, p0}, LGD;->d(Ljava/lang/String;Ltp0;LuK1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
