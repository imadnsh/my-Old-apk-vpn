.class public final Lk60;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lj60;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lj60;

.field public i:I


# direct methods
.method public constructor <init>(Lj60;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj60;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lk60;->h:Lj60;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lk60;->g:Ljava/lang/Object;

    iget p1, p0, Lk60;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lk60;->i:I

    iget-object p1, p0, Lk60;->h:Lj60;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lj60;->a(Lj60;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
