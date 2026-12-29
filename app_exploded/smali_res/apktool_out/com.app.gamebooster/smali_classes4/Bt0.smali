.class public final LBt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lst0;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lst0;

.field public i:I


# direct methods
.method public constructor <init>(Lst0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lst0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LBt0;->h:Lst0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LBt0;->g:Ljava/lang/Object;

    iget p1, p0, LBt0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LBt0;->i:I

    iget-object p1, p0, LBt0;->h:Lst0;

    invoke-static {p1, p0}, Lst0;->a(Lst0;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
