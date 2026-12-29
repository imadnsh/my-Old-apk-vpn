.class public final LSs0;
.super LAF;
.source "SourceFile"


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LPs0;

.field public h:I


# direct methods
.method public constructor <init>(LPs0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPs0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LSs0;->g:LPs0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LSs0;->f:Ljava/lang/Object;

    iget p1, p0, LSs0;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LSs0;->h:I

    sget p1, LPs0;->j:I

    iget-object p1, p0, LSs0;->g:LPs0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, p0}, LPs0;->d(Landroid/app/Activity;LYs0;Lct0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
