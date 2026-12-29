.class public final Lhb1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lcb1;

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lcb1;

.field public j:I


# direct methods
.method public constructor <init>(Lcb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lhb1;->i:Lcb1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lhb1;->h:Ljava/lang/Object;

    iget p1, p0, Lhb1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lhb1;->j:I

    iget-object p1, p0, Lhb1;->i:Lcb1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lcb1;->g(ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
