.class public final LXb1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LWb1;

.field public g:Ljava/util/Iterator;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LWb1;

.field public j:I


# direct methods
.method public constructor <init>(LWb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LXb1;->i:LWb1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LXb1;->h:Ljava/lang/Object;

    iget p1, p0, LXb1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LXb1;->j:I

    iget-object p1, p0, LXb1;->i:LWb1;

    invoke-virtual {p1, p0}, LWb1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
