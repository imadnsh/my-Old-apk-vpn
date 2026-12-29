.class public final Lit0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lkt0;

.field public g:Ljava/lang/String;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lkt0;

.field public j:I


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

    iput-object p1, p0, Lit0;->i:Lkt0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lit0;->h:Ljava/lang/Object;

    iget p1, p0, Lit0;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lit0;->j:I

    iget-object p1, p0, Lit0;->i:Lkt0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, p0}, Lkt0;->a(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
