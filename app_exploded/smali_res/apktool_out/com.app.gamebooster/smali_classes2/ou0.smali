.class public final Lou0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/util/ArrayList;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Llu0;

.field public i:I


# direct methods
.method public constructor <init>(Llu0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lou0;->h:Llu0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lou0;->g:Ljava/lang/Object;

    iget p1, p0, Lou0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lou0;->i:I

    iget-object p1, p0, Lou0;->h:Llu0;

    invoke-virtual {p1, p0}, Llu0;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
