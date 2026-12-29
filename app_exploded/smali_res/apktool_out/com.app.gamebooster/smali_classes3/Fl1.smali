.class public final LFl1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYE1;

.field public final synthetic j:LYE1;


# direct methods
.method public constructor <init>(LYE1;LYE1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            "LYE1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LFl1;->i:LYE1;

    iput-object p2, p0, LFl1;->j:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lorg/json/JSONObject;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "minutes_since_displayed"

    invoke-static {v0, p1}, LLV1;->c0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LFl1;->i:LYE1;

    iput-object v0, v1, LYE1;->a:Ljava/lang/Object;

    const-string v0, "limit"

    invoke-static {v0, p1}, LLV1;->c0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, p0, LFl1;->j:LYE1;

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
