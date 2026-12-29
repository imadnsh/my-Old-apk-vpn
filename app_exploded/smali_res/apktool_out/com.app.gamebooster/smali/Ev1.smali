.class public final LEv1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LFv1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LFv1;

.field public i:I


# direct methods
.method public constructor <init>(LFv1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFv1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LEv1;->h:LFv1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LEv1;->g:Ljava/lang/Object;

    iget p1, p0, LEv1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LEv1;->i:I

    iget-object p1, p0, LEv1;->h:LFv1;

    invoke-virtual {p1, p0}, LFv1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
