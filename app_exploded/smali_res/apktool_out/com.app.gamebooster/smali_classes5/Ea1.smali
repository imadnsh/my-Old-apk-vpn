.class public final LEa1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lva1;

.field public g:Lorg/json/JSONArray;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lva1;

.field public j:I


# direct methods
.method public constructor <init>(Lva1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lva1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LEa1;->i:Lva1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LEa1;->h:Ljava/lang/Object;

    iget p1, p0, LEa1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LEa1;->j:I

    iget-object p1, p0, LEa1;->i:Lva1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lva1;->d(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
