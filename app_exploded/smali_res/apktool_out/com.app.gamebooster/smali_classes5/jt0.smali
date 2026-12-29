.class public final Ljt0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lkt0;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lkt0;

.field public i:I


# direct methods
.method public constructor <init>(Lkt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ljt0;->h:Lkt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Ljt0;->g:Ljava/lang/Object;

    iget p1, p0, Ljt0;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ljt0;->i:I

    iget-object p1, p0, Ljt0;->h:Lkt0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lkt0;->b(Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
