.class public final Lab1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lbb1;

.field public g:Landroid/app/Activity;

.field public h:Lorg/json/JSONObject;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lbb1;

.field public k:I


# direct methods
.method public constructor <init>(Lbb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lab1;->j:Lbb1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lab1;->i:Ljava/lang/Object;

    iget p1, p0, Lab1;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lab1;->k:I

    iget-object p1, p0, Lab1;->j:Lbb1;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lbb1;->b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
