.class public final Lrv1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lqv1;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lqv1;

.field public j:I


# direct methods
.method public constructor <init>(Lqv1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqv1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lrv1;->i:Lqv1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lrv1;->h:Ljava/lang/Object;

    iget p1, p0, Lrv1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lrv1;->j:I

    sget p1, Lqv1;->d:I

    iget-object p1, p0, Lrv1;->i:Lqv1;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, p0}, Lqv1;->c(Ljava/lang/String;ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
