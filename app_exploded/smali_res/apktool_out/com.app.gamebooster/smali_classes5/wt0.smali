.class public final Lwt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lst0;

.field public g:Landroid/app/Activity;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lst0;

.field public j:I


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

    iput-object p1, p0, Lwt0;->i:Lst0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lwt0;->h:Ljava/lang/Object;

    iget p1, p0, Lwt0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lwt0;->j:I

    sget p1, Lst0;->w:I

    iget-object p1, p0, Lwt0;->i:Lst0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lst0;->d(Landroid/app/Activity;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
