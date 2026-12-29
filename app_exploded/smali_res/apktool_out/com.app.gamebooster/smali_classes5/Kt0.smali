.class public final LKt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:LPt0;

.field public g:Ljava/util/Iterator;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LPt0;

.field public j:I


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

    iput-object p1, p0, LKt0;->i:LPt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LKt0;->h:Ljava/lang/Object;

    iget p1, p0, LKt0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LKt0;->j:I

    iget-object p1, p0, LKt0;->i:LPt0;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, LPt0;->y(LPt0;Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
