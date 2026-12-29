.class public final LGl1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LYE1;

.field public final synthetic j:LYE1;

.field public final synthetic k:LYE1;

.field public final synthetic l:LYE1;

.field public final synthetic m:LYE1;


# direct methods
.method public constructor <init>(LYE1;LYE1;LYE1;LYE1;LYE1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYE1;",
            "LYE1;",
            "LYE1;",
            "LYE1;",
            "LYE1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LGl1;->i:LYE1;

    iput-object p2, p0, LGl1;->j:LYE1;

    iput-object p3, p0, LGl1;->k:LYE1;

    iput-object p4, p0, LGl1;->l:LYE1;

    iput-object p5, p0, LGl1;->m:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lorg/json/JSONObject;

    const-string v0, "indirectJSON"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enabled"

    invoke-static {v0, p1}, LLV1;->a0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, LGl1;->i:LYE1;

    iput-object v0, v1, LYE1;->a:Ljava/lang/Object;

    new-instance v0, LEl1;

    iget-object v1, p0, LGl1;->j:LYE1;

    iget-object v2, p0, LGl1;->k:LYE1;

    invoke-direct {v0, v1, v2}, LEl1;-><init>(LYE1;LYE1;)V

    const-string v1, "notification_attribution"

    invoke-static {p1, v1, v0}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    new-instance v0, LFl1;

    iget-object v1, p0, LGl1;->l:LYE1;

    iget-object v2, p0, LGl1;->m:LYE1;

    invoke-direct {v0, v1, v2}, LFl1;-><init>(LYE1;LYE1;)V

    const-string v1, "in_app_message_attribution"

    invoke-static {p1, v1, v0}, LLV1;->t(Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
