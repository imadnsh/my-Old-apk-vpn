.class public final Lul0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Lorg/json/JSONObject;

.field public j:LAg1;

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ltl0;

.field public n:I


# direct methods
.method public constructor <init>(Ltl0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltl0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lul0;->m:Ltl0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, Lul0;->l:Ljava/lang/Object;

    iget p1, p0, Lul0;->n:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lul0;->n:I

    sget p1, Ltl0;->g:I

    iget-object v0, p0, Lul0;->m:Ltl0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v6, p0

    invoke-virtual/range {v0 .. v6}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
